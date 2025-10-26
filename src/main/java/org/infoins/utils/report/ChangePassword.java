package org.infoins.utils.report;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.model.Author;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public final class ChangePassword {

    private static ExtentReports extentReports;

    private ChangePassword() {}

    public static synchronized ExtentReports getInstance() {
        if (extentReports == null) {
            ExtentSparkReporter sparkReporter = new ExtentSparkReporter("reports/ChangePassword-extent.html");
            sparkReporter.config().setDocumentTitle("Change Password - Test Report");
            sparkReporter.config().setReportName("Change Password Suite");

            extentReports = new ExtentReports();
            extentReports.attachReporter(sparkReporter);
            extentReports.setSystemInfo("Environment", "QA");
            extentReports.setSystemInfo("Module", "Change Password");

        }
        return extentReports;
    }
}


