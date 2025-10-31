package pages_object;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class registerPages_mismatchpass {
    WebDriver driver;

    public registerPages_mismatchpass(WebDriver driver){
        this.driver = driver;
    }

    //Locator dari register invalid password confirmation
    By invalidpassconf = By.id("repeatedPassword");

    public void inputwrongpassconf(String invalidpassword){
        driver.findElement(invalidpassconf).sendKeys(invalidpassword);
    }
}
