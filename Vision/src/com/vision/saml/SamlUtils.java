package com.vision.saml;

import java.util.Base64;
import java.util.List;
import java.util.Map;

import org.opensaml.core.xml.XMLObject;
import org.opensaml.core.xml.config.XMLObjectProviderRegistrySupport;
import org.opensaml.core.xml.io.Unmarshaller;
import org.opensaml.core.xml.io.UnmarshallerFactory;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import net.shibboleth.utilities.java.support.xml.BasicParserPool;

import org.opensaml.saml.common.SAMLVersion;
import org.opensaml.saml.saml2.core.Assertion;
import org.opensaml.saml.saml2.core.Attribute;
import org.opensaml.saml.saml2.core.AttributeStatement;
import org.opensaml.saml.saml2.core.AuthnRequest;
import org.opensaml.saml.saml2.core.Issuer;
import org.opensaml.saml.saml2.core.Response;
import org.opensaml.saml.saml2.core.Subject;
import org.opensaml.saml.saml2.core.impl.AuthnRequestBuilder;
import org.opensaml.saml.saml2.core.impl.IssuerBuilder;
import org.opensaml.security.x509.BasicX509Credential;
import org.opensaml.xmlsec.signature.Signature;
import org.opensaml.xmlsec.signature.support.SignatureValidator;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import org.joda.time.DateTime;

public class SamlUtils {
	private String getProperty(Map props, String name, String def) {
		if (props.containsKey(name)) {
			String ret = ((String) props.get(name)).trim();
			if (ret.length() > 0)
				return ret;
		}
		return def;
	}

	public static XMLObject parseSAMLResponse(String samlResponse) throws Exception {
		
		System.out.println("1.parseSAMLResponse-->"+samlResponse);
		byte[] decodedBytes = Base64.getDecoder().decode(samlResponse);
		String xmlResponse = new String(decodedBytes, StandardCharsets.UTF_8);
		BasicParserPool parserPool = new BasicParserPool();
		parserPool.initialize();
		InputStream inputStream = new ByteArrayInputStream(xmlResponse.getBytes(StandardCharsets.UTF_8));

		Document document = parserPool.parse(inputStream);
		Element rootElement = document.getDocumentElement();

		UnmarshallerFactory unmarshallerFactory = XMLObjectProviderRegistrySupport.getUnmarshallerFactory();
		Unmarshaller unmarshaller = unmarshallerFactory.getUnmarshaller(rootElement);

		return unmarshaller.unmarshall(rootElement);
	}

	public static boolean validateSignature(Response response, String publicKey) throws Exception {
		Signature signature = response.getSignature();
		if (signature == null) {
			if (response.getAssertions() == null || response.getAssertions().isEmpty()) {
				throw new SecurityException("No assertions found in the SAML Response");
			}
			// Check for signature in the first assertion
			signature = response.getAssertions().get(0).getSignature();
			if (signature == null) {
				throw new SecurityException("SAML Assertion Signature is missing");
			}
		}
		String issuer = response.getIssuer().getValue();
		String pem = publicKey.replace("-----BEGIN CERTIFICATE-----", "").replace("-----END CERTIFICATE-----", "")
				.replaceAll("\\s", "");
		byte[] decoded = Base64.getDecoder().decode(pem);

		CertificateFactory factory = CertificateFactory.getInstance("X.509");
		X509Certificate cert = (X509Certificate) factory.generateCertificate(new ByteArrayInputStream(decoded));
		BasicX509Credential credential = new BasicX509Credential(cert);

		SignatureValidator.validate(signature, credential);
		return true;
	}

	public static String extractUsername(Response response) {
		
		System.out.println(" -->extract username ");
		
		System.out.println("response--->"+response);
		Assertion assertion = response.getAssertions().get(0);
		List<AttributeStatement> attributeStatements = assertion.getAttributeStatements();
		if (attributeStatements != null && !attributeStatements.isEmpty()) {
			for (AttributeStatement attributeStatement : attributeStatements) {
				List<Attribute> attributes = attributeStatement.getAttributes();
				for (Attribute attribute : attributes) {
					
					System.out.println("**********************");
					System.out.println("saml response attribute----->"+attribute);
					System.out.println("attribute.getName()------>"+attribute.getUnknownAttributes());
					
				if ("emailaddress".equals(attribute.getName())) {
					// for STANBIC UG if ("http://schemas.xmlsoap.org/ws/2005/05/identity/claims/emailaddress".equals(attribute.getName())) {
						System.out.println("***********************");
						System.out.println("emailladdress match");
						List<XMLObject> attributeValues = attribute.getAttributeValues();
						if (attributeValues !=null && !attributeValues.isEmpty()) {
							XMLObject attributeValue = attributeValues.get(0);
							if (attributeValue instanceof org.opensaml.core.xml.schema.XSString) {
								return ((org.opensaml.core.xml.schema.XSString) attributeValue).getValue();
							} else if (attributeValue.getDOM() != null) {
								return attributeValue.getDOM().getTextContent();
							}
						}
					}
				}
			}
		}
		//return null; // or throw an exception if appropriate
		System.out.println("Email address attribute not found in SAML response.");
		throw new RuntimeException("Email address attribute not found in SAML response.");
	}



}
