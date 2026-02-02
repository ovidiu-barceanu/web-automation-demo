package org.example.tests;

import org.example.config.Config;
import org.example.core.BaseTest;
import org.example.pages.AccountsOverviewPage;
import org.example.pages.ParaBankLoginPage;
import org.testng.annotations.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.containsString;

public class ParaBankLoginTest extends BaseTest {

    @Test
    public void shouldLoginAndSeeAccountsOverview() {
        AccountsOverviewPage accounts = new ParaBankLoginPage(driver)
                .open()
                .login(Config.username(), Config.password());

        assertThat("Accounts Overview page should be loaded after login",
                accounts.isLoaded(), is(true));

        assertThat("URL should be within parabank app",
                accounts.currentUrl(), containsString("/parabank/"));
    }
}
