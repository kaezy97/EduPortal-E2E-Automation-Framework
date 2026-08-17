package com.tka.repository;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class OperatorsRepository {

	@FindBy(xpath = "//table")
	public WebElement OperatorsTable;
	
	
}
