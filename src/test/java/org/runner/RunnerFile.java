package org.runner;


import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.AbstractTestNGCucumberTests;


@CucumberOptions(features="src/test/resources/FeatureFiles/adactinfeature.feature",
                  dryRun=false,
                  glue={"org.stepdefine","org.hooks"},
                  monochrome=true,
                  tags= "@smoke",
                  plugin = {"pretty","html:target/cucumber-reports.html" }
)

public class RunnerFile extends AbstractTestNGCucumberTests {
	
}
