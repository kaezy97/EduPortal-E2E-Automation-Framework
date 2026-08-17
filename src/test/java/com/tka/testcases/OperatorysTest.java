package com.tka.testcases;

import java.util.HashSet;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.tka.base.TestBase;
import com.tka.constants.OperatorsConstants;
import com.tka.mapper.OperatorMapper;
import com.tka.model.Operator;
import com.tka.pages.DashboardPage;
import com.tka.pages.LoginPage;
import com.tka.pages.OperatorsPage;
import com.tka.utility.ConfigReader;
import com.tka.utility.ExcelUtility;

public class OperatorysTest extends TestBase {

	private OperatorsPage operatorsPage;
	private LoginPage loginPage;
	private DashboardPage dashboardPage;

	@BeforeClass
	public void setup() {
		initialization();
		loginPage = new LoginPage(getDriver());
		dashboardPage = loginPage.login(ConfigReader.getProperty("email"), ConfigReader.getProperty("password"));
		operatorsPage = dashboardPage.goToOperatorsPage();
	}

	@Test
	public void verifyPageTitle() {
		Assert.assertEquals(operatorsPage.getPageTitle(), OperatorsConstants.PAGE_TITLE);
	}

	@Test
	public void verifyOperatorsTableData() {
		ExcelUtility excelUtility = new ExcelUtility(OperatorsConstants.FILE_PATH);
		Assert.assertEquals(operatorsPage.getOperatorsTableData(),
				excelUtility.getAllData("Operators").stream().map(OperatorMapper::map).toList());
	}

	@Test
	public void verifyOperatorsCount() {
		Assert.assertEquals(operatorsPage.getTotalOperators(), 5);
	}

	@Test
	public void verifyNoDuplicateOperatorIds() {
		List<String> ids = operatorsPage.getNoDuplicateOperatorIds();
		Assert.assertEquals(ids.size(), new HashSet<>(ids).size());
	}

	@Test
	public void verifyNoDuplicateContactNumbers() {
		List<String> contacts = operatorsPage.getNoDuplicateContactNumbers();
		Assert.assertEquals(contacts.size(), new HashSet<>(contacts).size());
	}

	@Test
	public void verifyOperatorNamesNotEmpty() {
		operatorsPage.getOperatorsTableData().forEach(operator -> Assert.assertFalse(operator.getPerson().isBlank()));
	}

	@Test
	public void verifyOperatorAvailableOnSunday() {
		boolean found = operatorsPage.getOperatorsTableData().stream()
				.anyMatch(op -> op.getTimings().contains("Sunday"));
		Assert.assertTrue(found);
	}

	@Test
	public void verifySundayOperators() {
		Assert.assertEquals(operatorsPage.getSundayOperators(), OperatorsConstants.SUNDAY_OPERATORS);
	}

	@Test
	public void verifyWhatsAppOnlyOperators() {
		Assert.assertEquals(operatorsPage.getWhatsAppOnlyOperators(), OperatorsConstants.WHATS_APP_ONLY_OPERATORS);
	}

	@Test
	public void verifyEmailSupportAvailable() {
		boolean found = operatorsPage.getOperatorsTableData().stream()
				.anyMatch(op -> op.getConnectMethods().toString().toLowerCase().contains("email"));
		Assert.assertTrue(found);
	}

	@Test
	public void verifyHelpDeskOperatorExists() {
		boolean found = operatorsPage.getOperatorsTableData().stream()
				.anyMatch(op -> op.getPurpose().contains("HelpDesk"));
		Assert.assertTrue(found);
	}

	@Test
	public void verifyKiranDetails() {
		Operator kiran = operatorsPage.getOperatorsTableData().stream().filter(op -> op.getPerson().equals("Kiran"))
				.findFirst().orElseThrow();
		Assert.assertEquals(kiran.getContact(), "9552343698");
	}

	@Test
	public void verifyOperatorByName() {
		Assert.assertEquals(operatorsPage.getOperatorByName("Kiran"), "Kiran");
	}

	@Test
	public void verifyOperatorsByPurpose() {
		Assert.assertEquals(operatorsPage.getOperatorsByPurpose("Administration"), "Akash");
	}

	@Test
	public void verifyIsOperatorPresent() {
		Assert.assertTrue(operatorsPage.isOperatorPresent("Akash"));
	}

	@AfterClass
	public void closeBrowser() {
		tearDown();
	}

}
