package com.tka.repository;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class DashboardRepository {

	@FindBy(xpath = "//div[contains(@class,'small-box')]//h3")
	public List<WebElement> courseList;

	@FindBy(xpath = "//div[contains(@class,'small-box')]//p")
	public List<WebElement> courseDetailList;

	@FindBy(xpath = "//ul[@class='sidebar-menu']//span")
	public List<WebElement> navigationTab;

	@FindBy(xpath = "//a[contains(@class, 'small-box-footer')]")
	public List<WebElement> moreInfoLinks;

	@FindBy(xpath = "//a[normalize-space()='LOGOUT']")
	public WebElement logoutButton;

	@FindBy(xpath = "//div[@class='pull-left info']//p")
	public WebElement profileName;
	
	//Main Navigation
	@FindBy(xpath = "//span[normalize-space()='Users']")
	public WebElement usersLink;
	
	@FindBy(xpath = "//span[normalize-space()='Operators']")
	public WebElement operatorsLink;
	
	@FindBy(xpath = "//span[normalize-space()='Useful Links']")
	public WebElement usefullLinks;
	
	@FindBy(xpath = "//span[normalize-space()='Downloads']")
	public WebElement downloadLink;
}
