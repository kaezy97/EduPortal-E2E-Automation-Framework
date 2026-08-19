package com.tka.testcases;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import com.tka.base.TestBase;
import com.tka.constants.LoginConstants;
import com.tka.pages.DashboardPage;
import com.tka.pages.LoginPage;
import com.tka.utility.ConfigReader;
import com.tka.utility.ScreenshotUtility;

public class LoginTest extends TestBase {

	private LoginPage loginPage;

	@BeforeClass
	public void setUp() {
		initialization();
		getDriver().get(ConfigReader.getProperty("url"));
		loginPage = new LoginPage(getDriver());
	}

	@Test
	public void verifyCompanyName() {
		Assert.assertEquals(loginPage.getCompanyName(), LoginConstants.COMPANY_NAME);
	}

	@Test
	public void verifyCourseTitles() {
		Assert.assertEquals(loginPage.getCourseTitles(), LoginConstants.COURSE_TITLE);
	}

	@Test
	public void verifyLogin() {
		DashboardPage dashboard = loginPage.login(ConfigReader.getProperty("email"),
				ConfigReader.getProperty("password"));
		Assert.assertEquals(dashboard.getCurrentUrl(), LoginConstants.DASHBOARD_URL);
	}

	@Test
	public void verifyErrorMessagesForWrongEmail() {
		loginPage.login(LoginConstants.INVALID_EMAIL_INPUT, LoginConstants.INVALID_PASSWORD_INPUT);

		Assert.assertEquals(loginPage.getEmailErrorMessage(), LoginConstants.INVALID_EMAIL);
	}

	@Test
	public void verifyErrorMessagesForWrongPassword() {
		loginPage.login(LoginConstants.INVALID_EMAIL_INPUT, LoginConstants.INVALID_PASSWORD_INPUT);

		Assert.assertEquals(loginPage.getPasswordErrorMessage(), LoginConstants.INVALID_PASSWORD);
	}

	@Test
	public void verifyErrorMessagesForEmptyEmail() {
		loginPage.login("", "");

		Assert.assertEquals(loginPage.getEmailErrorMessage(), LoginConstants.EMPTY_EMAIL);
	}

	@Test
	public void verifyErrorMessagesForEmptyPassword() {
		loginPage.login("", "");

		Assert.assertEquals(loginPage.getPasswordErrorMessage(), LoginConstants.EMPTY_PASSWORD);
	}
	
	

	@AfterClass
	public void closeBrowser() {
		tearDown();
	}

}