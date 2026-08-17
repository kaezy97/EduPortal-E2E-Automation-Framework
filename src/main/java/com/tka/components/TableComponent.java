package com.tka.components;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class TableComponent {

	private final WebElement table;

	public TableComponent(WebElement table) {
		this.table = table;
	}

	public List<Map<String, String>> getTableData() {
		List<Map<String, String>> tableData = new ArrayList<>();
		List<WebElement> rows = table.findElements(By.xpath(".//tbody/tr"));
		List<String> headers = getHeaders();
		for (WebElement row : rows) {
			List<WebElement> cols = row.findElements(By.tagName("td"));
			if (cols.isEmpty()) {
				continue;
			}
			Map<String, String> rowData = new LinkedHashMap<>();
			for (int i = 0; i < headers.size() && i < cols.size(); i++) {
				rowData.put(headers.get(i), cols.get(i).getText().replace('\u00A0', ' ')
		                   .replaceAll("\\s+", " ")
		                   .trim());
			}
			tableData.add(rowData);
		}
		return tableData;
	}

	private List<String> getHeaders() {
		List<String> headers = new ArrayList<>();
		List<WebElement> headerCells = table.findElements(By.xpath(".//th"));
		for (WebElement header : headerCells) {
			headers.add(header.getText().trim());
		}
		return headers;
	}
}