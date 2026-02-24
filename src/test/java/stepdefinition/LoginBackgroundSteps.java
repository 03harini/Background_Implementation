package stepdefinition;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
 
import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
 
public class LoginBackgroundSteps {
 
    private WebDriver driver;
 
    @Given("user opens Chrome browser")
    public void user_opens_chrome_browser() {
        // If you're on Selenium 4.6+ it will use Selenium Manager to resolve ChromeDriver.
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }
 
    @Given("user is on The Internet login page")
    public void user_is_on_the_internet_login_page() {
        driver.get("https://the-internet.herokuapp.com/login");
    }
 
    @When("user enters username {string} and password {string}")
    public void user_enters_username_and_password(String username, String password) {
        driver.findElement(By.id("username")).clear();
        driver.findElement(By.id("username")).sendKeys(username);
 
        driver.findElement(By.id("password")).clear();
        driver.findElement(By.id("password")).sendKeys(password);
    }
 
    @When("user clicks login button")
    public void user_clicks_login_button() {
        driver.findElement(By.cssSelector("button[type='submit']")).click();
    }
 
    @Then("success message should be displayed")
    public void success_message_should_be_displayed() {
        WebElement flashmsg = driver.findElement(By.id("flash"));
        String msg = flashmsg.getText().trim();
        // The site adds extra characters like "×" and newline. Check substring instead of exact match.
        Assert.assertTrue(msg.contains("You logged into a secure area!"),
                "Expected success message, but was: " + msg);
    }
 
    @Then("error message should be displayed")
    public void error_message_should_be_displayed() {
        WebElement flashmsg = driver.findElement(By.id("flash"));
        String msg = flashmsg.getText().trim();
        Assert.assertTrue(msg.contains("Your password is invalid!"),
                "Expected error message, but was: " + msg);
    }
 
    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
 