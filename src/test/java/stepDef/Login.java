package stepDef;

import config.env_target;
import pages_object.LoginPages;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages_object.registerPages;

import java.time.Duration;

public class Login extends env_target{
    @Given("User is on login page")
    public void userIsOnLoginPage() {
        System.setProperty("Webdriver.edge.driver", "src\\main\\resources\\msedgedriver.exe");
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get(Linkparabank);
        Duration duration = Duration.ofSeconds(10);
        WebDriverWait wait = new WebDriverWait(driver, duration);
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(text(), 'Experience the difference')]"))
        );
    }

    @When("User fill username and password")
    public void userFillUsernameAndPassword() {
        LoginPages inputName = new LoginPages(driver);

        inputName.inputNameData("John", "Demo");
    }

    @And("User click login button")
    public void userClickLoginButton() {
        driver.findElement(By.xpath("//*[@id='loginPanel']/form/div[3]/input")).click();
    }

    @Then("User verify login result")
    public void userVerifyLoginResult() {
        Duration duration = Duration.ofSeconds(10);
        WebDriverWait wait = new WebDriverWait(driver, duration);
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='showOverview']/h1"))
        );
        driver.quit();
    }
}
