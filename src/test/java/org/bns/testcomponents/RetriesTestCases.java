package org.bns.testcomponents;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetriesTestCases implements IRetryAnalyzer {
    int maxRetries =1;
    @Override
    public boolean retry(ITestResult iTestResult) {
        if(maxRetries >0){
            maxRetries--;
            return true;
        }
        return false;
    }
}
