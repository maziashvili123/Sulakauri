package org.example.login;

import Pages.LoginPage;
import org.testng.annotations.Test;

public class InccorectValidationTest extends  BaseTest {
    @Test
    public void inccorectValidationTest() {
        LoginPage loginPage = new LoginPage(driver);

        // login with inccorect data
        loginPage.login("", "");

        assertString(loginPage.getAuthErrorMassage(), "თქვენ მიერ მითითებული ინფორმაცია არასწორია.");
    }
}