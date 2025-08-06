package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    WebDriver driver;

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    By emailField = By.id("email");
    By passwordField = By.id("password");
    By loginButton = By.cssSelector("button[type='submit']");
    By passwordToggle = By.cssSelector("img.passowrd-visible");
    By errorMessage = By.cssSelector("p.error"); 
    By subTitle = By.cssSelector("p.sub-title");

    // Actions
    public void enterEmail(String email) {
        driver.findElement(emailField).sendKeys(email);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    public void clickLogin() {
        driver.findElement(loginButton).click();
    }

    public boolean isLoginButtonEnabled() {
        return driver.findElement(loginButton).isEnabled();
    }

    public void togglePasswordVisibility() {
        driver.findElement(passwordToggle).click();
    }

    public String getErrorMessage() {
        return driver.findElement(errorMessage).getText();
    }

    public String getSubTitleText() {
        return driver.findElement(subTitle).getText();
    }
}
