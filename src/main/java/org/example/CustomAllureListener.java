package org.example;

import io.qameta.allure.Attachment;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.IInvokedMethod;
import org.testng.IInvokedMethodListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import static org.example.DriverPool.getDriver;

@Slf4j
public class CustomAllureListener implements ITestListener, IInvokedMethodListener {
    @Override
    public void onTestSuccess(ITestResult result) {
        log.info("Test Success: " + result.getName());
        ITestListener.super.onTestSuccess(result);
    }

    @Override
    public void onTestFailure(ITestResult result) {
        log.info("Test Failure: " + result.getName());
        ITestListener.super.onTestFailure(result);

        makeScreenshotAttachment();
        makeDOMAttachment();
    }

    @Attachment(value="Page screen", type="image/png")
    public byte[] makeScreenshotAttachment() {
        log.info("Driver = " + getDriver());
        log.info("makeScreenShot");
        return ((TakesScreenshot)getDriver()).getScreenshotAs(OutputType.BYTES);
    }

    @Attachment(value="{0}", type="text/plain")
    public String makeDOMAttachment() {
        return getDriver().getPageSource();
    }
//
//    @Override
//    public void afterInvocation(IInvokedMethod method, ITestResult testResult) {
//        IInvokedMethodListener.super.afterInvocation(method, testResult);
//        if(testResult.getStatus() == ITestResult.FAILURE){
//            makeDOMAttachment();
//            makeScreenshotAttachment();
//        }
//    }

}
