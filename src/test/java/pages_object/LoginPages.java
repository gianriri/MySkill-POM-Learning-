package pages_object;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPages {
    WebDriver driver;

    public LoginPages(WebDriver driver) {
        this.driver = driver;
    }

    //Locator dari login page
    By firstnameField = By.name("username");
    By lastnameField = By.name("password");

    //Metode click login page
    public void inputNameData(String firstname, String lastname) {
        driver.findElement(firstnameField).sendKeys(firstname);
        driver.findElement(lastnameField).sendKeys(lastname);
    }
}