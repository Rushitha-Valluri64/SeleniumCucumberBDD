package testRunner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;


@RunWith(Cucumber.class)
@CucumberOptions(
        features = "Features/OrangeHrm.feature",
        glue = {"stepDefinitions"},
        dryRun=true
)
public class TestRunner {
}