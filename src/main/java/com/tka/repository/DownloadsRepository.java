package com.tka.repository;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class DownloadsRepository {

	@FindBy(xpath = "//table")
	public WebElement downloadsTable;

}
