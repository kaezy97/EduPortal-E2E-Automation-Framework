package com.tka.listeners;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.tka.base.TestBase;
import com.tka.reporting.ExtentManager;
import com.tka.utility.ScreenshotUtility;

public class TestListener implements ITestListener {

	private static final Logger log = LogManager.getLogger(TestListener.class);

	private static final ExtentReports extent = ExtentManager.getExtentReport();

	private static final ThreadLocal<ExtentTest> test = new ThreadLocal<>();

	@Override
	public void onStart(ITestContext context) {

		log.info("====================================");
		log.info("TEST SUITE STARTED : {}", context.getName());
		log.info("====================================");
	}

	@Override
	public void onFinish(ITestContext context) {

		extent.flush();

		log.info("====================================");
		log.info("TEST SUITE FINISHED : {}", context.getName());
		log.info("====================================");
		log.info("Extent Report Generated");
	}

	@Override
	public void onTestStart(ITestResult result) {

		ExtentTest extentTest = extent.createTest(result.getMethod().getMethodName());

		extentTest.assignCategory(result.getTestClass().getRealClass().getSimpleName());

		extentTest.info("Test Execution Started");

		test.set(extentTest);

		log.info("TEST STARTED : {}", result.getMethod().getMethodName());
	}

	@Override
	public void onTestSuccess(ITestResult result) {

		test.get().pass("Test Passed");

		log.info("TEST PASSED : {}", result.getMethod().getMethodName());

		test.remove();
	}

	@Override
	public void onTestFailure(ITestResult result) {

		log.error("TEST FAILED : {}", result.getMethod().getMethodName());

		log.error("Exception : ", result.getThrowable());

		test.get().fail("Failure Reason : " + result.getThrowable().getMessage());

		test.get().fail(result.getThrowable());

		try {

			if (TestBase.getDriver() != null) {

				String screenshotPath = ScreenshotUtility.captureScreenshot(TestBase.getDriver(),
						result.getMethod().getMethodName());

				test.get().addScreenCaptureFromPath(screenshotPath);
			}

		} catch (Exception e) {

			log.error("Unable to capture screenshot", e);
		}

		test.remove();
	}

	@Override
	public void onTestSkipped(ITestResult result) {

		if (result.getThrowable() != null) {
			test.get().skip(result.getThrowable());
		} else {
			test.get().skip("Test Skipped");
		}

		log.warn("TEST SKIPPED : {}", result.getMethod().getMethodName());

		test.remove();
	}
}