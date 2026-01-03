package org.framework.scotiabank.resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporterNG {

    public static ExtentReports getExtentReports(){
        String filepath=System.getProperty("user.dir")+"/src/main/java/org/framework/scotiabank/reports/index.html";
//        System.out.println(filepath);
        ExtentSparkReporter extentSparkReporter=new ExtentSparkReporter(filepath);
        extentSparkReporter.config().setReportName("Sample Test 001");
        extentSparkReporter.config().setDocumentTitle("Test Result For Sample");
        ExtentReports extentReports=new ExtentReports();
        extentReports.attachReporter(extentSparkReporter);
        extentReports.setSystemInfo("Tester","Kishan");
        return extentReports;
    }
}
