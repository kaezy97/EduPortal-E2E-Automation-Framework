package com.tka.repository;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginRepository {

	@FindBy(xpath = "//img")
	public WebElement logo;

	@FindBy(xpath = "//b[normalize-space()='TheKiranAcademy']")
	public WebElement companyName;

	@FindBy(xpath = "//h4[normalize-space()='JAVA | SELENIUM | PYTHON | AWS | SALESFORCE']")
	public WebElement courseTitles;

	@FindBy(id = "email")
	public WebElement emailField;

	@FindBy(id = "password")
	public WebElement passwordField;

	@FindBy(xpath = "//button[normalize-space()='Sign In']")
	public WebElement signInButton;

	@FindBy(id = "email_error")
	public WebElement emailErrorMesg;

	@FindBy(id = "password_error")
	public WebElement passwordErrorMesg;
	
	@FindBy(xpath = "//a[contains(text(),'Register')]")
	public WebElement registerClickAbleLink;
}
