package runner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"stepdefinitions", "hooks"},
        plugin = {
                "pretty",
                "html:target/cucumber-reports/cucumber.html",   // raport HTML frumos
                "json:target/cucumber-reports/cucumber.json"
        },
        monochrome = true,
        tags = "@login"   // rulează toate
)
public class TestRunner {
}