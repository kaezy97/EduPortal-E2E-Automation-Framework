package com.tka.pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import com.tka.base.BasePage;
import com.tka.components.TableComponent;
import com.tka.mapper.OperatorMapper;
import com.tka.model.Operator;
import com.tka.repository.OperatorsRepository;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class OperatorsPage extends OperatorsRepository {

	private final WebDriver driver;
	private final BasePage basePage;
	private static final Logger logger = LogManager.getLogger(OperatorsPage.class);

	public OperatorsPage(WebDriver driver) {
		this.driver = driver;
		this.basePage = new BasePage(driver);
		PageFactory.initElements(driver, this);
		logger.info("OperatorsPage initialized.");
	}

	public String getPageTitle() {
		String title = basePage.getPageTitle();
		logger.info("Fetched page title: {}", title);
		return title;
	}

	public List<Operator> getOperatorsTableData() {
		logger.debug("Fetching and mapping operators table data...");
		TableComponent table = new TableComponent(OperatorsTable);
		List<Operator> list = table.getTableData().stream().map(OperatorMapper::map).toList();
		return list;
	}

	public int getTotalOperators() {
		int count = getOperatorsTableData().size();
		logger.info("Total operators count: {}", count);
		return count;
	}

	public List<String> getNoDuplicateOperatorIds() {
		logger.info("Fetching list of operator IDs.");
		return getOperatorsTableData().stream().map(Operator::getId).toList();
	}

	public List<String> getNoDuplicateContactNumbers() {
		logger.info("Fetching list of operator contact numbers.");
		return getOperatorsTableData().stream().map(Operator::getContact).toList();
	}

	public String getOperatorByName(String name) {
		logger.info("Searching for operator by name: {}", name);
		String result = getOperatorsTableData().stream().filter(e -> e.getPerson().equalsIgnoreCase(name))
				.map(e -> e.getPerson()).findFirst().orElse(null);
		if (result == null) {
			logger.warn("Operator with name '{}' was not found.", name);
		} else {
			logger.info("Found operator: {}", result);
		}
		return result;
	}

	public List<String> getSundayOperators() {
		logger.info("Filtering operators available on Sunday.");
		return getOperatorsTableData().stream().filter(e -> e.getTimings().contains("Sunday")).map(Operator::getPerson)
				.toList();
	}

	public List<String> getWhatsAppOnlyOperators() {
		logger.info("Filtering operators with 'Whats App Only' contact method.");
		return getOperatorsTableData().stream().filter(e -> e.getConnectMethods().contains("Whats App Only"))
				.map(Operator::getPerson).toList();
	}

	public String getOperatorsByPurpose(String purpose) {
		logger.info("Searching for operator by purpose: {}", purpose);
		String result = getOperatorsTableData().stream().filter(e -> e.getPurpose().contains(purpose))
				.map(Operator::getPerson).findFirst().orElse(null);
		if (result == null) {
			logger.warn("No operator found matching purpose: {}", purpose);
		}
		return result;
	}

	public boolean isOperatorPresent(String name) {
		logger.info("Checking presence of operator: {}", name);
		boolean isPresent = getOperatorsTableData().stream().anyMatch(e -> e.getPerson().equals(name));
		logger.info("Is operator '{}' present? {}", name, isPresent);
        return isPresent;
	}
}
