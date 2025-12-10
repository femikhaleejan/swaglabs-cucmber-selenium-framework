package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage{
WebDriver driver;
By usernameField=By.id("user-name");
By passwordField= By.id("password");
By loginButton= By.id("login-button");
By errorMessage= By.cssSelector("#login_button_container > div > form > div.error-message-container.error > h3");


    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterUsername(String username) {
        driver.findElement(usernameField).sendKeys(username);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    public void clickLogin() {
        driver.findElement(loginButton).click();
    }

    public boolean isOnProductsPage() {
        return driver.getCurrentUrl().contains("inventory.html");
    }

    public boolean isErrorDisplayed() {
        return driver.findElement(errorMessage).isDisplayed();
    }
    
}
