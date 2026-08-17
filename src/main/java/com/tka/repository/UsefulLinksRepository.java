package com.tka.repository;

import java.util.List;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class UsefulLinksRepository {

	@FindBy(xpath = "//table/tbody/tr[td]")
	public List<WebElement> rows;
	
}
