package com.tka.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import com.tka.base.BasePage;
import com.tka.repository.LoginRepository;

public class LoginPage extends LoginRepository {

	private final WebDriver driver;
	private final BasePage basepage;
	private static final Logger log = LogManager.getLogger(LoginPage.class);

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		basepage = new BasePage(driver);
		PageFactory.initElements(driver, this);
		log.info("Initialized Login Page");
	}

	public String getCompanyName() {
		log.info("Fetching company name");
		return basepage.getText(companyName);
	}

	public String getCourseTitles() {
		log.info("Fetching course title");
		return basepage.getText(courseTitles);
	}

	public DashboardPage login(String email, String password) {
		log.info("Entering email");
		basepage.type(emailField, email);
		log.info("Entering password");
		basepage.type(passwordField, password);
		log.info("Clicking Sign In button");
		basepage.click(signInButton);
		log.info("Login submitted");
		return new DashboardPage(driver);
	}

	public String getEmailErrorMessage() {
		log.info("Fetching email error message");
		return basepage.getText(emailErrorMesg);
	}

	public String getPasswordErrorMessage() {
		log.info("Fetching password error message");
		return basepage.getText(passwordErrorMesg);
	}

	public RegisterPage clickOnRegisterLink() {
		log.info("Clicking Register Link");
		basepage.click(registerClickAbleLink);
		return new RegisterPage(driver);
	}

	public String getTitleOfPage() {
		return basepage.getPageTitle();
	}

}