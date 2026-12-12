package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ExtentReportListener implements ITestListener {

    private static ExtentReports extent;
    private static final ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    @Override
    public synchronized void onStart(ITestContext context) {
        if (extent == null) {
            ExtentSparkReporter spark = new ExtentSparkReporter("reports/ExtentReport.html");
            spark.config().setReportName("Automation Exercise - E2E Test Report");
            spark.config().setDocumentTitle("Test Report");
            extent = new ExtentReports();
            extent.attachReporter(spark);
        }
    }

    @Override
    public void onTestStart(ITestResult result) {
        String name = result.getMethod().getMethodName();
        Object[] params = result.getParameters();
        if (params.length > 0) {
            name += " [" + params[0] + "]";
        }
        test.set(extent.createTest(name, result.getMethod().getDescription()));
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.get().pass("Test passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        test.get().fail(result.getThrowable());
        try {
            Object instance = result.getInstance();
            if (instance instanceof BaseTest) {
                String path = ScreenshotUtil.capture(((BaseTest) instance).getDriver(),
                        result.getMethod().getMethodName());
                if (path != null) {
                    test.get().addScreenCaptureFromPath(path);
                }
            }
        } catch (Exception e) {
            test.get().warning("Screenshot failed: " + e.getMessage());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentTest t = test.get();
        if (t == null) {
            t = extent.createTest(result.getMethod().getMethodName());
        }
        t.skip(result.getThrowable() == null ? "Skipped" : result.getThrowable().getMessage());
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
    }
}

/*
 * ================= FILE INFO =================
 * FILE NAME      : ExtentReportListener.java
 * KIS KI HAI     : Utility / Helper file (bonus: HTML report)
 * KAHAN RAKHNI   : ecommerce-automation/src/test/java/utils/ExtentReportListener.java
 * KYA KARTI HAI  : Test ke baad reports/ExtentReport.html banati hai. Fail hone par screenshot attach karti hai.
 * NOTE           : testng.xml me <listeners> me registered hai, isliye automatic chalti hai.
 */
