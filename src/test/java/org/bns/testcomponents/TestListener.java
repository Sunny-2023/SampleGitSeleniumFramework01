package org.bns.testcomponents;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.framework.scotiabank.resources.ExtentReporterNG;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.annotations.Listeners;

import java.io.IOException;
import java.lang.reflect.Field;

@Listeners
public class TestListener extends BaseTest implements ITestListener {
    static ExtentReports extentReports= ExtentReporterNG.getExtentReports();
    ExtentTest extentTest;
    ThreadLocal<ExtentTest> threadLocal=new ThreadLocal<>();

    private Field getFieldFromClassHierarchy(Class<?> clazz, String fieldName) throws NoSuchFieldException {
        while (clazz != null) {
            try {
                return clazz.getDeclaredField(fieldName);  // works for private/protected
            } catch (NoSuchFieldException e) {
                clazz = clazz.getSuperclass(); // move to parent
            }
        }
        throw new NoSuchFieldException("Field '" + fieldName + "' not found in class hierarchy");
    }
    @Override
    public void onTestStart(ITestResult result) {
        extentTest=extentReports.createTest(result.getMethod().getMethodName());
        threadLocal.set(extentTest);

    }

    @Override
    public void onTestSuccess(ITestResult result) {

        threadLocal.get().log(Status.PASS,"Test Passed "+result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        threadLocal.get() .fail(result.getThrowable());
        WebDriver methodsDriver= null;
        Field driverField = null;
        try {
            driverField = getFieldFromClassHierarchy(
                    result.getTestClass().getRealClass(),
                    "driver"
            );
        } catch (NoSuchFieldException e) {
            throw new RuntimeException(e);
        }

        driverField.setAccessible(true);

        try {
            methodsDriver = (WebDriver) driverField.get(result.getInstance());
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }

        //Take a Screenshot
        String filePathForScreenshot=null;
        try {
            filePathForScreenshot=takeScreenshot(result.getMethod().getMethodName(),methodsDriver);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        //Attach a Screenshot
        threadLocal.get().addScreenCaptureFromPath(filePathForScreenshot,"ScreenShot01");
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ITestListener.super.onTestSkipped(result);
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
    }

    @Override
    public void onTestFailedWithTimeout(ITestResult result) {
        ITestListener.super.onTestFailedWithTimeout(result);
    }

    @Override
    public void onStart(ITestContext context) {
        ITestListener.super.onStart(context);
    }

    @Override
    public void onFinish(ITestContext context) {
//        ITestListener.super.onFinish(context);
        extentReports.flush();
    }
}
