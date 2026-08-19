package com.tka.base;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {

	private final WebDriver driver;
	private final WebDriverWait wait;

	public BasePage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	public void click(WebElement element) {
		wait.until(ExpectedConditions.elementToBeClickable(element)).click();
	}

	public void type(WebElement element, String text) {
		wait.until(ExpectedConditions.visibilityOf(element));
		element.clear();
		element.sendKeys(text);
	}

	public String getText(WebElement element) {
		return wait.until(ExpectedConditions.visibilityOf(element)).getText().trim();
	}

	public List<String> getTexts(List<WebElement> elements) {
		wait.until(ExpectedConditions.visibilityOfAllElements(elements));
		return elements.stream().map(e -> e.getText().trim()).toList();
	}

	public boolean isDisplayed(WebElement element) {
		return wait.until(ExpectedConditions.visibilityOf(element)).isDisplayed();
	}

	public boolean isEnabled(WebElement element) {
		return wait.until(ExpectedConditions.visibilityOf(element)).isEnabled();
	}

	public String getAttribute(WebElement element, String attribute) {
		return wait.until(ExpectedConditions.visibilityOf(element)).getAttribute(attribute);
	}

	public WebElement waitForVisibility(WebElement element) {
		return wait.until(ExpectedConditions.visibilityOf(element));
	}
	
	public Alert waitForAlertIsPresent() {
		return wait.until(ExpectedConditions.alertIsPresent());
	}

	public List<WebElement> waitForVisibilityOfElements(List<WebElement> element) {
		return wait.until(ExpectedConditions.visibilityOfAllElements(element));
	}

	public String getPageTitle() {
		return driver.getTitle();
	}

	public String getCurrentUrl() {
		return driver.getCurrentUrl();
	}

	public void waitUntilNumberOfWindowsToBe(int expectedWindowCount) {
		wait.until(ExpectedConditions.numberOfWindowsToBe(expectedWindowCount));
	}

}
