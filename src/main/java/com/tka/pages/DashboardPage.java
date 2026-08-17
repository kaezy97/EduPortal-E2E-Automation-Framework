package com.tka.pages;

import java.util.List;
import java.util.NoSuchElementException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import com.tka.base.BasePage;
import com.tka.repository.DashboardRepository;

public class DashboardPage extends DashboardRepository {

	private final WebDriver driver;
	private final BasePage basePage;
	private static final Logger log =
	        LogManager.getLogger(DashboardPage.class);

	public DashboardPage(WebDriver driver) {
		this.driver = driver;
		log.info("Initializing Dashboard Page");
		this.basePage = new BasePage(driver);
		PageFactory.initElements(driver, this);
	}

	public String getCurrentUrl() {
		log.info("Fetching dashboard URL");
		return basePage.getCurrentUrl();
	}
	
	public List<String> getCourseNames() {
		log.info("Fetching course names");
		return basePage.getTexts(courseList);
	}

	public List<String> getCourseDetails() {
		log.info("Fetching course details");
		return basePage.getTexts(courseDetailList);
	}
	
	public void clickMoreInfo(String courseName) {
		log.info("Searching More Info link for course: {}", courseName);
		basePage.waitForVisibilityOfElements(courseList);
		basePage.waitForVisibilityOfElements(moreInfoLinks);
		for (int i = 0; i < courseList.size(); i++) {
			if (basePage.getText(courseList.get(i)).equalsIgnoreCase(courseName.trim())) {
				log.info("Clicking More Info for course: {}", courseName);
				basePage.click(moreInfoLinks.get(i));;
				return;
			}
		}
		log.error("Course not found: {}", courseName);
		throw new NoSuchElementException(
	            "No 'More info' link found for course: " + courseName);
	}
	
	public List<String> getNavigationMenu() {
		log.info("Fetching navigation menu");
		return basePage.getTexts(navigationTab);
	}

	public LoginPage logout() {
		log.info("Logging out from application");
		basePage.click(logoutButton);
		return new LoginPage(driver);
	}

	
	public UsersPage goToUsersPage() {
		log.info("Navigating to Users Page");
		basePage.click(usersLink);
		return new UsersPage(driver);
	}
	
	public OperatorsPage goToOperatorsPage() {
		log.info("Navigating to Operators Page");
		basePage.click(operatorsLink);
		return new OperatorsPage(driver);
	}

	public UsefulLinksPage goToUsefulLinksPage() {
		log.info("Navigating to Useful Links Page");
		basePage.click(usefullLinks);
		return new UsefulLinksPage(driver);
	}

	public DownloadsPage goToDownloadsPage() {
		log.info("Navigating to Downloads Page");
		basePage.click(downloadLink);
		return new DownloadsPage(driver);
	}

}
