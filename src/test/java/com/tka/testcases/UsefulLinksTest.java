package com.tka.testcases;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import com.tka.base.TestBase;
import com.tka.constants.UsefulLinkConstants;
import com.tka.pages.DashboardPage;
import com.tka.pages.LoginPage;
import com.tka.pages.UsefulLinksPage;
import com.tka.utility.ConfigReader;

public class UsefulLinksTest extends TestBase {

	private UsefulLinksPage linksPage;
	private LoginPage loginPage;
	private DashboardPage dashboardPage;

	@BeforeClass
	public void setup() {
		initialization();
		loginPage = new LoginPage(getDriver());
		dashboardPage = loginPage.login(ConfigReader.getProperty("email"), ConfigReader.getProperty("password"));
		linksPage = dashboardPage.goToUsefulLinksPage();
	}

	@Test
	public void verifyPageTitle() {
		Assert.assertEquals(linksPage.getTitle(), UsefulLinkConstants.PAGE_TITLE);
	}

	@Test
	public void verifyTotalLinks() {
		Assert.assertEquals(linksPage.getTotalLinks(), 6);
	}

	@Test
	public void verifyLinkContentNotEmpty() {
		linksPage.getUsefulLinks().stream().forEach(link -> Assert.assertFalse(link.getContent().isBlank()));
	}

	@Test
	public void verifyContentPresent() {
		Assert.assertTrue(linksPage.isContentPresent("Schedule"));
	}

	@Test
	public void verifyAllLinksAreClickable() {
		linksPage.clickAndVerifyAllLinks();
	}

	@AfterClass
	public void closeBrowser() {
		tearDown();
	}

}
