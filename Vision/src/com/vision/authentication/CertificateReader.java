package com.vision.authentication;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;

public class CertificateReader {

	public static String readPublicKeyFromClasspath(String fileName) {
		StringBuilder keyContents = new StringBuilder();
		System.out.println("entering inside CertificateReader class");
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
}
