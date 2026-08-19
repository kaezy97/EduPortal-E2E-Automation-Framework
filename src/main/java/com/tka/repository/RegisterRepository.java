package com.tka.repository;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegisterRepository {

	@FindBy(xpath = "//p[contains(text(),'membership')]")
	public WebElement formHeading;
	
	@FindBy(xpath = "//input")
	public List<WebElement> form;
	
	@FindBy(xpath = "//button")
	public WebElement registerButton;
}
