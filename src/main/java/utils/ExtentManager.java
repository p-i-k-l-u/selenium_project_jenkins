//package utils;
//
//import com.aventstack.extentreports.ExtentReports;
//import com.aventstack.extentreports.reporter.ExtentSparkReporter;
//
//public class ExtentManager {
//
//    private static ExtentReports extent;
//
//    public static ExtentReports getInstance() {
//        if (extent == null) {
//            ExtentSparkReporter reporter =
//                    new ExtentSparkReporter("reports/ExtentReport.html");
//            reporter.config().setReportName("OrangeHRM Automation Report");
//            reporter.config().setDocumentTitle("Test Execution Report");
//
//            extent = new ExtentReports();
//            extent.attachReporter(reporter);
//        }
//        return extent;
//    }
//}


// --------------------------------------------------------------
package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    private static ExtentReports extent;

    private ExtentManager() {
        // prevent object creation
    }

    public static ExtentReports getInstance() {

        if (extent == null) {

            ExtentSparkReporter reporter =
                    new ExtentSparkReporter("reports/ExtentReport.html");

            reporter.config().setReportName("OrangeHRM Automation Report");
            reporter.config().setDocumentTitle("Test Execution Report");

            extent = new ExtentReports();
            extent.attachReporter(reporter);

            extent.setSystemInfo("Project", "OrangeHRM");
            extent.setSystemInfo("Framework", "Selenium + TestNG");
            extent.setSystemInfo("Executed By", "Piklu");
        }

        return extent;
    }
}
