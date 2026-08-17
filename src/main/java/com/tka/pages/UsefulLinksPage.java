package com.tka.pages;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import com.tka.base.BasePage;
import com.tka.model.UsefulLink;
import com.tka.repository.UsefulLinksRepository;

public class UsefulLinksPage extends UsefulLinksRepository {

	private final WebDriver driver;
	private final BasePage basePage;
	private static final Logger log = LogManager.getLogger(UsefulLinksPage.class);

	public UsefulLinksPage(WebDriver driver) {
		this.driver = driver;
		this.basePage = new BasePage(driver);
		PageFactory.initElements(driver, this);
		log.info("Initialized UsefulLinksPage.");
	}

	public String getTitle() {
		log.info("Fetching title of UsefulLinksPage.");
		String title = basePage.getPageTitle();
		log.debug("UsefulLinksPage title retrieved: {}", title);
		return title;
	}

	public List<UsefulLink> getUsefulLinks() {
		List<UsefulLink> links = new ArrayList<>();
		for (WebElement row : rows) {
			List<WebElement> cols = row.findElements(By.tagName("td"));
			if (cols.isEmpty()) {
				continue;
			}
			String srNo = cols.get(0).getText();
			String content = cols.get(1).getText();
			String url = cols.get(2).findElement(By.tagName("a")).getAttribute("href");
			links.add(new UsefulLink(srNo, content, url));
		}
		return links;
	}

	public int getTotalLinks() {
		log.info("Getting total count of useful links.");
		int total = getUsefulLinks().size();
		log.info("Total useful links count: {}", total);
		return total;
	}

	public boolean isContentPresent(String content) {
		log.info("Checking if content '{}' is present in useful links.", content);
		boolean isPresent = getUsefulLinks().stream().anyMatch(e -> e.getContent().equalsIgnoreCase(content));
		log.info("Content '{}' present status: {}", content, isPresent);
		return isPresent;
	}

	public void clickAndVerifyAllLinks() {
		log.info("Starting click and verification process for all useful links.");
		String parentWin = driver.getWindowHandle();
		for (WebElement row : rows) {
			try {
				WebElement link = row.findElement(By.tagName("a"));
				String href = link.getAttribute("href");
				log.info("Clicking link with target URL: {}", href);
				link.click();
				Set<String> windows = driver.getWindowHandles();
				for (String window : windows) {
					if (!window.equals(parentWin)) {
						log.debug("Switching to child window [{}] and closing it.", window);
						driver.switchTo().window(window);
						driver.close();
					}
				}
				driver.switchTo().window(parentWin);
				log.debug("Switched back to parent window [{}].", parentWin);
			} catch (Exception e) {
				log.error("Error occurred while interacting with link in row: {}", e.getMessage(), e);
			}
		}
		log.info("Completed clicking and verifying all useful links.");
	}

}
