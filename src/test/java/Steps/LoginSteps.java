package Steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

public class LoginSteps {

    WebDriver driver;


    @Given("User should navigate to the URL")
    public void userShouldNavigateToTheURL() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/locatorspractice/#");
    }

    @Given("User enters usernameleo and passwordrahulshettyacademy")
    public void userEntersUsernameleoAndPasswordrahulshettyacademy() {
       driver.findElement(By.xpath("//input[@id='inputUsername']")).sendKeys("Leo");
        driver.findElement(By.cssSelector("input[name='inputPassword']")).sendKeys("rahulshettyacademy");
    }

    @And("User check two checkboxes")
    public void userCheckTwoCheckboxes() {
       driver.findElement(By.id("chkboxOne")).click();
       driver.findElement(By.id("chkboxTwo")).click();
    }

    @And("User enters username{string} and password{string}")
    public void userEntersUsernameAndPassword(String username, String password) {
        driver.findElement(By.xpath("//input[@id='inputUsername']")).sendKeys(username);
        driver.findElement(By.cssSelector("input[name='inputPassword']")).sendKeys(password);
    }

    @When("user clicks sign in")
    public void userClicksSignIn() {
       driver.findElement(By.cssSelector(".signInBtn")).click();
    }


    @Then("Login successfull")
    public void loginSuccessfull() {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        String successmessage = driver.findElement(By.xpath("//p[contains(text(),'You are successfully logged in.')]")).getText();
        Assert.assertEquals(successmessage,"You are successfully logged in.");
        driver.quit();
    }


    @Then("Login failed")
    public void loginFailed() {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        String failedmessage = driver.findElement(By.xpath("//p[contains(text(),'* Incorrect username or password')]")).getText();
        Assert.assertEquals(failedmessage,"* Incorrect username or password");
        driver.quit();
    }

}
