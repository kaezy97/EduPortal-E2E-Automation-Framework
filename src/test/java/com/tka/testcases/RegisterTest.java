package com.tka.testcases;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import com.tka.base.TestBase;
import com.tka.constants.RegisterConstants;
import com.tka.dataprovider.RegisterData;
import com.tka.pages.LoginPage;
import com.tka.pages.RegisterPage;
import com.tka.utility.ConfigReader;

public class RegisterTest extends TestBase {

	private LoginPage loginPage;
	private RegisterPage registerPage;

	@BeforeClass
	public void setup() {
		initialization();
		getDriver().get(ConfigReader.getProperty("url"));
		loginPage = new LoginPage(getDriver());
		registerPage = loginPage.clickOnRegisterLink();
	}

	@Test
	public void verifyPageTitle() {
		Assert.assertEquals(registerPage.getTitle(), RegisterConstants.PAGE_TITLE);
	}

	@Test
	public void verifyFormHeading() {
		Assert.assertEquals(registerPage.getFormHeading(), RegisterConstants.FORM_HEADING);
	}

	@Test(dataProvider = "validRegistrationData", dataProviderClass = RegisterData.class)
	public void verifyRegisterForm(String name, String mobile, String email, String password) {
		String actualAlertText = registerPage.getRegisterForm(name, mobile, email, password);
		Assert.assertEquals(actualAlertText, RegisterConstants.ALERT_MESSEGE);
	}

	@AfterClass
	public void closeBrowser() {
		tearDown();
	}

}
