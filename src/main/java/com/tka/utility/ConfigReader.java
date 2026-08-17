package com.tka.utility;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {

	private static Properties properties;

	static {
		try (FileInputStream fis = new FileInputStream(
			System.getProperty("user.dir") + "/src/test/resources/Config.properties")) {
			properties = new Properties();
			properties.load(fis);
		} catch (Exception e) {
			throw new RuntimeException("Failed to load Config.properties file: " + e.getMessage());
		}
	}

	public static String getProperty(String key) {
		String value = properties.getProperty(key);
		if (value == null) {
			throw new RuntimeException("Key '" + key + "' not found in Config.properties");
		}
		return value;
	}
}
