package com.vision.authentication;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.io.StringWriter;
import java.net.URL;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Base64;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

public class SsoTokenGenerator{

	private static final Pattern patAccess = Pattern.compile(".*\"access_token\"\\s*:\\s*\"([^\"]+)\".*");
	private static final Pattern patRefresh = Pattern.compile(".*\"refresh_token\"\\s*:\\s*\"([^\"]+)\".*");
	private static String accessToken ="";

    public ArrayList getSsoToken(String refreshToken, String clientIdSecret, String tokenUrl){
		// TODO Auto-generated method stub
    	ArrayList tokenlst = new ArrayList();
		BufferedReader reader = null;
	    try {
	    	/* Start of Fix */
	        TrustManager[] trustAllCerts = new TrustManager[] { new X509TrustManager() {
	            public java.security.cert.X509Certificate[] getAcceptedIssuers() { return null; }
	            public void checkClientTrusted(X509Certificate[] certs, String authType) { }
	            public void checkServerTrusted(X509Certificate[] certs, String authType) { }

	        } };

	        SSLContext sc = SSLContext.getInstance("SSL");
	        sc.init(null, trustAllCerts, new java.security.SecureRandom());
	        HttpsURLConnection.setDefaultSSLSocketFactory(sc.getSocketFactory());

	        // Create all-trusting host name verifier
	        HostnameVerifier allHostsValid = new HostnameVerifier() {
	            public boolean verify(String hostname, SSLSession session) { return true; }
	        };
	        // Install the all-trusting host verifier
	        HttpsURLConnection.setDefaultHostnameVerifier(allHostsValid);
	        /* End of the fix*/

	        

	    	String[] cred = clientIdSecret.split("@-@");
	    	String Username =cred[0];
	    	String Password =cred[1];
	    	Password ="password";
	    	final String auth = Username + ":" + Password;
	    	final String authentication = Base64.getEncoder().encodeToString(auth.getBytes());
	        String content = "grant_type=refresh_token&refresh_token=" + refreshToken;
	        URL url = new URL(tokenUrl);
	        javax.net.ssl.HttpsURLConnection   connection = (javax.net.ssl.HttpsURLConnection) url.openConnection();
	        connection.setRequestMethod("POST");
	        connection.setDoOutput(true);
	        connection.setRequestProperty("Authorization", "Basic " + authentication);
	        connection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
	        connection.setRequestProperty("Accept", "application/json");
	        PrintStream os = new PrintStream(connection.getOutputStream());
	        os.print(content);
	        os.close();
	        reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
	        String line = null;
	        StringWriter out = new StringWriter(connection.getContentLength() > 0 ? connection.getContentLength() : 2048);
	        while ((line = reader.readLine()) != null) {
	            out.append(line);
	        }
	        String response = out.toString();
	        Matcher matcher = patAccess.matcher(response);
	        if (matcher.matches() && matcher.groupCount() > 0) {
	        	accessToken = matcher.group(1);
	        }
	        matcher = patRefresh.matcher(response);
	        if (matcher.matches() && matcher.groupCount() > 0) {
	        	refreshToken = matcher.group(1);
	        }
	        tokenlst.add(accessToken);
	        tokenlst.add(refreshToken);
	    }catch(Exception e){
	        System.out.println("Exception - SSO - Start");
	        System.out.println(e.getMessage());
	        tokenlst.add(e.getMessage());
	        e.printStackTrace();
	        System.out.println("Exception - SSO - End");
	    }
	    return tokenlst;
	}
}