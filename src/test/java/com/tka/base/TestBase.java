package com.tka.base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.tka.utility.ConfigReader;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TestBase {

//	public static WebDriver driver;
	private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
	
	/*
	 * public static void initialization() { String browser =
	 * ConfigReader.getProperty("browser"); String url =
	 * ConfigReader.getProperty("url");
	 * 
	 * if (browser.equalsIgnoreCase("chrome")) { driver = new ChromeDriver(); } else
	 * { throw new RuntimeException("Only Chrome browser is supported."); }
	 * 
	 * driver.manage().window().maximize();
	 * driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	 * 
	 * driver.get(url); }
	 */
	
	public static void initialization() {

		String browser = ConfigReader.getProperty("browser");
		String url = ConfigReader.getProperty("url");

		switch (browser.toLowerCase()) {

		case "chrome":
//			driver = new ChromeDriver();
			WebDriverManager.chromedriver().setup();
			driver.set(new ChromeDriver());

		case "chrome-headless":
			ChromeOptions options = new ChromeOptions();
		    options.addArguments("--headless=new");
		    WebDriverManager.chromedriver().setup();
		    driver.set(new ChromeDriver(options));
//			driver = new ChromeDriver(options);
			
			break;

		case "firefox":
//			driver = new FirefoxDriver();
			WebDriverManager.firefoxdriver().setup();
			driver.set(new FirefoxDriver());
			break;

		case "edge":
//			driver = new EdgeDriver();
			WebDriverManager.edgedriver().setup();
			driver.set(new EdgeDriver());
			break;

		default:
			throw new RuntimeException("Unsupported browser: " + browser);
		}

//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//		driver.get(url);
		getDriver().manage().window().maximize();
		getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		getDriver().get(url);
	}
	
	public static WebDriver getDriver() {
//		return driver;
		return driver.get();
	}
	
	public static void tearDown() {
//		if (driver!= null) {
//			driver.quit();
//		}
		if (getDriver() != null) {
		    getDriver().quit();
		    driver.remove();
		}
	}
	
}
