package com.tka.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class AddUserPage {
	WebDriver driver;

	public AddUserPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "username")
	private WebElement txtUsername;

	@FindBy(id = "mobile")
	private WebElement txtMobile;

	@FindBy(id = "email")
	private WebElement txtEmail;

	@FindBy(id = "course")
	private WebElement txtCourse;

	@FindBy(id = "password")
	private WebElement txtPassword;

	@FindBy(id = "Male")
	private WebElement maleRadio;

	@FindBy(id = "Female")
	private WebElement femaleRadio;

	@FindBy(xpath = "//select[@class='form-control']")
	private WebElement stateDropdown;

	@FindBy(id = "submit")
	private WebElement btnSubmit;

	public void enterText(WebElement element, String value) {
		element.clear();
		element.sendKeys(value);
	}

	public void selectGender(String gender) {
		if (gender.equalsIgnoreCase("Male")) {
			maleRadio.click();
		} else {
			femaleRadio.click();
		}
	}
	
	public void selectState(String state) {
		Select sc = new Select(stateDropdown);
		sc.selectByVisibleText(state);
	}
	
	public void selectSubmit() {
		btnSubmit.click();
	}

	public WebElement getTxtUsername() {
		return txtUsername;
	}

	public WebElement getTxtMobile() {
		return txtMobile;
	}

	public WebElement getTxtEmail() {
		return txtEmail;
	}

	public WebElement getTxtCourse() {
		return txtCourse;
	}

	public WebElement getTxtPassword() {
		return txtPassword;
	}
	
}
