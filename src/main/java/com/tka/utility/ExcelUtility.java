package com.tka.utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import com.tka.model.User;

public class ExcelUtility {

	private String filePath;

	public ExcelUtility(String filePath) {
		this.filePath = filePath;
	}

	public List<Map<String, String>> getAllData(String sheetName) {
		List<Map<String, String>> data = new ArrayList<Map<String, String>>();
		try (FileInputStream fis = new FileInputStream(filePath); Workbook wb = WorkbookFactory.create(fis);) {
			Sheet sheet = wb.getSheet(sheetName);
			Row headRow = sheet.getRow(0);
			DataFormatter dtf = new DataFormatter();
			for (int i = 1; i <= sheet.getLastRowNum(); i++) {
				Row row = sheet.getRow(i);
				Map<String, String> rowData = new LinkedHashMap<String, String>();
				for (int j = 0; j < headRow.getLastCellNum(); j++) {
					String colName = dtf.formatCellValue(headRow.getCell(j)).trim();
					String colValue = dtf.formatCellValue(row.getCell(j)).replace('\u00A0', ' ').replaceAll("\\s+", " ")
							.trim();
					;
					rowData.put(colName, colValue);
				}
				data.add(rowData);
			}
		} catch (Exception e) {
			throw new RuntimeException(e);
		}

		return data;
	}

	public List<User> getUsersFromExcel(String sheetName) {
		List<User> users = new ArrayList<>();
		try (FileInputStream fis = new FileInputStream(filePath); Workbook workbook = WorkbookFactory.create(fis)) {
			Sheet sheet = workbook.getSheet(sheetName);
			DataFormatter formatter = new DataFormatter();
			for (int i = 1; i <= sheet.getLastRowNum(); i++) {
				Row row = sheet.getRow(i);
				User user = new User(formatter.formatCellValue(row.getCell(0)),
						formatter.formatCellValue(row.getCell(1)), formatter.formatCellValue(row.getCell(2)),
						formatter.formatCellValue(row.getCell(3)), formatter.formatCellValue(row.getCell(4)),
						formatter.formatCellValue(row.getCell(5)), formatter.formatCellValue(row.getCell(6)));

				users.add(user);
			}

		} catch (Exception e) {
			throw new RuntimeException(e);
		}
		return users;
	}

}
