package RunnerFile;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = {"src/test/java/Feature/LoginOutline.feature"},
        dryRun = false,
        glue = "Steps",
        snippets = CucumberOptions.SnippetType.CAMELCASE,
        plugin = {"pretty", "html:reports.html" , "json:resources/reports/reports.json" , "junit:resources/reports/reports.xml"}
)
public class Runner extends AbstractTestNGCucumberTests {

}
