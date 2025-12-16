package com.vision.authentication;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringWriter;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Constructor;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URLEncoder;
import java.net.UnknownHostException;
import java.nio.charset.StandardCharsets;
import java.security.KeyPair;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.naming.CommunicationException;
import javax.naming.Context;
import javax.naming.NamingEnumeration;
import javax.naming.NamingException;
import javax.naming.directory.Attribute;
import javax.naming.directory.Attributes;
import javax.naming.directory.DirContext;
import javax.naming.directory.InitialDirContext;
import javax.security.auth.login.AccountException;
import javax.security.auth.login.FailedLoginException;
import javax.security.auth.login.LoginException;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.ServletOutputStream;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpServletResponseWrapper;
import javax.servlet.http.HttpSession;

import com.google.common.cache.Cache;
import com.vision.util.JCryptionUtil;
import com.vision.util.SpringBeanFinder;
import com.vision.util.ValidationUtil;
import com.vision.vb.VisionUsersVb;

import jcifs.Config;
import jcifs.util.Base64;
import jespa.security.Account;
import jespa.security.PasswordCredential;
import jespa.security.SecurityProvider;
import jespa.security.SecurityProviderException;
import jespa.util.CacheMap;
import jespa.util.Csv;
import jespa.util.LogStream;
import com.vision.vb.UserModel;
import java.text.ParseException;
import com.nimbusds.jose.JWSObject;
import com.google.gson.Gson;

import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.opensaml.core.xml.XMLObject;
import org.opensaml.core.xml.config.XMLObjectProviderRegistrySupport;
import org.opensaml.core.xml.io.Marshaller;
import org.opensaml.core.xml.io.MarshallerFactory;
import org.opensaml.saml.saml2.core.AuthnRequest;
import com.vision.saml.OpenSAMLInitializer;
import com.vision.saml.SamlUtils;

import org.opensaml.saml.saml2.core.Response;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;

public class HttpSecurityFilter implements Filter {
	static {
		new OpenSAMLInitializer();
	}

	Gson gson;
	SsoTokenGenerator ssoTokenGen = new SsoTokenGenerator();
	static final String DEFAULT_SECURITY_PROVIDER = "jespa.ntlm.NtlmSecurityProvider";
	static final String JESPA_FILTER_PROVIDER_STATE = "jespa.provider.state";
	static final String INDEX_REDIRECT_PAGE = "index.jsp";
	static final String INDEX_PAGE = "index.jsp";
	static final String USER_LOGIN_PAGE = "UserLogin.jsp";
	static LogStream log = null;
	jespa.security.Properties providerProperties;
	Constructor providerConstructor;
	String usernameParameter;
	String passwordParameter;
	String logoutParameter;
	String anonymousParameter;
	String fallbackLocation;
	String appName;
	String[] excludes;
	String[] groupsDenied;
	String[] groupsAllowed;
	AuthContextPool<String, AuthContext> authContexts;
	// Contains user Name as Key with connection ID
	Map<String, String> sessionUsers;
	boolean capabilitiesAcceptNtlmssp;
	boolean capabilitiesAcceptSpnego;
	boolean disableWarning;
	String name;
	ServletContext servletContext;
	Map serviceProperties;
	String propertiesPath;
	long propertiesLastModified;
	long propertiesLastStat;
	FileOutputStream logStream;
	boolean skipAuth = false;
	boolean ldapAuth = false;
	String adServers = "";
	boolean ssoFlag = false;
	String ssoFallBackUrl = "";
	String ssoBiAppUrl = "";
	String ssoTokenUrl = "";
	String ssoProductUrl = "";
	String ssoSelfbiUrl = "";
	String ssoMdmUrl = "";
	String ssoRaUrl = "";
	String ssoDqUrl = "";
	String ssoDomain = "";
	String ssoStatus = "";
	String newAccessToken = "";
	String newRefreshToken = "";
	boolean ssoAuth = false;
	String entityId = "";
	String acsUrl = "";
	String ssoLoginUrl = "";
	String ssoLogoutUrl = "";

	/*
	 * To help protect the service.password in the config file this example filter
	 * optionally encrypts it. This is the secret key used to do that.
	 */
	static final String SECRET = "Spiral Architect";
	String[] includesSaltProtect;

	public HttpSecurityFilter() {
		this.excludes = null;
		this.groupsDenied = null;
		this.groupsAllowed = null;

		this.capabilitiesAcceptNtlmssp = false;
		this.capabilitiesAcceptSpnego = false;
		this.disableWarning = false;

		this.propertiesLastModified = 0L;
		this.propertiesLastStat = 0L;
		this.logStream = null;
		this.includesSaltProtect = null;
	}

	private void init_log(Map props) throws SecurityProviderException {
		String logPath = getProperty(props, "jespa.log.path", null);
		if (logPath != null) {
			try {
				if (this.logStream != null) {
					try {
						this.logStream.close();
					} catch (IOException ioe) {
						this.logStream = null;
					}
				}
				this.logStream = new FileOutputStream(logPath, true);
				LogStream.setInstance(new TimestampedLogStream(this.logStream));
			} catch (FileNotFoundException fnfe) {
				throw new SecurityProviderException(0, fnfe.getMessage(), fnfe);
			}
		}
		log = LogStream.getInstance();
		String logLevel = getProperty(props, "jespa.log.level", null);
		if (logLevel != null)
			LogStream.setLevel(Integer.parseInt(logLevel));
	}

	private void init(boolean isUpdate) throws SecurityProviderException {
		Map props = this.serviceProperties;

		if (this.propertiesPath != null) {
			File stat = new File(this.propertiesPath);
			if (!stat.canRead()) {
				throw new SecurityProviderException(0, "Failed to read properties.path file: " + this.propertiesPath);
			}
			long lastModified = stat.lastModified();
			if (lastModified > this.propertiesLastModified) {
				this.propertiesLastModified = lastModified;
				if (log == null) {
					init_log(props);
				}
				if (LogStream.level >= 2) {
					if (!isUpdate)
						log.println(
								"HttpSecurityService: *** Properties file has been modified, re-initializing HttpSecurityService ...");
					log.println("HttpSecurityService: *** Loading properties file: " + this.propertiesPath);
				}
				try {
					java.util.Properties tmp = new java.util.Properties();
					FileInputStream fin = new FileInputStream(this.propertiesPath);
					try {
						tmp.load(fin);
						props = new HashMap(this.serviceProperties);
						props.putAll(tmp);
						isUpdate = true;
					} finally {
						fin.close();
					}
				} catch (IOException ioe) {
					throw new SecurityProviderException(0, "Failed to load properties: " + this.propertiesPath, ioe);
				}
			}
		}
		if (isUpdate) {
			init_log(props);
			this.providerProperties = new jespa.security.Properties();
			Iterator iter = props.keySet().iterator();
			while (iter.hasNext()) {
				String name = (String) iter.next();
				String value = ((String) props.get(name)).trim();
				if (name.startsWith("jcifs."))
					Config.setProperty(name, value);
				else if (name.startsWith("jespa.")) {
					if (name.endsWith(".service.password"))
						this.providerProperties.setEncryptedProperty(name.substring(6), value, null);
					else
						this.providerProperties.setProperty(name.substring(6), value);
				}
			}
			if (LogStream.level >= 4) {
				log.println("HttpSecurityService: " + this.providerProperties);
			}
			String classname = getProperty(props, "provider.classname", "jespa.ntlm.NtlmSecurityProvider");
			try {
				Class klass = Class.forName(classname);
				this.providerConstructor = klass.getConstructor(new Class[] { Map.class });
			} catch (Exception ex) {
				throw new SecurityProviderException(0,
						"Failed to acquire Constructor for provide.classname: " + classname, ex);
			}
			SecurityProvider tsp = newSecurityProvider();
			try {
				this.capabilitiesAcceptNtlmssp = tsp.getFlag("capabilities.accept.ntlmssp");
				this.capabilitiesAcceptSpnego = tsp.getFlag("capabilities.accept.spnego");
			} finally {
				tsp.dispose();
			}
			this.usernameParameter = getProperty(props, "http.parameter.username.name", null);
			this.passwordParameter = getProperty(props, "http.parameter.password.name", null);
			this.logoutParameter = getProperty(props, "http.parameter.logout.name", null);
			this.anonymousParameter = getProperty(props, "http.parameter.anonymous.name", null);
			this.fallbackLocation = getProperty(props, "fallback.location", null);
			String disable = getProperty(props, "http.parameter.password.disableWarning", null);
			this.disableWarning = ((disable != null) && (disable.equals("true")));
			this.skipAuth = Boolean.valueOf(getProperty(props, "skipAuth", "false"));
			this.appName = getProperty(props, "appName", "/Vision");
			this.ldapAuth = Boolean.valueOf(getProperty(props, "ldapAuth", "false"));
			this.adServers = getProperty(props, "adServers", "UnknownServer");
			this.ssoFlag = Boolean.valueOf(getProperty(props, "ssoFlag", "false"));
			this.ssoFallBackUrl = getProperty(props, "ssoFallBackUrl", "");
			this.ssoBiAppUrl = getProperty(props, "ssoBiAppUrl", "");
			this.ssoTokenUrl = getProperty(props, "ssoTokenUrl", "");
			this.ssoSelfbiUrl = getProperty(props, "ssoSelfbiUrl", "");
			this.ssoProductUrl = getProperty(props, "ssoProductUrl", "");
			this.ssoMdmUrl = getProperty(props, "ssoMdmUrl", "");
			this.ssoRaUrl = getProperty(props, "ssoRaUrl", "");
			this.ssoDqUrl = getProperty(props, "ssoDqUrl", "");
			this.ssoDomain = getProperty(props, "ssoDomain", "");
			this.ssoStatus = getProperty(props, "ssoStatus", "");
			this.newAccessToken = getProperty(props, "newAccessToken", "");
			this.newRefreshToken = getProperty(props, "newRefreshToken", "");
			this.ssoAuth = Boolean.valueOf(getProperty(props, "ssoAuth", "false"));
			this.entityId = getProperty(props, "entityId", null);
			this.acsUrl = getProperty(props, "acsUrl", null);
			this.ssoLoginUrl = getProperty(props, "ssoLoginUrl", null);
			this.ssoLogoutUrl = getProperty(props, "ssoLogoutUrl", null);

			try {
				this.excludes = getPropertyAsArray(props, "excludes");
				this.groupsDenied = getPropertyAsArray(props, "groups.denied");
				this.groupsAllowed = getPropertyAsArray(props, "groups.allowed");
				this.includesSaltProtect = getPropertyAsArray(props, "includesSaltProtect");
			} catch (IOException ioe) {
				throw new SecurityProviderException(0, ioe.getMessage(), ioe);
			}
			if (LogStream.level >= 1)
				log.println("HttpSecurityService: " + toString());
		}
		sessionUsers = new HashMap<String, String>(0);
	}

	public ServletContext getServletContext() {
		if (this.servletContext == null)
			throw new RuntimeException("ServletContext not provided to HttpSecurityService constructor");
		return this.servletContext;
	}

	private String[] getPropertyAsArray(Map props, String name) throws IOException {
		String str = getProperty(props, name, null);
		if (str != null)
			return Csv.parseRow(str, ',', 5);
		return null;
	}

	private String getProperty(Map props, String name, String def) {
		if (props.containsKey(name)) {
			String ret = ((String) props.get(name)).trim();
			if (ret.length() > 0)
				return ret;
		}
		return def;
	}

	private String arrayToString(String[] arr) {
		if ((arr != null) && (arr.length > 0)) {
			String ret = "";
			for (int ai = 0; ai < arr.length; ai++)
				ret = ret + ", " + arr[ai];
			return ret.substring(2);
		}
		return "";
	}

	public String toString() {
		return "name=" + this.name + ", http.parameter.username.name=" + this.usernameParameter
				+ ", http.parameter.password.name=" + this.passwordParameter + ", http.parameter.logout.name="
				+ this.logoutParameter + ", http.parameter.anonymous.name=" + this.anonymousParameter
				+ ", fallback.location=" + this.fallbackLocation + ", excludes[" + arrayToString(this.excludes) + "]"
				+ "includesSaltProtect[" + arrayToString(this.includesSaltProtect) + "]" + ", " + ", groupsDenied["
				+ arrayToString(this.groupsDenied) + "]" + ", groupsAllowed[" + arrayToString(this.groupsAllowed) + "]"
				+ ", propertiesPath=" + this.propertiesPath;
	}

	SecurityProvider newSecurityProvider() throws SecurityProviderException {
		try {
			return (SecurityProvider) this.providerConstructor.newInstance(new Object[] { this.providerProperties });
		} catch (Exception ex) {
			throw new SecurityProviderException(0, "Failed to instantiate SecurityProvider", ex);
		}
	}

	byte[] getToken(HttpServletRequest req) {

		String hdr = req.getHeader("Authorization");
		if (hdr != null) {
			if (LogStream.level >= 4)
				log.println("HttpSecurityService:   Authorization: " + hdr);

			if (hdr.startsWith("NTLM ")) {
				if (this.capabilitiesAcceptNtlmssp)
					return Base64.decode(hdr.substring(5));
			} else if (hdr.startsWith("Negotiate ")) {
				if (this.capabilitiesAcceptSpnego)
					return Base64.decode(hdr.substring(10));
			} else {
				if (LogStream.level >= 4)
					log.println("HttpSecurityService: Authentication mechanism not supported by HttpSecurityService");

				return null;
			}
			if (LogStream.level >= 3)
				log.println(
						"HttpSecurityService: SecurityProvider does not accept token type supplied by client, ignoring token");
		}
		return null;
	}

	protected Object getRequestCredential(HttpServletRequest request) throws SecurityProviderException {
		log.println("get Request Credential");
		if ((this.usernameParameter != null) && (this.passwordParameter != null)) {
			String acctname = request.getParameter(this.usernameParameter);
			log.println("get Request Credential logger" + acctname);
			if (acctname != null) {
				acctname = acctname.trim();
				if (acctname.length() > 0) {
					String password = request.getParameter(this.passwordParameter);
					char[] passwordChars = null;
					KeyPair keys = (KeyPair) request.getSession().getAttribute("keys");
					if (password != null && keys != null) {
						password = JCryptionUtil.decrypt(password.trim(), keys);
						passwordChars = password.toCharArray();
						if (LogStream.level >= 4)
							log.println("HttpSecurityService: Username and password supplied: " + acctname);
					} else if (keys == null) {
						log.println("acctname: " + acctname + " Unable to fetch Keys from session");
						// passwordChars = password.toCharArray();
						return null;
					}
					return new PasswordCredential(acctname, passwordChars);
				}
			}
		}
		return null;
	}

	protected boolean isLogout(HttpServletRequest request) throws ServletException {
		return (this.logoutParameter != null) && (request.getParameter(this.logoutParameter) != null);
	}

	protected boolean isAnonymous(HttpServletRequest request) throws ServletException {
		return (this.anonymousParameter != null) && (request.getParameter(this.anonymousParameter) != null);
	}

	private static boolean wildcmp(String exp, String str) {
		int slen = str.length();
		int elen = exp.length();
		int ep;
		int sp;
		int ei;
		int si = ei = sp = ep = 0;

		while ((si < slen) && ((ei == elen) || (exp.charAt(ei) != '*'))) {
			if ((ei == elen) || ((exp.charAt(ei) != str.charAt(si)) && (exp.charAt(ei) != '?')))
				return false;
			si++;
			ei++;
		}
		while (si < slen) {
			if ((ei < elen) && (exp.charAt(ei) == '*')) {
				ei++;
				if (ei == elen)
					return true;
				ep = ei;
				sp = si + 1;
				continue;
			}
			if ((ei < elen) && ((exp.charAt(ei) == str.charAt(si)) || (exp.charAt(ei) == '?'))) {
				ei++;
				si++;
				continue;
			}
			ei = ep;
			si = sp++;
		}
		while ((ei < elen) && (exp.charAt(ei) == '*')) {
			ei++;
		}
		return ei == elen;
	}

	protected String getRequestPath(HttpServletRequest request) throws ServletException {
		try {
			return new URI(request.getRequestURI()).normalize().getPath();
		} catch (URISyntaxException se) {
			if (LogStream.level >= 3)
				se.printStackTrace(log);
			throw new ServletException("Failed to compose request path", se);
		}
	}

	protected boolean isProtected(HttpServletRequest request) throws ServletException {
		String rpath = null;
		boolean result = true;
		if (this.excludes != null) {
			if (request.getRequestURI() != null
					&& request.getRequestURI().contains(request.getContextPath() + "/files")) {
				result = false;
			} else {
				rpath = getRequestPath(request);
				String cpath = request.getContextPath();
				if (!rpath.startsWith(cpath)) {
					if (LogStream.level >= 3)
						log.println("HttpSecurityService: Request path does not start with context path: " + cpath);
				} else {
					rpath = rpath.substring(cpath.length());
					if ("/".equalsIgnoreCase(rpath) || "/EncryptionServlet".equalsIgnoreCase(rpath)) {
						return false;
					}
					if (rpath.startsWith("/")) {
						rpath = rpath.substring(1, rpath.length());
					}
					if (LogStream.level >= 5)
						log.println("HttpSecurityService: Excludes request path [" + rpath + "]");

					for (int ei = 0; ei < this.excludes.length; ei++) {
						if (LogStream.level >= 6)
							log.println(
									"HttpSecurityService: Checking excludes expression [" + this.excludes[ei] + "]");

						if (wildcmp(this.excludes[ei], rpath)) {
							if (LogStream.level >= 4)
								log.println(
										"HttpSecurityService: Protection bypassed by exclude: " + this.excludes[ei]);

							result = false;
						}
						if (LogStream.level >= 6)
							log.println("HttpSecurityService: Exclude expression did not match");
					}
				}
			}
		}
		return result;
	}

	protected void isAllowedAccess(SecurityProvider provider, HttpServletRequest req, HttpServletResponse rsp)
			throws SecurityProviderException {
		HttpSession ssn = req.getSession(false);
		if (provider != null) {
			Account acct = provider.getAccount(null, null);
			if (acct == null) {
				if ((this.groupsAllowed != null) || (this.groupsDenied != null)) {
					if (LogStream.level >= 4) {
						log.println(
								"HttpSecurityService: SecurityProvider does not have a default Account - group based access control will be ignored");
					}
				}
				return;
			}
			if (this.groupsDenied != null) {
				for (int gi = 0; gi < this.groupsDenied.length; gi++) {
					if (acct.isMemberOf(this.groupsDenied[gi])) {
						throw new SecurityProviderException(7,
								provider.getIdentity() + " denied access by groups.denied: " + this.groupsDenied[gi]);
					}
				}
			}
			if (acct != null && this.groupsAllowed != null) {
				for (int gi = 0; gi < this.groupsAllowed.length; gi++) {
					if (acct.isMemberOf(this.groupsAllowed[gi])) {
						return;
					}
				}
			}
			String connectionId = getConnectionId(req);
			if (ssn.getAttribute("userDetails") == null || SessionContextHolder.isSessionExpired(connectionId)) {
				if (LogStream.level > 2) {
					log.println("HttpSecurityFilter: " + acct.getProperty("sAMAccountName")
							+ " successfully authenticated against " + acct.getProperty("sAMAccountName"));
				}
				ssn.setAttribute("ntLoginDetails", acct.getProperty("sAMAccountName"));
				if (!SessionContextHolder.isSessionExpired(connectionId)) {
					SessionContextHolder.expireSession(connectionId);
					ssn = req.getSession(true);
					ssn.setAttribute("ntLoginDetails", acct.getProperty("sAMAccountName"));
				}
				login(req, rsp, (String) acct.getProperty("sAMAccountName"));
			} else {
				SessionContextHolder.addOrUpdate(connectionId, ssn);
				ssn.setAttribute("sessionToken", SessionContextHolder.encodedSessionId(connectionId));
				SessionContextHolder.setContext(SessionContextHolder.getUserDetails(connectionId));
			}
		}
		return;
	}

	private void login(HttpServletRequest request, HttpServletResponse response, String userId)
			throws SecurityProviderException {
		AuthenticationBean authenticationBean = (AuthenticationBean) SpringBeanFinder.lookUp("authenticationBean");
		if (!authenticationBean.processLogin(request, response)) {
			if (LogStream.level >= 4) {
				log.println(("Authentication denied for user:" + userId));
			}
			throw new SecurityProviderException(SecurityProviderException.STATUS_ACCESS_DENIED,
					"Authentication denied for user:" + userId);
		}
	}

	private void updateUnsuccessfulLoginAttempts(String userId) {
		AuthenticationBean authenticationBean = (AuthenticationBean) SpringBeanFinder.lookUp("authenticationBean");
		authenticationBean.updateUnsuccessfulLoginAttempts(userId);
	}

	String getRequestHeaders(HttpServletRequest req) {
		String str = "";
		Enumeration e1 = req.getHeaderNames();
		while (e1.hasMoreElements()) {
			String name = (String) e1.nextElement();
			Enumeration e2 = req.getHeaders(name);
			while (e2.hasMoreElements()) {
				String value = (String) e2.nextElement();
				str = str + " | " + name + "=" + value;
			}
		}
		if (str.length() > 0) {
			str = str.substring(3);
		}
		return str;
	}

	void logSessionAttributes(HttpServletRequest req) {
		HttpSession ssn = req.getSession(true);
		String str = "";
		if (ssn != null) {
			Enumeration e = ssn.getAttributeNames();
			while (e.hasMoreElements()) {
				String name = (String) e.nextElement();
				str = str + " | " + name + ": ";
				Object value = ssn.getAttribute(name);
				if ((value instanceof byte[]))
					str = str + "byte[" + ((byte[]) (byte[]) value).length + "]";
				else {
					str = str + "" + value;
				}
			}
		}
		if (str.length() > 0) {
			str = str.substring(2);
		}
	}

	protected String getConnectionId(HttpServletRequest req) throws SecurityProviderException {
		String cid = req.getHeader("Jespa-Connection-Id");
		if (cid != null) {
			return cid;
		}
		return req.getSession(true).getId();
	}

	String _getConnectionId(HttpServletRequest req) throws SecurityProviderException {
		return getConnectionId(req);
	}

	void storeProviderState(HttpSession ssn, SecurityProvider provider, String id) throws SecurityProviderException {
		if (LogStream.level >= 4) {
			log.println("HttpSecurityService: " + id + ": Installing SecurityProvider state");
		}
		int interval = ssn.getMaxInactiveInterval();
		if (interval <= 30000) {
			log.println("HttpSecurityService: MaxInactiveInterval is short (" + interval / 60
					+ " minutes), session-timeout = 600 is recommended");
		}
		byte[] providerState = (byte[]) (byte[]) provider.exportState();
		ssn.setAttribute("jespa.provider.state", providerState);
		if (LogStream.level >= 4)
			log.println("HttpSecurityService: " + id + ": SecurityProvider state installed");
	}

	AuthContext getAuthContext(String connectionId) throws SecurityProviderException {
		AuthContext ctx;
		synchronized (this.authContexts) {
			ctx = (AuthContext) this.authContexts.get(connectionId);
			if (ctx == null) {
				ctx = new AuthContext(connectionId);
				this.authContexts.put(connectionId, ctx);
			}
		}
		return ctx;
	}

	AuthContext removeAuthContext(String connectionId) throws SecurityProviderException {
		synchronized (this.authContexts) {
			AuthContext value = this.authContexts.get(connectionId);
			if (value != null) {
				this.authContexts.dispose(this.authContexts.remove(connectionId));
			}
			return value;
		}
	}

	public static String readPublicKeyFromClasspath(String fileName) {
		StringBuilder keyContents = new StringBuilder();
		try (InputStream inputStream = CertificateReader.class.getClassLoader().getResourceAsStream(fileName);
				BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
			String line;
			while ((line = reader.readLine()) != null) {
				keyContents.append(line).append("\n");
			}
		} catch (IOException | NullPointerException e) {
			e.printStackTrace(); // Handle exception as needed
			return null;
		}
		return keyContents.toString().trim();
	}

	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {
		if (this.propertiesPath != null) {
			synchronized (this) {
				if (System.currentTimeMillis() > this.propertiesLastStat) {
					try {
						init(false);
					} catch (SecurityProviderException spe) {
						throw new ServletException("Failed to re-initialize HttpSecurityService", spe);
					} finally {
						this.propertiesLastStat = (System.currentTimeMillis() + 5000L);
					}
				}
			}
		}
		HttpServletRequest req = (HttpServletRequest) request;
		String rpath = getRequestPath(req);
		
		
		if (isSaltProtected(req)) {
			/* Salt Checking for csrf - Start */
//			  Get the salt sent with the request
			String salt = (String) req.getParameter("csrfPreventionSalt");
			if (rpath.contains("welcome.htm") && ValidationUtil.isValid(salt) && salt.startsWith("crypter")) { // Check
																												// if																								// the
																												// salt
							System.out.println("first welcome.htm -->");																			// needs
																												// to be
																												// decrypted
				KeyPair keys = (KeyPair) req.getSession().getAttribute("keys");
				salt = JCryptionUtil.decrypt(salt.substring(7, salt.length()).trim(), keys);
			}

			if (rpath.contains("loadWidgetData.html") && !ValidationUtil.isValid(salt)) { // This condition will be
																							// satisfied at time of
																							// reload
				String source = getRequestHeaders(req);
				String sourceArr[] = source.split("\\|");
				for (String srcTemp : sourceArr) {
					if (srcTemp.startsWith(" referer")) {
						if (srcTemp.indexOf("csrfPreventionSalt=") > 0) {
							source = srcTemp.substring(srcTemp.indexOf("csrfPreventionSalt="), srcTemp.length());
						}
					}
				}
				Matcher regexMatcher = Pattern.compile("csrfPreventionSalt=(.*?) | ").matcher(source);
				salt = regexMatcher.find() ? regexMatcher.group(1) : "";
				if (ValidationUtil.isValid(salt) && salt.startsWith("crypter")) {
					KeyPair keys = (KeyPair) req.getSession().getAttribute("keys");
					salt = JCryptionUtil.decrypt(salt.substring(7, salt.length()).trim(), keys);
				}
			}

//			  Validate that the salt is in the cache
			@SuppressWarnings("unchecked")
			Cache<String, Boolean> csrfPreventionSaltCache = (Cache<String, Boolean>) req.getSession()
					.getAttribute("csrfPreventionSaltCache");

			if (csrfPreventionSaltCache != null && salt != null && csrfPreventionSaltCache.getIfPresent(salt) != null) {
//				  If the salt is in the cache, we move on
//				  chain.doFilter(request, response);
			} else {
				// Otherwise we throw an exception aborting the request flow
				throw new ServletException("Potential CSRF detected!! Inform a scary sysadmin ASAP.");
			}
			/* Salt Checking for csrf - End */
		}
		HttpStatusServletResponse rsp = new HttpStatusServletResponse((HttpServletResponse) response);
		// rsp.addHeader("Connection", "Keep-Alive");
		// rsp.addHeader("Keep-Alive", "timeout=60000");
		HttpSession ssn = req.getSession(true);

		ssn.setAttribute("ssoFlag", ssoFlag);
		ssn.setAttribute("ssoFallBackUrl", ssoFallBackUrl);
		ssn.setAttribute("ssoBiAppUrl", ssoBiAppUrl);
		ssn.setAttribute("ssoTokenUrl", ssoTokenUrl);
		ssn.setAttribute("ssoSelfbiUrl", ssoSelfbiUrl);
		ssn.setAttribute("ssoProductUrl", ssoProductUrl);
		ssn.setAttribute("ssoMdmUrl", ssoMdmUrl);
		ssn.setAttribute("ssoRaUrl", ssoRaUrl);
		ssn.setAttribute("ssoDqUrl", ssoDqUrl);
		ssn.setAttribute("ssoDomain", ssoDomain);
		ssn.setAttribute("ssoStatus", ssoStatus);
		ssn.setAttribute("newAccessToken", newAccessToken);
		ssn.setAttribute("newRefreshToken", newRefreshToken);
		// For IE User Login Issue
		rsp.setHeader("Cache-Control", "no-cache");
		rsp.setHeader("Cache-Control", "no-store");
		rsp.setDateHeader("Expires", 0);
		rsp.setHeader("Pragma", "no-cache");
		// For IE User Login Issue
		//String samlResponse = req.getParameter("SAMLResponse");
		String samlResponse = null;
		try {
		    samlResponse = req.getParameter("SAMLResponse");
		    System.out.println("HTTP Method: " + ((HttpServletRequest) request).getMethod());
		    System.out.println("Content-Type: " + request.getContentType());
		    
		    Enumeration<String> parameterNames = req.getParameterNames();

		    while (parameterNames.hasMoreElements()) {
		        String paramName = parameterNames.nextElement();
		        String paramValue = req.getParameter(paramName);
		        System.out.println("Parameter--->: " + paramName + " = " + paramValue);
		    }
		    
		    System.out.println("SAMLResponse received: " + samlResponse);
		} catch (Exception e) {
		    System.out.println("Error while getting SAMLResponse parameter from request");
		    e.printStackTrace();
		}


		boolean isProtected = isProtected(req);
		boolean isLogout = false;
		boolean isAnonymous = false;
		boolean isUnauthorized = true;
		boolean isChallengeRequired = false;
		SecurityProvider provider = null;
		byte[] token = null;
		Object credential = null;
		String connectionId = "";

		AuthContext ctx = null;
		isLogout = isLogout(req);

		try {
			connectionId = getConnectionId(req);
			ssn.setAttribute("skipAuthentication", skipAuth);
			ssn.setAttribute("ssoAuth", ssoAuth);
			ssn.setAttribute("ssoLogoutUrl", ssoLogoutUrl);

			if (skipAuth) {
				if (ssn.getAttribute("userDetails") != null) {
					SessionContextHolder.addOrUpdate(connectionId, ssn);
					ssn.setAttribute("sessionToken", SessionContextHolder.encodedSessionId(connectionId));
					SessionContextHolder.setContext(SessionContextHolder.getUserDetails(connectionId));
				} else {
					String user = System.getProperty("user.name");
					ssn.setAttribute("ntLoginDetails", user);
					login(req, rsp, user);
				}
				chain.doFilter(request, response);
				return;
			} else if (ssoFlag) {
				try {
					connectionId = getConnectionId(req);
					String ssoToken = "";
					String refreshToken = "";
					if (ValidationUtil.isValid(req.getHeader("Authorization"))) {
						String bearerToken = req.getHeader("Authorization").replaceAll("Bearer ", "");
						String[] tokensArr = bearerToken.split("!@#");
						ssoToken = tokensArr[0];
						if (tokensArr.length == 2)
							refreshToken = tokensArr[1];
					}
					if (rpath.contains("ExportXlsServlet")) {
						AuthenticationBean authenticationBean = (AuthenticationBean) SpringBeanFinder
								.lookUp("authenticationBean");
						if (ValidationUtil.isValid(ssn) && ValidationUtil.isValid(ssn.getAttribute("userDetails"))) {// TestingLOg
							VisionUsersVb visionUsersVb = (VisionUsersVb) ssn.getAttribute("userDetails");
							authenticationBean.writeUserSSOLoginAudit(req, ssoToken, refreshToken,
									visionUsersVb.getUserLoginId(), visionUsersVb.getVisionId(), "ExportXlsServlet",
									visionUsersVb.getCountry(), visionUsersVb.getLeBook(), rpath);
						}
						VisionUsersVb visionUsersVb = (VisionUsersVb) ssn.getAttribute("userDetails");
						String userName = visionUsersVb.getUserLoginId();
						ssn.setAttribute("ntLoginDetails", visionUsersVb.getUserLoginId());
						if (ValidationUtil.isValid(ssn.getAttribute("userDetails"))) {
							visionUsersVb = (VisionUsersVb) ssn.getAttribute("userDetails");
							SessionContextHolder.setContext(visionUsersVb);
						} else {
							login(req, rsp, userName);
							isUnauthorized = false;
							visionUsersVb = (VisionUsersVb) ssn.getAttribute("userDetails");
							SessionContextHolder.setContext(visionUsersVb);
						}
						chain.doFilter(request, response);
						return;
					} else if (ValidationUtil.isValid(ssoToken) && !"undefined".equalsIgnoreCase(ssoToken)) {
						AuthenticationBean authenticationBean = (AuthenticationBean) SpringBeanFinder
								.lookUp("authenticationBean");
						if (ValidationUtil.isValid(ssn) && ValidationUtil.isValid(ssn.getAttribute("userDetails"))) {// TestingLOg
							VisionUsersVb visionUsersVb = (VisionUsersVb) ssn.getAttribute("userDetails");
							authenticationBean.writeUserSSOLoginAudit(req, ssoToken, refreshToken,
									visionUsersVb.getUserLoginId(), visionUsersVb.getVisionId(),
									"Login using SSO Token", visionUsersVb.getCountry(), visionUsersVb.getLeBook(),
									rpath);
						}
						UserModel jwtModel = parseJwtTokenForSSO(ssoToken);
						if (!checkAccessProductAvail(jwtModel)) {
							redirectSsoProductPage(rsp);
							return;
						}
						ssn.setAttribute("globalProductList", jwtModel.getGlobalProductList());
						ssn.setAttribute("productList", jwtModel.getProductList());
						if (isJwtTokenExpired(jwtModel.getExp())) {
							if (ValidationUtil.isValid(ssn)
									&& ValidationUtil.isValid(ssn.getAttribute("userDetails"))) {// TestingLOg
								VisionUsersVb visionUsersVb = (VisionUsersVb) ssn.getAttribute("userDetails");
								authenticationBean.writeUserSSOLoginAudit(req, ssoToken, refreshToken,
										visionUsersVb.getUserLoginId(), visionUsersVb.getVisionId(),
										"JWT Token got expired", visionUsersVb.getCountry(), visionUsersVb.getLeBook(),
										rpath);
							}
							if (ValidationUtil.isValid(refreshToken)) {
								String clientIdSecret = authenticationBean.getOAUTHCLIENTDETAILS();
								if (!ValidationUtil.isValid(clientIdSecret) && rpath.contains("PoolCodes.htm")) {
									if (ValidationUtil.isValid(ssn)
											&& ValidationUtil.isValid(ssn.getAttribute("userDetails"))) {// TestingLOg
										VisionUsersVb visionUsersVb = (VisionUsersVb) ssn.getAttribute("userDetails");
										authenticationBean.writeUserSSOLoginAudit(req, ssoToken, refreshToken,
												visionUsersVb.getUserLoginId(), visionUsersVb.getVisionId(),
												"OAUTHCLIENTDETAILS- OAUTH_URL_NOT_WORKING", visionUsersVb.getCountry(),
												visionUsersVb.getLeBook(), rpath);
									}
									req.setAttribute("Status", "OAUTH_URL_NOT_WORKING");
									ssn.setAttribute("ssoStatus", "OAUTH_URL_NOT_WORKING");
									forwardToJsp(req, rsp, INDEX_PAGE);
									return;
								}
								ArrayList ssoAccessRefreshToken = ssoTokenGen.getSsoToken(refreshToken, clientIdSecret,
										ssoTokenUrl);
								if (ssoAccessRefreshToken != null && ssoAccessRefreshToken.size() > 0
										&& rpath.contains("PoolCodes.htm")) {
									if (ssoAccessRefreshToken.size() == 1) {
										String errorText = (String) ssoAccessRefreshToken.get(0);
										if (errorText.contains("Invalid refresh token (expired)")) {
											if (ValidationUtil.isValid(ssn)
													&& ValidationUtil.isValid(ssn.getAttribute("userDetails"))) {// TestingLOg
												VisionUsersVb visionUsersVb = (VisionUsersVb) ssn
														.getAttribute("userDetails");
												authenticationBean.writeUserSSOLoginAudit(req, ssoToken, refreshToken,
														visionUsersVb.getUserLoginId(), visionUsersVb.getVisionId(),
														"Invalid refresh token (expired)", visionUsersVb.getCountry(),
														visionUsersVb.getLeBook(), rpath);
											}
											ssn.setAttribute("ssoStatus", "Refresh token (expired)");
											req.setAttribute("Status", "Refresh token (expired)");
										} else {
											if (ValidationUtil.isValid(ssn)
													&& ValidationUtil.isValid(ssn.getAttribute("userDetails"))) {// TestingLOg
												VisionUsersVb visionUsersVb = (VisionUsersVb) ssn
														.getAttribute("userDetails");
												authenticationBean.writeUserSSOLoginAudit(req, ssoToken, refreshToken,
														visionUsersVb.getUserLoginId(), visionUsersVb.getVisionId(),
														"SSO Token Gen- OAUTH_URL_NOT_WORKING",
														visionUsersVb.getCountry(), visionUsersVb.getLeBook(), rpath);
											}
											ssn.setAttribute("ssoStatus", "OAUTH_URL_NOT_WORKING");
											req.setAttribute("Status", "OAUTH_URL_NOT_WORKING");
										}
										forwardToJsp(req, rsp, INDEX_PAGE);
										return;
									} else {
										if (ValidationUtil.isValid(ssn)
												&& ValidationUtil.isValid(ssn.getAttribute("userDetails"))) {// TestingLOg
											VisionUsersVb visionUsersVb = (VisionUsersVb) ssn
													.getAttribute("userDetails");
											authenticationBean.writeUserSSOLoginAudit(req,
													ssoAccessRefreshToken.get(0).toString(),
													ssoAccessRefreshToken.get(1).toString(),
													visionUsersVb.getUserLoginId(), visionUsersVb.getVisionId(),
													"NEW_TOKEN", visionUsersVb.getCountry(), visionUsersVb.getLeBook(),
													rpath);
										}
										req.setAttribute("newAccessToken", ssoAccessRefreshToken.get(0));
										req.setAttribute("newRefreshToken", ssoAccessRefreshToken.get(1));
										req.setAttribute("Status", "NEW_TOKEN");
										ssn.setAttribute("ssoStatus", "NEW_TOKEN");
										ssn.setAttribute("newAccessToken", ssoAccessRefreshToken.get(0));
										ssn.setAttribute("newRefreshToken", ssoAccessRefreshToken.get(1));
										forwardToJsp(req, rsp, INDEX_PAGE);
										return;
									}
								} else if (rpath.contains("PoolCodes.htm")) {
									if (ValidationUtil.isValid(ssn)
											&& ValidationUtil.isValid(ssn.getAttribute("userDetails"))) {// TestingLOg
										VisionUsersVb visionUsersVb = (VisionUsersVb) ssn.getAttribute("userDetails");
										authenticationBean.writeUserSSOLoginAudit(req, ssoToken, refreshToken,
												visionUsersVb.getUserLoginId(), visionUsersVb.getVisionId(),
												"SSO Token Gen- OAUTH_URL_NOT_WORKING - Getting null",
												visionUsersVb.getCountry(), visionUsersVb.getLeBook(), rpath);
									}
									ssn.setAttribute("ssoStatus", "OAUTH_URL_NOT_WORKING");
									req.setAttribute("Status", "OAUTH_URL_NOT_WORKING");
									forwardToJsp(req, rsp, INDEX_PAGE);
									return;
								}
							}
						} else {
							String userName = jwtModel.getUser_name();
							ssn.setAttribute("ntLoginDetails", userName);
							VisionUsersVb visionUsersVb = null;
							if (ValidationUtil.isValid(ssn.getAttribute("userDetails"))) {
								visionUsersVb = (VisionUsersVb) ssn.getAttribute("userDetails");
							} else {
								login(req, rsp, userName);
								isUnauthorized = false;
								visionUsersVb = (VisionUsersVb) ssn.getAttribute("userDetails");
							}
							authenticationBean.writeUserSSOLoginAudit(req, ssoToken, refreshToken,
									visionUsersVb.getUserLoginId(), visionUsersVb.getVisionId(), "Login",
									visionUsersVb.getCountry(), visionUsersVb.getLeBook(), rpath);
						}
						String userName = jwtModel.getUser_name();
						ssn.setAttribute("ntLoginDetails", userName);
						if (ValidationUtil.isValid(ssn.getAttribute("userDetails"))) {
							VisionUsersVb visionUsersVb = (VisionUsersVb) ssn.getAttribute("userDetails");
							SessionContextHolder.setContext(visionUsersVb);
						} else {
							login(req, rsp, userName);
							isUnauthorized = false;
							VisionUsersVb visionUsersVb = (VisionUsersVb) ssn.getAttribute("userDetails");
							SessionContextHolder.setContext(visionUsersVb);
						}
						chain.doFilter(request, response);
						return;
					}
				} catch (Exception e) {
					e.printStackTrace();
				}
			} else if (!isProtected && !isLogout) {
				chain.doFilter(request, response);
				return;
			} else if (ssn.getAttribute("userDetails") != null && !SessionContextHolder.isSessionExpired(connectionId)
					&& !isLogout) {
				/* try{ */
				VisionUsersVb context = (VisionUsersVb) ssn.getAttribute("userDetails");
				String requestUserId = request.getParameter("username");
				if (rpath.contains("Login.do") && ValidationUtil.isValid(requestUserId)
						&& !requestUserId.equalsIgnoreCase(context.getUserLoginId())) {
					KeyPair keys = (KeyPair) ssn.getAttribute("keys");
					ssn.invalidate();
					context = null;
					SessionContextHolder.expireSession(connectionId);
					ssn = req.getSession(true);
					ssn.setAttribute("keys", keys);
				} else {
					SessionContextHolder.addOrUpdate(connectionId, ssn);
					ssn.setAttribute("sessionToken", SessionContextHolder.encodedSessionId(connectionId));
					SessionContextHolder.setContext(SessionContextHolder.getUserDetails(connectionId));
					// Handle F5 requests
					if (rpath != null && rpath.contains("Login.do")) {
						forwardToJsp(req, rsp, INDEX_REDIRECT_PAGE);
					} else {
						chain.doFilter(request, response);
					}
					return;
				}
			} else if (ssoAuth && !isLogout) {
				
				/*System.out.println("ssoAuth---->ssoAuth"+ssoAuth);
				
				System.out.println("samlResponse---------************>"+samlResponse);
				
				System.out.println("rpath-------************->"+rpath);
				System.out.println("tst ->samlResponse");*/

				if (samlResponse == null && rpath != null) {
					System.out.println("samlResponse--->"+samlResponse);
					
					
					String loginUrl = ssoLoginUrl;
					System.out.println("loginUrl-->"+loginUrl);
					
					    rsp.sendRedirect(loginUrl);
		
					System.out.println("after --->rsp.sendRedirect(loginUrl);----->"+loginUrl);
				
						chain.doFilter(request, response);
					return;
				} else if (samlResponse != null && rpath.contains("welcome.htm")
						&& ssn.getAttribute("userDetails") != null) {
					
					System.out.println("seconnd htm --->2");
					System.out.println("%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%welcome.htm------>");
					
					forwardToJsp(req, rsp, INDEX_REDIRECT_PAGE);
					return;
				}
			} else if ((rpath.contains("Login.do") && !ValidationUtil.isValid(request.getParameter("username")))
					|| ((rpath.contains("welcome.htm") || rpath.contains("index.jsp"))
							&& ssn.getAttribute("userDetails") == null
							&& "UserLogin.jsp".equalsIgnoreCase(fallbackLocation))) {
				System.out.println("3. welcome.htm ---->3");
				
				System.out.println("else if&&&&&&&&&&&& --->");
				if (rpath.contains("Login.do") || rpath.contains("VisionBI")) {
					EncryptionServlet.genrateKey(req, rsp, true);
					
					System.out.println("rpath.contains VisionBI");
				}
				forwardToJsp(req, rsp, USER_LOGIN_PAGE);
				return;
			}
		} catch (SecurityProviderException e) {
			System.out.println("erorr");
			e.printStackTrace();
			e.printStackTrace();
		}
		boolean isForbidden = (!this.capabilitiesAcceptSpnego) && (!this.capabilitiesAcceptNtlmssp);
		if (LogStream.level >= 3) {
			log.println("HttpSecurityService: C: " + req.getMethod() + " " + getRequestPath(req));
		}
		if (LogStream.level >= 4) {
			log.println("HttpSecurityService: Request Headers: " + getRequestHeaders(req));
			if (LogStream.level >= 5)
				logSessionAttributes(req);
		}
		try {
			if (isLogout) {
				if (LogStream.level >= 4) {
					log.println("HttpSecurityService: isLogout=true, removing provider state");
				}
				ssn.removeAttribute("jespa.provider.state");
				connectionId = getConnectionId(req);
				SessionContextHolder.expireSession(connectionId);
				isChallengeRequired = isUnauthorized = isProtected;
				try {
					ctx = getAuthContext(connectionId);
					removeAuthContext(connectionId);
					ctx = null;
				} catch (Exception exception) {
				}
				ssn.invalidate();
				return;

			} else {
				if (LogStream.level >= 4) {
					log.println("HttpSecurityService: Loading session state from session " + ssn.getId());
				}
				byte[] providerState = (byte[]) (byte[]) ssn.getAttribute("jespa.provider.state");
				if (providerState != null) {
					if (LogStream.level >= 4)
						log.println("HttpSecurityService: Importing provider state");
					try {
						provider = newSecurityProvider();
						provider.importState(providerState);
						isUnauthorized = false;
						isChallengeRequired = false;
					} catch (SecurityProviderException spe) {
						if (LogStream.level >= 1) {
							spe.printStackTrace(log);
						}
						provider = null;
						ssn.removeAttribute("jespa.provider.state");
					}
				} else {
					isChallengeRequired = isUnauthorized = isProtected;
					if (LogStream.level >= 4) {
						log.println("HttpSecurityService: No provider state: isProtected=" + isProtected);
					}
				}
			}
			if ((provider == null) && ((isAnonymous = isAnonymous(req)))) {
				if (LogStream.level >= 4)
					log.println("HttpSecurityService: isAnonymous=true, installing anonymous provider state");
				try {
					provider = newSecurityProvider();
					provider.put("anonymous", "1");
					storeProviderState(ssn, provider, getConnectionId(req));
					isUnauthorized = false;
					isChallengeRequired = false;
				} catch (SecurityProviderException spe) {
					if (LogStream.level >= 1) {
						spe.printStackTrace(log);
					}
					if (provider != null) {
						provider.dispose();
						provider = null;
					}
				}
			}
			if ((this.capabilitiesAcceptSpnego) || (this.capabilitiesAcceptNtlmssp)) {
				token = getToken(req);
				if (token != null) {
					connectionId = getConnectionId(req);
					if (LogStream.level >= 4) {
						log.println("HttpSecurityService: " + connectionId + ": token.length=" + token.length);
					}
					ctx = getAuthContext(connectionId);
					try {
						token = ctx.provider.acceptSecContext(token, 0, token.length);
						isChallengeRequired = token != null;
						if (!ctx.provider.isComplete()) {
							if (LogStream.level >= 4) {
								log.println("HttpSecurityService: " + connectionId
										+ ": provider.isComplete=false, isUnauthorized=true");
							}
							isUnauthorized = true;
						} else {
							if (LogStream.level >= 2) {
								log.println("HttpSecurityService: " + connectionId + ": " + ctx.provider.getIdentity()
										+ " successfully authenticated");
							}
							removeAuthContext(connectionId);
							if (provider == null) {
								isAllowedAccess(ctx.provider, req, rsp);
								storeProviderState(ssn, ctx.provider, connectionId);
								provider = ctx.provider;
								isUnauthorized = false;
							} else {
								if (LogStream.level >= 4) {
									log.println("HttpSecurityService: " + connectionId
											+ ": Disposing auth context for existing provider: " + provider.getName());
								}
								ctx.provider.dispose();
							}
						}
					} catch (SecurityProviderException spe) {
						spe.printStackTrace();
						if (ctx != null && ctx.provider != null) {
							System.out.println((String) ctx.provider.get("ntlmssp.account.name"));
						}
						if (spe != null && "Not a Type 1 message.".equalsIgnoreCase(spe.getMessage())) {
							token = null;
							removeAuthContext(connectionId);
						} else {
							if (LogStream.level >= 2) {
								log.println("HttpSecurityService: " + connectionId + ": Authentication failed: "
										+ spe.getMessage());
								if (LogStream.level >= 4) {
									spe.printStackTrace(log);
								}
							}
							String loginAttempts = (String) ssn.getAttribute("LoginAttempts");
							if (ValidationUtil.isValidId(loginAttempts)) {
								/*
								 * if(Integer.parseInt(loginAttempts) >=3){ ssn.setAttribute("loginStatus",
								 * "User has been locked. More than 3 Invalid attempts" ); }
								 */
								if (Integer.parseInt(loginAttempts) > 2) {
									token = null;
									removeAuthContext(connectionId);
									ssn.removeAttribute("LoginAttempts");
									forwardToJsp(req, (HttpServletResponse) response, USER_LOGIN_PAGE);
									return;
								}
								ssn.setAttribute("LoginAttempts", String.valueOf(Integer.parseInt(loginAttempts) + 1));
							} else {
								ssn.setAttribute("LoginAttempts", "1");
							}
							if (spe.getCode() == SecurityProviderException.STATUS_INVALID_CREDENTIALS) {
								updateUnsuccessfulLoginAttempts((String) ctx.provider.get("ntlmssp.account.name"));
							}
						}
					}
				}
			} else {
				if (LogStream.level >= 4) {
					log.println("HttpSecurityService: SecurityProvider does not support token authentication");
				}
				isChallengeRequired = false;
			}

			if (token == null) {
				log.println("Before Request Credentials!!!");
				credential = getRequestCredential(req);
				log.println("After Request Credentials!!!");
				if (LogStream.level >= 4)
					log.println("HttpSecurityService: credential=" + credential);

				log.println("credential:" + credential);
				if (ssoAuth) {
					
					
					System.out.println("ssoAuth------------------>"+ssoAuth);
					System.out.println("samlResponse---------------->"+samlResponse);
					if (samlResponse != null) {
						
						System.out.println("samlResponse---------------->"+samlResponse);
						try {
							// Parse and validate the SAML Response
							XMLObject samlObject = SamlUtils.parseSAMLResponse(samlResponse); // Utility class for SAML
							Response samlResponseObj = (Response) samlObject;

							String publicKeyPath = "VisionBISSO.cer";
							String PUBLIC_KEY = readPublicKeyFromClasspath(publicKeyPath);

							boolean isValid = SamlUtils.validateSignature(samlResponseObj, PUBLIC_KEY); // Validate the
									System.out.println("isvalid");																	// signature
							if (isValid) {
								System.out.println("is valid --->"+isValid);
								// Extract user details from SAML response
								String username = SamlUtils.extractUsername(samlResponseObj);
								// Store user details in the session
								ssn.setAttribute("authenticatedUser", username);
								// session.setAttribute("userDetails", username);

								if (ssn.getAttribute("userDetails") != null) {
									SessionContextHolder.addOrUpdate(connectionId, ssn);
									ssn.setAttribute("sessionToken",
											SessionContextHolder.encodedSessionId(connectionId));
									SessionContextHolder.setContext(SessionContextHolder.getUserDetails(connectionId));
								}
								token = getToken(req);
								// String userId = session.getAttribute("authenticatedUser").toString();
								ssn.setAttribute("ntLoginDetails", username);
								String adServerslst[] = null;
								boolean isAuthDomain = false;
								if ("SKIP".equalsIgnoreCase(adServers)) {
									isAuthDomain = true;
									try {
										login(req, rsp, username);
									} catch (SecurityProviderException e) {
										e.printStackTrace();
									}
									isUnauthorized = false;
									isChallengeRequired = false;
									// chain.doFilter(request, response);
								}
								chain.doFilter(request, response);
								// return;
							} else {
								throw new SecurityException("Invalid SAML Response Signature");
							}
						} catch (Exception e) {
							throw new ServletException("Failed to process SAML Response", e);
						}
					}

					if (ssn.getAttribute("authenticatedUser") == null) {
						
						System.out.println("response-->ssoLoginUrl-->"+ssoLoginUrl);
						rsp.sendRedirect(ssoLoginUrl);
						
						System.out.println("aftert response-->ssoLoginUrl-->"+ssoLoginUrl);
						return;
					}

					chain.doFilter(request, response);
				} else if (credential != null) {
					if (!ldapAuth) { // If LDAP Auth set to false in ntlm , then
										// it will check for Jespa.
						SecurityProvider tprovider = newSecurityProvider();
						connectionId = getConnectionId(req);
						try {
							tprovider.authenticate(credential);
							isAllowedAccess(tprovider, req, rsp);

							if (LogStream.level >= 2) {
								log.println(
										"HttpSecurityService: " + tprovider.getIdentity() + " successfully logged in");
							}
							storeProviderState(ssn, tprovider, connectionId);
							if (provider != null)
								provider.dispose();
							provider = tprovider;
							isUnauthorized = false;
							isChallengeRequired = false;
						} catch (SecurityProviderException spe) {
							spe.printStackTrace();
							ssn.setAttribute("loginStatusWithSPE", spe.getMessage());
							if (tprovider != null && tprovider.getAccount(null, null) != null) {
								System.out.println(tprovider.getAccount(null, null).getProperty("sAMAccountName"));
							}
							if (LogStream.level >= 2) {
								log.println(
										"HttpSecurityService: " + connectionId + ": Login failed: " + spe.getMessage());
								if (LogStream.level >= 4) {
									spe.printStackTrace(log);
								}
							}
							if (spe.getCode() == SecurityProviderException.STATUS_INVALID_CREDENTIALS
									&& credential != null) {
								String loginAttempts = (String) ssn.getAttribute("LoginAttempts");
								if (ValidationUtil.isValidId(loginAttempts)) {
									/*
									 * if(Integer.parseInt(loginAttempts) >=3){ ssn.setAttribute("loginStatus",
									 * "User has been locked. More than 3 Invalid attempts" ); }
									 */
									if (Integer.parseInt(loginAttempts) > 2) {
										token = null;
										removeAuthContext(connectionId);
										ssn.removeAttribute("LoginAttempts");
										forwardToJsp(req, (HttpServletResponse) response, USER_LOGIN_PAGE);
										return;
									}
									ssn.setAttribute("LoginAttempts",
											String.valueOf(Integer.parseInt(loginAttempts) + 1));
								} else {
									ssn.setAttribute("LoginAttempts", "1");
								}
								if (((PasswordCredential) credential).getSecurityPrincipal() != null) {
									updateUnsuccessfulLoginAttempts(
											((PasswordCredential) credential).getSecurityPrincipal().getUsername());
								}
							}
							ssn.removeAttribute("jespa.provider.state");
							tprovider.dispose();
							isUnauthorized = true;
							isChallengeRequired = false;
						}
					} else { // If LDAP is true in ntlm then it will work on the
								// ldap authentication by using the domain name
						String decPwd = String.valueOf(((PasswordCredential) credential).getPassword());
						if (ssn.getAttribute("userDetails") != null) {
							SessionContextHolder.addOrUpdate(connectionId, ssn);
							ssn.setAttribute("sessionToken", SessionContextHolder.encodedSessionId(connectionId));
							SessionContextHolder.setContext(SessionContextHolder.getUserDetails(connectionId));
						}
						token = getToken(req);
						String userId = req.getParameter(this.usernameParameter);
						ssn.setAttribute("ntLoginDetails", userId);
						String adServerslst[] = null;
						boolean isAuthDomain = false;
						if (ValidationUtil.isValid(adServers)) {
							adServerslst = adServers.split(",");
							for (String adServerName : adServerslst) {
								if (isAuthDomain)
									continue;
								try {
									getActiveDirectoryAuthentication(adServerName.trim());
									if (ldapServerUrls != null && ldapServerUrls.length > 0) {
										boolean authResult = authenticate(userId, decPwd);
										if (authResult) {
											isAuthDomain = true;
											login(req, rsp, userId);
											isUnauthorized = false;
											isChallengeRequired = false;
										} else {
											if (credential != null) {
												isAuthDomain = true;
												String loginAttempts = (String) ssn.getAttribute("LoginAttempts");
												if (ValidationUtil.isValidId(loginAttempts)) {
													if (Integer.parseInt(loginAttempts) > 2) {
														token = null;
														removeAuthContext(connectionId);
														ssn.removeAttribute("LoginAttempts");
														forwardToJsp(req, (HttpServletResponse) response,
																USER_LOGIN_PAGE);
														return;
													}
													ssn.setAttribute("LoginAttempts",
															String.valueOf(Integer.parseInt(loginAttempts) + 1));
												} else {
													ssn.setAttribute("LoginAttempts", "1");
												}
												if (((PasswordCredential) credential).getSecurityPrincipal() != null) {
													updateUnsuccessfulLoginAttempts(((PasswordCredential) credential)
															.getSecurityPrincipal().getUsername());
												}
											}
											ssn.removeAttribute("jespa.provider.state");
											isUnauthorized = true;
											isChallengeRequired = false;
										}
									} else {
										if (credential != null) {
											String loginAttempts = (String) ssn.getAttribute("LoginAttempts");
											if (ValidationUtil.isValidId(loginAttempts)) {
												if (Integer.parseInt(loginAttempts) > 2) {
													token = null;
													removeAuthContext(connectionId);
													ssn.removeAttribute("LoginAttempts");
													forwardToJsp(req, (HttpServletResponse) response, USER_LOGIN_PAGE);
													return;
												}
												ssn.setAttribute("LoginAttempts",
														String.valueOf(Integer.parseInt(loginAttempts) + 1));
											} else {
												ssn.setAttribute("LoginAttempts", "1");
											}
										}
										ssn.setAttribute("loginStatusWithSPE",
												"Invalid Domain Configuration. Please Contact System Admin");
										ssn.removeAttribute("jespa.provider.state");
										isUnauthorized = true;
										isChallengeRequired = false;
									}

								} catch (AccountException | FailedLoginException | NamingException spe) {
									spe.printStackTrace();
									ssn.setAttribute("loginStatusWithSPE", spe.getMessage());
									if (LogStream.level >= 2) {
										log.println("HttpSecurityService: " + connectionId + ": Login failed: "
												+ spe.getMessage());
										if (LogStream.level >= 4) {
											spe.printStackTrace(log);
										}
									}
									String loginAttempts = (String) ssn.getAttribute("LoginAttempts");
									if (ValidationUtil.isValidId(loginAttempts)) {
										if (Integer.parseInt(loginAttempts) > 2) {
											token = null;
											removeAuthContext(connectionId);
											ssn.removeAttribute("LoginAttempts");
											forwardToJsp(req, (HttpServletResponse) response, USER_LOGIN_PAGE);
											return;
										}
										ssn.setAttribute("LoginAttempts",
												String.valueOf(Integer.parseInt(loginAttempts) + 1));
									} else {
										ssn.setAttribute("LoginAttempts", "1");
									}
									if (((PasswordCredential) credential).getSecurityPrincipal() != null) {
										updateUnsuccessfulLoginAttempts(
												((PasswordCredential) credential).getSecurityPrincipal().getUsername());
									}
									ssn.removeAttribute("jespa.provider.state");
									isUnauthorized = true;
									isChallengeRequired = false;
								} catch (@SuppressWarnings("hiding") LoginException e) {
									e.printStackTrace();
									if (!isAuthDomain) {
										ssn.setAttribute("loginStatusWithSPE",
												"Invalid Domain Configuration. Please Contact System Admin");
									} else {
										ssn.setAttribute("loginStatusWithSPE", e.getMessage());
									}
									if (LogStream.level >= 2) {
										log.println("HttpSecurityService: " + connectionId + ": Login failed: "
												+ e.getMessage());
										if (LogStream.level >= 4) {
											e.printStackTrace(log);
										}
									}
									String loginAttempts = (String) ssn.getAttribute("LoginAttempts");
									if (ValidationUtil.isValidId(loginAttempts)) {
										if (Integer.parseInt(loginAttempts) > 2) {
											token = null;
											removeAuthContext(connectionId);
											ssn.removeAttribute("LoginAttempts");
											forwardToJsp(req, (HttpServletResponse) response, USER_LOGIN_PAGE);
											return;
										}
										ssn.setAttribute("LoginAttempts",
												String.valueOf(Integer.parseInt(loginAttempts) + 1));
									} else {
										ssn.setAttribute("LoginAttempts", "1");
									}
									if (((PasswordCredential) credential).getSecurityPrincipal() != null) {
										updateUnsuccessfulLoginAttempts(
												((PasswordCredential) credential).getSecurityPrincipal().getUsername());
									}
									ssn.removeAttribute("jespa.provider.state");
									isUnauthorized = true;
									isChallengeRequired = false;
								}
							}
						}
						log.println("Completiomnn!!!");
					}
				}
				log.println("credential is null");
			}
		} catch (SecurityProviderException spe1) {
			spe1.printStackTrace();
			if (ctx != null && ctx.provider != null) {
				System.out.println((String) ctx.provider.get("ntlmssp.account.name"));
			}
			if (LogStream.level >= 4)
				spe1.printStackTrace(log);

			isUnauthorized = true;
			isChallengeRequired = false;
			if (provider != null) {
				try {
					provider.dispose();
				} catch (SecurityProviderException spe2) {
				}
			}
		}
		if ((token == null) && (!isForbidden)) {
			isForbidden = rsp.getStatus() == 403;
		}
		if (isForbidden) {
			isChallengeRequired = false;
		}
		try {
			connectionId = getConnectionId(req);
		} catch (SecurityProviderException spe) {
		}
		if (LogStream.level >= 4) {
			int size = 0;
			synchronized (this.authContexts) {
				size = this.authContexts.size();
			}
			connectionId = null;
			log.println("HttpSecurityService: isProtected=" + isProtected + ", token=" + (token != null)
					+ ", credential=" + credential + ", provider=" + provider + ", isLogout=" + isLogout
					+ ", isAnonymous=" + isAnonymous + ", isChallengeRequired=" + isChallengeRequired
					+ ", isUnauthorized=" + isUnauthorized + ", isForbidden=" + isForbidden + ", connectionId="
					+ connectionId + ", authContexts.size=" + size);
		}
		String rhdr = null;

		if (isChallengeRequired) {
			if (this.capabilitiesAcceptNtlmssp)
				rhdr = "NTLM";
			else if (this.capabilitiesAcceptSpnego)
				rhdr = "Negotiate";
			else {
				throw new ServletException(
						"Invalid state: isChallengeRequired = true but capabilitiesAcceptXxx = false");
			}
			if (token != null)
				rhdr = rhdr + " " + Base64.encode(token);
			rsp.setHeader("WWW-Authenticate", rhdr);
		}
		log.println("isUnauthorized!!!" + isUnauthorized);
		if (isUnauthorized) {
			String sm = isForbidden ? "403 Forbidden" : "401 Unauthorized";
			if (this.fallbackLocation != null && !"UserLogin.jsp".equalsIgnoreCase(fallbackLocation)) {
				rsp.setStatus(isForbidden ? 403 : 401);
			}
			if (this.fallbackLocation != null) {
				/* Prompt error message - 12-24-2015 */
				AuthenticationBean authenticationBean = (AuthenticationBean) SpringBeanFinder
						.lookUp("authenticationBean");
				String requestUserId = request.getParameter("username");
				String userloginAttempts = authenticationBean.getUnsuccessfulLoginAttempts(requestUserId);
				String MaxLoginAttempts = authenticationBean.getMaxLoginAttempts();
				String userStatus = authenticationBean.getUserStatus(requestUserId);
				System.out.println("User ID:" + requestUserId + "-----" + "User Status:" + userStatus + "-----"
						+ "MaxLoginAttempts:" + MaxLoginAttempts + "----" + "UserloginAttempts:" + userloginAttempts);
				if (!ValidationUtil.isValid(userloginAttempts)) {
					userloginAttempts = "0";
				}
				if (!ValidationUtil.isValid(MaxLoginAttempts)) {
					MaxLoginAttempts = "3";
				}
				String loginComment;
				if (ValidationUtil.isValid(ssn.getAttribute("loginStatusWithSPE")) && !ldapAuth) {
					if (String.valueOf(ssn.getAttribute("loginStatusWithSPE"))
							.contains("The supplied credentials are invalid")) {
						if (userStatus == null)
							ssn.setAttribute("loginStatus", "Invalid User Login ID. Contact System Admin");
						else if (ValidationUtil.isValid(userStatus) && !"0".equalsIgnoreCase(userStatus))
							ssn.setAttribute("loginStatus",
									"The User is InActive/Deleted. Please Contact system Admin");
						else if ("0".equalsIgnoreCase(userStatus))
							ssn.setAttribute("loginStatus",
									"Invalid password with same User Login ID [" + requestUserId + "]");
					} else {
						ssn.setAttribute("loginStatus", ssn.getAttribute("loginStatusWithSPE"));
					}
				} else if (ValidationUtil.isValid(ssn.getAttribute("loginStatusWithSPE")) && ldapAuth) {
					if (String.valueOf(ssn.getAttribute("loginStatusWithSPE")).contains("error code 49")) {
						if (userStatus == null) {
							loginComment = "Invalid User Login ID. Contact System Admin";
							ssn.setAttribute("loginStatus", "" + loginComment);
							authenticationBean.writeUserLoginAudit(req, requestUserId, "FUSER", loginComment, 0);
						} else if (ValidationUtil.isValid(userStatus) && !"0".equalsIgnoreCase(userStatus)) {
							loginComment = "The User is InActive/Deleted. Please Contact system Admin";
							ssn.setAttribute("loginStatus", "" + loginComment);
							authenticationBean.writeUserLoginAudit(req, requestUserId, "FADIN", loginComment, 0);
						} else if ("0".equalsIgnoreCase(userStatus)) {
							loginComment = "Invalid password";
							ssn.setAttribute("loginStatus",
									"Invalid password with same User Login ID [" + requestUserId + "]");
							authenticationBean.writeUserLoginAudit(req, requestUserId, "FPASS", loginComment, 0);
						}
					} else {
						ssn.setAttribute("loginStatus", ssn.getAttribute("loginStatusWithSPE"));
						authenticationBean.writeUserLoginAudit(req, requestUserId, "FOTHR", "Others", 0);
					}
				} else if (Integer.parseInt(userloginAttempts) >= Integer.parseInt(MaxLoginAttempts)) {
					ssn.setAttribute("loginStatus", "User account has been locked. Please contact system admin");
				} else if (ValidationUtil.isValid(userStatus) && !"0".equalsIgnoreCase(userStatus)) {
					ssn.setAttribute("loginStatus", "The User is InActive/Deleted. Please Contact system Admin");
				} else if (ValidationUtil.isValid(requestUserId)) {
					ssn.setAttribute("loginStatus", "Invalid User Name or Password");
				} else if (!ValidationUtil.isValid(requestUserId)) {
					ssn.setAttribute("loginStatus", "");
				}
				rsp.setContentType("text/html");
				ServletOutputStream os = rsp.getOutputStream();
				os.println("<!DOCTYPE html PUBLIC \"-//W3C//DTD HTML 4.01 Transitional//EN\">");
				os.println("<html><head>");
				os.println("<script type='text/javascript'>");
				os.println("<!--");
				if (ssoFlag == true) {
					os.println("window.location='" + ssoFallBackUrl + "?url=" + ssoBiAppUrl + "';");
				} else {
					os.println("window.location='" + this.fallbackLocation + "';");
				}
				os.println("//-->");
				os.println("</script>");
				os.println("</head><h3>" + sm + "</h3>");
				os.println("<p/>Please visit this link: <a href='" + this.fallbackLocation + "'>"
						+ this.fallbackLocation + "</a>");
				os.println("</html>");
				os.close();
				rsp.flushBuffer();
			}

			if (LogStream.level >= 4) {
				log.println("HttpSecurityService: S: " + sm);
				if (rhdr != null)
					log.println("HttpSecurityService:   WWW-Authenticate: " + rhdr);
			}
		} else {
			log.println("Authorized");
			if (isChallengeRequired) {
				throw new ServletException("Invalid state: isUnauthorized = false but isChallengeRequired = true");
			}
			if (provider != null) {
				req = new HttpSecurityServletRequest(req, this, provider);
			}
			if (LogStream.level >= 4) {
				log.println("HttpSecurityService: calling chain.doFilter");
			}
			if (isProtected) {
				SessionContextHolder.addOrUpdate(connectionId, ssn);
				ssn.setAttribute("sessionToken", SessionContextHolder.encodedSessionId(connectionId));
				SessionContextHolder.setContext(SessionContextHolder.getUserDetails(connectionId));
				if (rpath != null && rpath.contains("Login.do")) {
					forwardToJsp(req, rsp, INDEX_REDIRECT_PAGE);
					return;
				}
			}
			
			System.out.println("chain.doFilter(req, rsp)");
			
			try {
				chain.doFilter(req, rsp);
			} catch (Exception e) {
				System.out.println("error chain.doFilter(req, rsp);");
				e.printStackTrace();
				// TODO: handle exception
			}
			
		}
	}

	class HttpStatusServletResponse extends HttpServletResponseWrapper {
		int sc = 200;

		HttpStatusServletResponse(HttpServletResponse rsp) {
			super(rsp);
		}

		public void setStatus(int sc) {
			super.setStatus(sc);
			this.sc = sc;
		}

		public void setStatus(int sc, String sm) {
			super.setStatus(sc, sm);
			this.sc = sc;
		}

		public int getStatus() {
			return this.sc;
		}
	}

	class AuthContextPool<K, V> extends CacheMap<K, V> {
		public AuthContextPool(long expiration, long period) {
			super("", expiration, period);
		}

		protected void dispose(V val) {
			if ((val instanceof HttpSecurityFilter.AuthContext)) {
				HttpSecurityFilter.AuthContext ctx = (HttpSecurityFilter.AuthContext) val;
				if (ctx.provider != null)
					try {
						ctx.provider.dispose();
					} catch (SecurityProviderException spe) {
						System.err.print(spe.getMessage());
					}
			}
		}
	}

	class AuthContext {
		SecurityProvider provider;
		byte[] token;

		AuthContext(String name) throws SecurityProviderException {
			this.provider = HttpSecurityFilter.this.newSecurityProvider();
			if (LogStream.level >= 4)
				HttpSecurityFilter.log.println("HttpSecurityService: AuthContext: " + name);
		}
	}

	public void destroy() {
		SessionContextHolder.expireAllSessions();
		java.util.Enumeration<Driver> drivers = DriverManager.getDrivers();
		while (drivers.hasMoreElements()) {
			try {
				DriverManager.deregisterDriver(drivers.nextElement());
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}

	public void init(FilterConfig config) throws ServletException {
		this.serviceProperties = new HashMap();
		log = jespa.util.LogStream.getInstance();

		Map properties = this.serviceProperties;
		String ciphertext = null;
		/*
		 * Just copy the Filter init-params and copy them into a properties Map for
		 * HttpSecurityService.init.
		 */
		Enumeration e = config.getInitParameterNames();
		while (e.hasMoreElements()) {
			String name = (String) e.nextElement();
			this.serviceProperties.put(name, config.getInitParameter(name));
		}

		/*
		 * This illustrates how to read properties from another source. In this
		 * particular example we just read properties from a standard
		 * java.util.Properties file. Of course the web.xml needs a my.properties.path
		 * init-param like /WEB-XML/MyHttpSecurityFilter.prp.
		 */
		propertiesPath = (String) this.serviceProperties.remove("properties.path");
		if (propertiesPath != null) {
			propertiesPath = config.getServletContext().getRealPath("/") + propertiesPath;
			File stat = new File(propertiesPath);
			// Update propertiesLastModified so that we do not init twice
			propertiesLastModified = stat.lastModified();
		}
		if (propertiesPath != null) {
			try {
				Properties tmp = new Properties();
				FileInputStream in = new FileInputStream(propertiesPath);
				try {
					tmp.load(in);
				} finally {
					in.close();
				}
				properties.putAll(tmp);
			} catch (IOException ioe) {
				throw new ServletException(ioe);
			}
		}

		String encpass = (String) properties.remove("my.service.password.encrypted");
		if (encpass != null) {

			String plaintext = (String) properties.get("jespa.service.password");
			if (plaintext != null) {
				ciphertext = ValidationUtil.passwordEncrypt(plaintext);
			} else {
				properties.put("jespa.service.password", ValidationUtil.passwordDecrypt(encpass));
			}
		}

		try {
			this.name = config.getFilterName();
			this.servletContext = config.getServletContext();
			this.serviceProperties.putAll(properties);
			init(true);
			this.authContexts = new AuthContextPool(60L, 30L);
		} catch (SecurityProviderException spe) {
			throw new ServletException(spe);
		}

		if (ciphertext != null) {
			if (LogStream.level >= 3)
				log.println("MyHttpSecurityFilter: my.service.password.encrypted = " + ciphertext);
		}
	}

	protected void forwardToJsp(HttpServletRequest httpservletrequest, HttpServletResponse httpservletresponse,
			String s) {
		try {
			System.out.println("forwardToJsp--->");
			
			ServletContext sc = servletContext.getContext(appName);
			RequestDispatcher rqd = sc.getRequestDispatcher("/" + s);
			System.out.println("Forward to JSP"+s);
			
			log.println("Forward to JSP" + s);
			rqd.forward(httpservletrequest, httpservletresponse);
		} catch (Exception e) {
			System.out.println("Forward to JSP" +s);
			log.println("Exception in forwardToJsp. Jsp Name: " + s);
			e.printStackTrace(log);
		}
	}

	protected boolean isSaltProtected(HttpServletRequest request) throws ServletException {
		
		
		String rpath = null;
		boolean result = false;
		
		
		
		if (this.includesSaltProtect != null) {
			
			
			if (request.getRequestURI() != null
					&& request.getRequestURI().contains(request.getContextPath() + "/files")) {
				result = false;
				
				
			} else {
				
				
				rpath = getRequestPath(request);
				
				
				
				/*
				 * if(rpath.contains("welcome.htm")){ try{ String salt = (String)
				 * request.getParameter("csrfPreventionSalt"); if(ValidationUtil.isValid(salt))
				 * return true; else return false; }catch(Exception e){ e.printStackTrace();
				 * return false; } }
				 */
				String cpath = request.getContextPath();
				if (!rpath.startsWith(cpath)) {
					if (LogStream.level >= 3)
						log.println("HttpSecurityService: Request path does not start with context path: " + cpath);
				} else {
					rpath = rpath.substring(cpath.length());
					if ("/".equalsIgnoreCase(rpath) || "/EncryptionServlet".equalsIgnoreCase(rpath)) {
						result = false;
					}
					if (rpath.startsWith("/")) {
						rpath = rpath.substring(1, rpath.length());
					}
					if (LogStream.level >= 5)
						log.println("HttpSecurityService: IncludesSaltProtect request path [" + rpath + "]");

					for (int ei = 0; ei < this.includesSaltProtect.length; ei++) {
						if (LogStream.level >= 6)
							log.println("HttpSecurityService: Checking includesSaltProtect expression ["
									+ this.includesSaltProtect[ei] + "]");

						if (wildcmp(this.includesSaltProtect[ei], rpath)) {
							if (LogStream.level >= 4)
								log.println("HttpSecurityService: Protection bypassed by includesSaltProtect: "
										+ this.includesSaltProtect[ei]);
							result = true;
						}
						if (LogStream.level >= 6)
							log.println("HttpSecurityService: IncludesSaltProtect expression did not match");
					}
				}
			}
		} else {
			
			
			return false;
		}
		log.println("rpath: " + rpath + " isSaltProtected: " + result);
		
		
		return result;
	}

	private static final String CONTEXT_FACTORY_CLASS = "com.sun.jndi.ldap.LdapCtxFactory";
	private String ldapServerUrls[];
	private int lastLdapUrlIndex;
	private String domainName;

	public void getActiveDirectoryAuthentication(String domainName) {
		this.domainName = domainName.toUpperCase();
		try {
			ldapServerUrls = nsLookup(domainName);
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Domain not Avaible.Trying to Connect to another domains..." + domainName);
		}
		lastLdapUrlIndex = 0;
	}

	public boolean authenticate(String username, String password)
			throws AccountException, FailedLoginException, NamingException {
		if (ldapServerUrls == null || ldapServerUrls.length == 0) {
			throw new AccountException("Unable to find ldap servers");
		}
		if (username == null || password == null || username.trim().length() == 0 || password.trim().length() == 0) {
			throw new FailedLoginException("Username or password is empty");
		}
		int retryCount = 0;
		int currentLdapUrlIndex = lastLdapUrlIndex;
		do {
			retryCount++;
			try {
				String domainArr[] = new String[2];
				Hashtable<Object, Object> env = new Hashtable<Object, Object>();
				env.put(Context.INITIAL_CONTEXT_FACTORY, CONTEXT_FACTORY_CLASS);
				env.put(Context.PROVIDER_URL, ldapServerUrls[currentLdapUrlIndex]);
				if (domainName.contains("!@#")) {
					domainArr = domainName.split("!@#");
					env.put(Context.SECURITY_PRINCIPAL, username + "@" + domainArr[1]);
				} else {
					env.put(Context.SECURITY_PRINCIPAL, username + "@" + domainName);
				}
				env.put(Context.SECURITY_CREDENTIALS, password);
				DirContext ctx = new InitialDirContext(env);
				ctx.close();
				lastLdapUrlIndex = currentLdapUrlIndex;
				return true;
			} catch (CommunicationException exp) {
				exp.printStackTrace();
				// if the exception of type communication we can assume the AD
				// is not reachable hence retry can be attempted with next
				// available AD
				if (retryCount < ldapServerUrls.length) {
					currentLdapUrlIndex++;
					if (currentLdapUrlIndex == ldapServerUrls.length) {
						currentLdapUrlIndex = 0;
					}
					continue;
				}
				return false;
			}
		} while (true);
	}

	private static String[] nsLookup(String argDomain) throws Exception {
		try {
			Hashtable<Object, Object> env = new Hashtable<Object, Object>();
			env.put(Context.INITIAL_CONTEXT_FACTORY, "com.sun.jndi.dns.DnsContextFactory");
			env.put("java.naming.provider.url", "dns:");
			DirContext ctx = new InitialDirContext(env);
			String domainArr[] = new String[2];
			if (argDomain.contains("!@#")) {
				domainArr = argDomain.split("!@#");
				List<String> domainServers = new ArrayList<String>();
				domainServers.add(String.format("ldap://" + domainArr[0] + "." + domainArr[1] + ":389"));
				String domainServersArray[] = new String[domainServers.size()];
				domainServers.toArray(domainServersArray);
				return domainServersArray;
			} else {
				domainArr[0] = argDomain;
			}
			Attributes attributes = ctx.getAttributes(String.format("_ldap._tcp.%s", argDomain),
					new String[] { "srv" });
			// try thrice to get the KDC servers before throwing error
			for (int i = 0; i < 3; i++) {
				Attribute a = attributes.get("srv");
				if (a != null) {
					List<String> domainServers = new ArrayList<String>();
					NamingEnumeration<?> enumeration = a.getAll();
					while (enumeration.hasMoreElements()) {
						String srvAttr = (String) enumeration.next();
						// the value are in space separated 0) priority 1)
						// weight 2) port 3) server
						String values[] = srvAttr.toString().split(" ");
						domainServers.add(String.format("ldap://%s:%s", values[3], values[2]));
					}
					String domainServersArray[] = new String[domainServers.size()];
					domainServers.toArray(domainServersArray);
					return domainServersArray;
				}
			}
			throw new Exception("Unable to find srv attribute for the domain " + argDomain);
		} catch (NamingException exp) {
			throw new Exception("Error while performing nslookup. Root Cause: " + exp.getMessage(), exp);
		}
	}

	private boolean isJwtTokenExpired(String exp) {
		long expLong = Long.parseLong(exp) * 1000;
		return expLong <= System.currentTimeMillis();
	}

	public UserModel parseJwtTokenForSSO(final String token) throws ParseException {
		UserModel jwtModel = null;
		try {
			JWSObject jwt = JWSObject.parse(token);
			String parsedString = jwt.getPayload().toString();
			gson = new Gson();
			jwtModel = gson.fromJson(parsedString, UserModel.class);
		} catch (ParseException e) {
			e.printStackTrace();
			throw e;
		}
		return jwtModel;
	}

	private Boolean checkAccessProductAvail(UserModel vObject) {
		String[] prodlst = vObject.getProductList();
		Boolean appAvail = false;
		if (prodlst != null && prodlst.length > 0) {
			for (int ctr = 0; ctr < prodlst.length; ctr++) {
				if ("BI".equalsIgnoreCase(prodlst[ctr])) {
					appAvail = true;
				}
			}
		}
		return appAvail;
	}

	private Boolean checkAccessGlobalProductAvail(UserModel vObject) {
		String[] prodlst = vObject.getGlobalProductList();
		Boolean appAvail = false;
		if (prodlst != null && prodlst.length > 0) {
			for (int ctr = 0; ctr < prodlst.length; ctr++) {
				if ("BI".equalsIgnoreCase(prodlst[ctr])) {
					appAvail = true;
				}
			}
		}
		return appAvail;
	}

	private void redirectSsoProductPage(HttpStatusServletResponse rsp) {
		try {
			ServletOutputStream os = rsp.getOutputStream();
			String sm = "";
			os.println("<!DOCTYPE html PUBLIC \"-//W3C//DTD HTML 4.01 Transitional//EN\">");
			os.println("<html><head>");
			os.println("<script type='text/javascript'>");
			os.println("<!--");
			os.println("window.location='" + ssoProductUrl + "';");
			os.println("//-->");
			os.println("</script>");
			os.println("</head><h3>" + sm + "</h3>");
			os.println("<p/>Please visit this link: <a href='" + this.fallbackLocation + "'>" + this.fallbackLocation
					+ "</a>");
			os.println("</html>");
			os.close();
			rsp.flushBuffer();
		} catch (Exception e) {

		}
	}
}