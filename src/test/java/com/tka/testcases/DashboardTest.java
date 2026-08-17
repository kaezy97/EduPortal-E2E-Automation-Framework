package com.tka.testcases;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.tka.base.TestBase;
import com.tka.constants.DashboardConstants;
import com.tka.pages.DashboardPage;
import com.tka.pages.LoginPage;
import com.tka.utility.ConfigReader;

public class DashboardTest extends TestBase {

	private DashboardPage dashPage;
	private LoginPage loginPage;

	@BeforeClass
	public void setup() {
		initialization();
		loginPage = new LoginPage(getDriver());
		dashPage = loginPage.login(ConfigReader.getProperty("email"), ConfigReader.getProperty("password"));
	}

	@Test
	public void verifyCourseNames() {
		Assert.assertEquals(dashPage.getCourseNames(), DashboardConstants.COURSES);
	}

	@Test
	public void verifyCourseDetailNames() {
		Assert.assertEquals(dashPage.getCourseDetails(), DashboardConstants.COURSE_DETAILS);
	}

	@Test
	public void verifySeleniumMoreInfoPdfOpens() {
		String parentWindow = getDriver().getWindowHandle();
		dashPage.clickMoreInfo(DashboardConstants.SELENIUM);
		for (String window : getDriver().getWindowHandles()) {
			if (!window.equals(parentWindow)) {
				getDriver().switchTo().window(window);
				break;
			}
		}
		Assert.assertTrue(dashPage.getCurrentUrl().endsWith("pdf"));
		getDriver().close();
		getDriver().switchTo().window(parentWindow);
	}

	@AfterClass
	public void closeBrowser() {
		tearDown();
	}
}
