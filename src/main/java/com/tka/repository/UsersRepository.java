package com.tka.repository;

import java.util.List;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class UsersRepository {

	@FindBy(xpath = "//h1[normalize-space()='Users']")
	public WebElement pageHeading;

	@FindBy(xpath = "//h3")
	public WebElement userListHeading;

	@FindBy(xpath = "//button[.='Add User']")
	public WebElement addUserButton;
	
	@FindBy(xpath = "//table/tbody/tr")
	public List<WebElement> rows;
	
	@FindBy(xpath="//table")
	public WebElement usersTable;

}
