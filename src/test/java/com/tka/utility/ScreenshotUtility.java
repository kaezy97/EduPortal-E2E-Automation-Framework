package com.tka.utility;

import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtility {

	private static final Logger log = LogManager.getLogger(ScreenshotUtility.class);

	public static String captureScreenshot(WebDriver driver, String testName) {
		try {
			String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
			String destination = "screenshots/failures/" + testName + "_" + timestamp + ".png";
			File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(source, new File(destination));
			log.info("Screenshot captured : {}", destination);
			return destination;
		} catch (Exception e) {
			log.error("Screenshot capture failed", e);
			throw new RuntimeException("Unable to capture screenshot", e);
		}
	}
}