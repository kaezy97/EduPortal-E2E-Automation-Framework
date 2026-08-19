package com.tka.pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import com.tka.base.BasePage;
import com.tka.repository.RegisterRepository;

public class RegisterPage extends RegisterRepository {

	private final WebDriver driver;
	private final BasePage basePage;
	private static final Logger log = LogManager.getLogger(RegisterPage.class);

	public RegisterPage(WebDriver driver) {
		this.driver = driver;
		basePage = new BasePage(driver);
		PageFactory.initElements(driver, this);
		log.info("Initialized Register Page");
	}

	public String getTitle() {
		String title = basePage.getPageTitle();
		log.info("Found Title: {}", title);
		return title;
	}

	public String getFormHeading() {
		String formHeader = formHeading.getText();
		log.info("Found FormHeader: {}", formHeader);
		return formHeader;
	}

	public String getRegisterForm(String name, String mobile, String email, String password) {
		for (WebElement input : form) {
			String placeholder = input.getAttribute("placeholder");
			if (placeholder != null) {
				String field = placeholder.toLowerCase().trim();
				log.debug("Processing field with placeholder: {}", field);
				switch (field) {
				case "name":
					log.info("Entering name: {}", name);
					basePage.type(input, name);
					break;
				case "mobile":
					log.info("Entering mobile: {}", mobile);
					basePage.type(input, mobile);
					break;
				case "email":
					log.info("Entering email: {}", email);
					basePage.type(input, email);
					break;
				case "password":
					log.info("Entering password");
					basePage.type(input, password);
					break;
				default:
                    log.warn("Unrecognized field placeholder: {}", placeholder);
                    break;
				}
			}
		}
		log.info("Clicking the Register button");
	    basePage.click(registerButton);

	    log.info("Waiting for registration alert to appear");
	    Alert alert = basePage.waitForAlertIsPresent();
	    
	    String alertText = alert.getText();
	    log.info("Alert captured with text: '{}'", alertText);

	    return alertText;
	}

}
