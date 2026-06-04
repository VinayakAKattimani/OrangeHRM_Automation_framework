package com.orangehrm.listeners;

import com.orangehrm.Base.Page;
import com.orangehrm.utilities.MailUtility;
import com.orangehrm.utilities.TestUtilities;
import com.relevantcodes.extentreports.LogStatus;
import org.testng.*;

import java.io.IOException;

public class CustomerListener extends Page implements ITestListener {

    public void onFinish(ISuite suite){
       String subject = "OrangeHRM Automation Execution Report";
       String body = "Executions Completed\n\n" + "Passed Tests : " + suite.getResults().size();

        MailUtility.sendEmail(subject, body);
    }

    public void onStart(ITestContext context){

    }

    public void onTestFailedButWithinSuccessPercentage(ITestResult result){

    }
    //    @Override
    public void onTestFailure(ITestResult result){
        System.setProperty("org.uncommons.reportng.escape-output","false");
        try {
            TestUtilities.captureScreenshot();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        test.log(LogStatus.FAIL, result.getName().toUpperCase()+" Failed with exception : "+result.getThrowable());
        test.log(LogStatus.FAIL, test.addScreenCapture(TestUtilities.screenshotName));


        Reporter.log("Capturing Screenshot");
        Reporter.log("<a target='_blank' href="+TestUtilities.screenshotName+">Screenshot</a>");
        Reporter.log("<br>");
        Reporter.log("<br>");
        Reporter.log("<a target='_blank' href="+TestUtilities.screenshotName+"><img src="+TestUtilities.screenshotName+" height=200 width=200></img></a>");
        rep.endTest(test);
        rep.flush();
    }

    public void onTestSkipped(ITestResult result){
        test.log(LogStatus.SKIP, result.getMethod()+" Skipped the test");
        rep.endTest(test);
        rep.flush();
    }

    public void onTestStart(ITestResult result){
        test = rep.startTest(result.getName().toUpperCase());

//        if(!TestUtil.isTestRunnable(result.getMethod().getMethodName(), excel)){
//            throw new SkipException("Skipping the test "+result.getName().toUpperCase()+" as the Run mode is NO");
//        }

    }

    public void onTestSuccess(ITestResult result){

        test.log(LogStatus.PASS, result.getName().toUpperCase()+" PASS");
        rep.endTest(test);
        rep.flush();


    }

}
