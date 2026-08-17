package com.tka.reporting;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

	private static ExtentReports extent;

	public static ExtentReports getExtentReport() {
		if (extent == null) {
			ExtentSparkReporter spark = new ExtentSparkReporter("reports/ExtentReport.html");
			spark.config().setDocumentTitle("JBK Automation Report");
			spark.config().setReportName("JBK Test Execution");
			extent = new ExtentReports();
			extent.attachReporter(spark);
			extent.setSystemInfo("Tester", "Kshitij Bhardwaj");
			extent.setSystemInfo("Framework", "Selenium + TestNG");
			extent.setSystemInfo("Language", "Java");
		}
		return extent;
	}
}