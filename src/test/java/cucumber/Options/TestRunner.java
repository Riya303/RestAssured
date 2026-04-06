package cucumber.Options;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(features="/Users/riya.agarwal/dev/git/ig/RestAssuredFramework/src/test/java/features",
        plugin="json:target/jsonReports/cucumber-report.json",
        glue={"stepDefination"}, tags="@Oauth2.0")
public class TestRunner {
//tags= "@DeletePlace"
}
