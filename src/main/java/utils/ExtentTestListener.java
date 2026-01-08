//package utils;
//
//import org.testng.ITestContext;
//import org.testng.ITestListener;
//import org.testng.ITestResult;
//
//import com.aventstack.extentreports.ExtentReports;
//import com.aventstack.extentreports.ExtentTest;
//
//import base.BaseTest;
//
//public class ExtentTestListener  extends BaseTest implements ITestListener{
//	
//	private static ExtentReports extent = ExtentManager.getInstance();
//	
//	private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();
//	
//	@Override
//	public void onTestStart(ITestResult result) {
//		test.set(extent.createTest(result.getMethod().getMethodName()));
//	}
//	
//	@Override
//	public void onTestSuccess(ITestResult result) {
//		test.get().pass("Test Passed");
//	}
//	
//	@Override
//	public void onTestFailure(ITestResult result) {
//		String screenshotPath = ScreenshotUtils.captureScreenShot(driver, result.getMethod().getMethodName());
//		
//		test.get().fail(result.getThrowable());
//		test.get().addScreenCaptureFromPath(screenshotPath);
//	}
//	
//	@Override
//	public void onFinish(ITestContext context) {
//		extent.flush();
//	}
//	
//	
//	
//
//}

// ----------------------------------------------- 

//package utils;
//
//import org.openqa.selenium.WebDriver;
//import org.testng.ITestContext;
//import org.testng.ITestListener;
//import org.testng.ITestResult;
//
//import com.aventstack.extentreports.ExtentReports;
//import com.aventstack.extentreports.ExtentTest;
//
//import base.BaseTest;
//import utils.ExcelWriterUtils;
//
//public class ExtentTestListener implements ITestListener {
//
//    private static ExtentReports extent = ExtentManager.getInstance();
//    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();
//
//    @Override
//    public void onTestStart(ITestResult result) {
//        test.set(extent.createTest(result.getMethod().getMethodName()));
//    }
//
////    @Override
////    public void onTestSuccess(ITestResult result) {
////        test.get().pass("Test Passed");
////    }
////
////    @Override
////    public void onTestFailure(ITestResult result) {
////
////        Object currentClass = result.getInstance();
////        WebDriver driver =
////                ((BaseTest) currentClass).driver;
////
////        String screenshotPath =
////                ScreenshotUtils.captureScreenShot(
////                        driver,
////                        result.getMethod().getMethodName()
////                );
////
////        test.get().fail(result.getThrowable());
////
////        try {
////            test.get().addScreenCaptureFromPath(screenshotPath);
////        } catch (Exception e) {
////            e.printStackTrace();
////        }
////    }
//
//    @Override
//    public void onTestSuccess(ITestResult result) {
//        test.get().pass("Test Passed");
//        ExcelWriterUtils.writeResult(
//                result.getMethod().getMethodName(),
//                "PASS"
//        );
//    }
//
//    @Override
//    public void onTestFailure(ITestResult result) {
//
//        Object currentClass = result.getInstance();
//        WebDriver driver = ((BaseTest) currentClass).driver;
//
//        String screenshotPath =
//                ScreenshotUtils.captureScreenShot(
//                        driver,
//                        result.getMethod().getMethodName()
//                );
//
//        test.get().fail(result.getThrowable());
//        test.get().addScreenCaptureFromPath(screenshotPath);
//
//        ExcelWriterUtils.writeResult(
//                result.getMethod().getMethodName(),
//                "FAIL"
//        );
//    }
//
//    @Override
//    public void onFinish(ITestContext context) {
//        extent.flush();
//    }
//}


// ---------------------- NEW ------------------------

package utils;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import base.BaseTest;

public class ExtentTestListener implements ITestListener {

    private static ExtentReports extent = ExtentManager.getInstance();
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {
        test.set(extent.createTest(result.getMethod().getMethodName()));
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.get().pass("Test Passed");

        ExcelWriterExcelUtils.writeResult(
                result.getMethod().getMethodName(),
                "PASS"
        );
    }

    @Override
    public void onTestFailure(ITestResult result) {

        Object currentClass = result.getInstance();
        WebDriver driver = ((BaseTest) currentClass).driver;

        String screenshotPath =
                ScreenshotUtils.captureScreenShot(
                        driver,
                        result.getMethod().getMethodName()
                );

        test.get().fail(result.getThrowable());
        test.get().addScreenCaptureFromPath(screenshotPath);

        ExcelWriterExcelUtils.writeResult(
                result.getMethod().getMethodName(),
                "FAIL"
        );
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
    }
}
