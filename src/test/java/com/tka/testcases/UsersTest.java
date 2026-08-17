package com.tka.testcases;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import com.tka.base.TestBase;
import com.tka.constants.UsersConstants;
import com.tka.model.User;
import com.tka.pages.DashboardPage;
import com.tka.pages.LoginPage;
import com.tka.pages.UsersPage;
import com.tka.utility.ConfigReader;
import com.tka.utility.ExcelUtility;

public class UsersTest extends TestBase {

	private LoginPage loginPage;
	private UsersPage usersPage;
	private DashboardPage dashboardPage;
	

	@BeforeClass
	public void setup() {
		initialization();
		loginPage = new LoginPage(getDriver());
		dashboardPage = loginPage.login(ConfigReader.getProperty("email"), ConfigReader.getProperty("password"));
		usersPage = dashboardPage.goToUsersPage();
	}

	@Test
	public void verifyPageTitle() {
		Assert.assertEquals(usersPage.getPageTitle(), UsersConstants.PAGE_TITLE);
	}

	@Test
	public void verifyCurrentURL() {
		Assert.assertEquals(usersPage.getCurrentURL(), UsersConstants.PAGE_URL);
	}

	@Test
	public void verifyPageHeading() {
		Assert.assertEquals(usersPage.getPageHeading(), UsersConstants.PAGE_HEADING);
	}

	@Test
	public void verifyUserListHeading() {
		Assert.assertEquals(usersPage.getUserListHeading(), UsersConstants.USER_LIST_HEADING);
	}

	@Test
	public void verifyAddUserButtonDisplayed() {
		Assert.assertTrue(usersPage.isAddUserButtonDisplayed());
	}

	/*
	 * @Test public void verifyUsersTableData() { ExcelUtility excel = new
	 * ExcelUtility(UsersConstants.FILE_PATH); List<Map<String, String>>
	 * expectedData = excel.getAllData("Users"); List<Map<String, String>>
	 * actualData = usersPage.getUsersTableData(); Assert.assertEquals(expectedData,
	 * actualData); }
	 */

	/*
	 * @Test public void verifyUsersTableData() { ExcelUtility excel = new
	 * ExcelUtility(UsersConstants.FILE_PATH); List<User> expectedUsers =
	 * excel.getUsersFromExcel("Users"); List<User> actualUsers =
	 * usersPage.getUsersTableData(); Assert.assertEquals(expectedUsers,
	 * actualUsers); }
	 */

	/*
	 * @Test public void verifyUsersTableData() { ExcelUtility excel = new
	 * ExcelUtility(UsersConstants.FILE_PATH); List<User> expectedUsers =
	 * excel.getAllData("Users").stream().map(UserMapper::map).toList(); List<User>
	 * actualUsers =
	 * usersPage.getUsersTableData().stream().map(UserMapper::map).toList();
	 * Assert.assertEquals(actualUsers, expectedUsers); }
	 */

	@Test
	public void verifyUsersTableData() {
		ExcelUtility excel = new ExcelUtility(UsersConstants.FILE_PATH);
		List<User> expectedUsers = excel.getUsersFromExcel("Users");
		List<User> actualUsers = usersPage.getUsersTableData();
		/*
		 * System.out.println(expectedUsers); System.out.println(actualUsers);
		 */
		Assert.assertEquals(actualUsers, expectedUsers);
	}

	@AfterClass
	public void closeBrowser() {
		tearDown();
	}

}
