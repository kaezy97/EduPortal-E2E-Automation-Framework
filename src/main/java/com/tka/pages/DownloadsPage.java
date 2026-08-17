package com.tka.pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import com.tka.base.BasePage;
import com.tka.model.Download;
import com.tka.repository.DownloadsRepository;

public class DownloadsPage extends DownloadsRepository {

	private WebDriver driver;
	private BasePage basePage;
	private static final Logger log = LogManager.getLogger(UsefulLinksPage.class);

	public DownloadsPage(WebDriver driver) {
		this.driver = driver;
		this.basePage = new BasePage(driver);
		PageFactory.initElements(driver, this);
		log.info("DownloadsPage initialized.");
	}

	public List<Download> getDownloadsTableData() {
		List<Download> downloads = new ArrayList<>();
		List<WebElement> rows = downloadsTable.findElements(By.xpath(".//tbody/tr"));
		for (WebElement row : rows) {
			List<WebElement> cols = row.findElements(By.tagName("td"));
			if (cols.isEmpty()) {
				continue;
			}
			driver.manage().timeouts().implicitlyWait(Duration.ZERO);
			downloads.add(new Download(cols.get(0).getText().trim(), cols.get(2).getText().trim(),
					cols.get(3).getText().trim(), !cols.get(4).findElements(By.tagName("a")).isEmpty(),
					!cols.get(5).findElements(By.tagName("a")).isEmpty(),
					!cols.get(6).findElements(By.tagName("a")).isEmpty()));
		}
		return downloads;
	}

}
