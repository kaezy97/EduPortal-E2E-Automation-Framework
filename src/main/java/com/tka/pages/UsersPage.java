package com.tka.pages;

import java.util.List;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import com.tka.base.BasePage;
import com.tka.components.TableComponent;
import com.tka.mapper.UserMapper;
import com.tka.model.User;
import com.tka.repository.UsersRepository;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class UsersPage extends UsersRepository {

	private final WebDriver driver;
	private final BasePage basePage;
	private static final Logger log = LogManager.getLogger(UsersPage.class);

	public UsersPage(WebDriver driver) {
		basePage = new BasePage(driver);
		this.driver = driver;
		log.info("Initializing Users Page");
		PageFactory.initElements(driver, this);
	}

	public String getPageTitle() {
		log.info("Fetching Users page title");
		return basePage.getPageTitle();
	}

	public String getCurrentURL() {
		log.info("Fetching Users page URL");
		return basePage.getCurrentUrl();
	}

	public String getPageHeading() {
		log.info("Fetching page heading");
		return basePage.getText(pageHeading);
	}

	public String getUserListHeading() {
		log.info("Fetching User List heading");
		return basePage.getText(userListHeading);
	}

	public boolean isAddUserButtonDisplayed() {
		log.info("Checking Add User button visibility");
		return basePage.isDisplayed(addUserButton);
	}

	public AddUserPage clickAddUser() {
		log.info("Clicking Add User button");
		basePage.click(addUserButton);
		log.info("Navigated to Add User Page");
		return new AddUserPage(driver);
	}

	// Table

	/*
	 * public List<Map<String, String>> getUsersTableData() { List<Map<String,
	 * String>> users = new ArrayList<Map<String, String>>(); for (WebElement row :
	 * rows) { List<WebElement> cols = row.findElements(By.tagName("td"));
	 * if(cols.isEmpty()) { continue; } Map<String, String> user = new
	 * LinkedHashMap<String, String>(); user.put("#", cols.get(0).getText());
	 * user.put("Username", cols.get(1).getText()); user.put("Email",
	 * cols.get(2).getText()); user.put("Mobile", cols.get(3).getText());
	 * user.put("Course", cols.get(4).getText()); user.put("Gender",
	 * cols.get(5).getText()); user.put("State", cols.get(6).getText());
	 * 
	 * users.add(user); } return users; }
	 */

	/*
	 * public List<User> getUsersTableData() { List<User> users = new ArrayList<>();
	 * for (WebElement row : rows) { List<WebElement> cols =
	 * row.findElements(By.tagName("td")); if (cols.isEmpty()) { continue; } User
	 * user = new User(cols.get(0).getText(), cols.get(1).getText(),
	 * cols.get(2).getText(), cols.get(3).getText(), cols.get(4).getText(),
	 * cols.get(5).getText(), cols.get(6).getText()); users.add(user); } return
	 * users; }
	 */

	/*
	 * public List<Map<String, String>> getUsersTableData() { TableComponent table =
	 * new TableComponent(usersTable); return table.getTableData(); }
	 */

	public List<User> getUsersTableData() {
		log.info("Reading Users table data");
		TableComponent table = new TableComponent(usersTable);
		List<User> users = table.getTableData().stream().map(UserMapper::map).toList();
		log.info("Total users found : {}", users.size());
		if (!users.isEmpty()) {
			log.debug("First User : {}", users.get(0));
			log.debug("Last User : {}", users.get(users.size() - 1));
		}

		return users;
	}

}
