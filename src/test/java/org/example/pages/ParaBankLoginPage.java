package org.example.pages;

import org.example.config.Config;
import org.example.core.Waits;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ParaBankLoginPage {

    private final WebDriver driver;
    private final Waits waits;

    private final By usernameInput = By.name("username");
    private final By passwordInput = By.name("password");
    private final By loginButton   = By.cssSelector("input[value='Log In']");
    private final By loginError    = By.cssSelector(".error");

    public ParaBankLoginPage(WebDriver driver) {
        this.driver = driver;
        this.waits = new Waits(driver);
    }

    public ParaBankLoginPage open() {
        driver.get(Config.baseUrl());
        // A simple “page loaded” signal: username field visible
        waits.visible(usernameInput);
        return this;
    }

    public AccountsOverviewPage login(String username, String password) {
        WebElement user = waits.clickable(usernameInput);
        user.clear();
        user.sendKeys(username);

        WebElement pass = waits.clickable(passwordInput);
        pass.clear();
        pass.sendKeys(password);

        waits.clickable(loginButton).click();
        return new AccountsOverviewPage(driver);
    }

    public boolean isLoginErrorVisible() {
        try {
            return waits.visible(loginError).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
