package org.example.pages;

import org.example.core.Waits;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AccountsOverviewPage {

    private final WebDriver driver;
    private final Waits waits;

    // ParaBank shows “Accounts Overview” after login
    private final By heading = By.xpath("//*[normalize-space()='Accounts Overview']");
    // The accounts table is typically present on this page
    private final By accountsTable = By.id("accountTable");
    // Logout link indicates authenticated session
    private final By logoutLink = By.xpath("//a[normalize-space()='Log Out']");

    public AccountsOverviewPage(WebDriver driver) {
        this.driver = driver;
        this.waits = new Waits(driver);
    }

    public boolean isLoaded() {
        boolean headingOk = waits.visible(heading).isDisplayed();
        boolean tableOk = waits.visible(accountsTable).isDisplayed();
        boolean logoutOk = waits.visible(logoutLink).isDisplayed();
        return headingOk && tableOk && logoutOk;
    }

    public String currentUrl() {
        return driver.getCurrentUrl();
    }
}
