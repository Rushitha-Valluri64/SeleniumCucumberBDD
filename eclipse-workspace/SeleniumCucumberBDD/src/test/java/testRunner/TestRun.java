package testRunner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		features=".//Features/",
		glue="stepDefinitions",
		dryRun=false
		,
		monochrome=true,
		//tags= {"@sanity,@regression"} either sanity or regression
		//tags= {"@sanity","@regression"} both sanity and regression
		tags= "@sanity"
		)
public class TestRun {

}
