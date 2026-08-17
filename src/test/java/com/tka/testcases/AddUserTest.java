package com.tka.testcases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.tka.pages.AddUserPage;

public class AddUserTest {
	
	WebDriver driver;
	AddUserPage addUserPage;
	
	@BeforeMethod
	public void setup() {
		System.setProperty("webdriver.chrome.driver", "chromedriver.exe");
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://javabykiran.com/liveproject/pages/examples/add_user.html");
		addUserPage = new AddUserPage(driver);
	}
	
	@Test
	public void varifyAddUser() {
		addUserPage.enterText(addUserPage.getTxtUsername(), "Sachin");
		addUserPage.enterText(addUserPage.getTxtMobile(), "8547568485");
		addUserPage.enterText(addUserPage.getTxtEmail(), "Sachin@gmail.com");
		addUserPage.enterText(addUserPage.getTxtCourse(), "Java");
		addUserPage.enterText(addUserPage.getTxtPassword(), "Sachin123");
	
		addUserPage.selectGender("Male");
		addUserPage.selectState("Delhi");
		
		addUserPage.selectSubmit();
		
		driver.switchTo().alert().accept();
			
	}

}
