package RunnerFile;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = {"src/test/java/Feature/Login.feature"},
        dryRun = false,
        glue = "Steps",
        snippets = CucumberOptions.SnippetType.CAMELCASE
)
public class Runner extends AbstractTestNGCucumberTests {

}
