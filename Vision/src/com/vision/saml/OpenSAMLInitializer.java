package com.vision.saml;

import org.opensaml.core.config.InitializationService;

public class OpenSAMLInitializer {
	static {
		try {
			InitializationService.initialize();
			//System.out.println("OpenSAML initialized successfully");
		} catch (Exception e) {
			//System.out.println("Failed - OpenSAML initialization");
			throw new RuntimeException("Failed to initialize OpenSAML", e);
		}
	}
}
