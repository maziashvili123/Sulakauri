package org.example.login;
import Pages.LoginPage;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ValidLoginTest extends BaseTest {

    private static final Logger log = LoggerFactory.getLogger(ValidLoginTest.class);

    @Test
    @Parameters({"email", "password"})
    public void LoginWithValidData(String email, String password) {
        LoginPage loginPage = new LoginPage(driver);


        //login
        loginPage.login(email, password);

        //check title text
        assertString(loginPage.getMyAccountText(), "ჩემი ანგარიში");

        //refresh page
        loginPage.refreshPage();
    }

}
