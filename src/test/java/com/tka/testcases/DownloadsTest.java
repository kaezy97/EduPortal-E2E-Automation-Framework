package com.tka.testcases;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.tka.base.TestBase;
import com.tka.model.Download;
import com.tka.pages.DashboardPage;
import com.tka.pages.DownloadsPage;
import com.tka.pages.LoginPage;
import com.tka.utility.ConfigReader;

public class DownloadsTest extends TestBase {

	private LoginPage loginPage;
	private DashboardPage dashboardPage;
	private DownloadsPage downloadsPage;
	private List<Download> downloads;

	@BeforeClass
	public void setup() {
		initialization();
		loginPage = new LoginPage(getDriver());
		dashboardPage = loginPage.login(ConfigReader.getProperty("email"), ConfigReader.getProperty("password"));
		downloadsPage = dashboardPage.goToDownloadsPage();
		downloads = downloadsPage.getDownloadsTableData();
	}

	@Test
	public void verifyDownloadCount() {
		Assert.assertEquals(downloads.size(), 7);
	}

	@Test
	public void verifyJdkPresent() {
		boolean found = downloads.stream()
				.anyMatch(d -> d.getName().contains("Java Development Kit"));
		Assert.assertTrue(found);
	}

	@Test
	public void verifyChromeDriverPresent() {
		boolean found = downloads.stream()
				.anyMatch(d -> d.getName().contains("Chrome Driver"));
		Assert.assertTrue(found);
	}

	@Test
	public void verifyVersionPresent() {
		downloadsPage.getDownloadsTableData().forEach(download -> Assert.assertFalse(download.getVersion().isBlank()));
	}

	@Test
	public void verifyFirefox64BitDownload() {
		Download firefox = downloads.stream().filter(d -> d.getName().contains("Firefox"))
				.findFirst().orElseThrow();
		Assert.assertTrue(firefox.isBit64Available());
	}

	@AfterClass
	public void closeBrowser() {
		tearDown();
	}

}
