package com.vtiger.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(

        features = "src/test/resources/Features",
        glue = "com/vtiger/stepdefinations",
        dryRun = true,
        plugin = {
                "pretty",
                "html:target/cucumber-reports"
        },
        tags = "@Bulk"

)

public class TestRunner extends AbstractTestNGCucumberTests {
}
