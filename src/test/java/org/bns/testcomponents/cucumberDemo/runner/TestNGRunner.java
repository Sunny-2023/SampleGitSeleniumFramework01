package org.bns.testcomponents.cucumberDemo.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "src/test/resources",glue = "",monochrome = true,plugin = {"html:target/cucumber.html"},tags = "@ErrorValidation")
public class TestNGRunner extends AbstractTestNGCucumberTests {
}
