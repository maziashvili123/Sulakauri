package org.example.login;

import Pages.LoginPage;
import org.testng.annotations.Test;

public class InvalidLoginTest extends BaseTest {
    @Test
    public void LoginWithInvalidData() {
    LoginPage loginPage = new LoginPage(driver);

    // login with inccorect data
    loginPage.login("invalid@gmail.com" , "mariam123");

    assertString(loginPage.getAuthErrorMassage(),"თქვენ მიერ მითითებული ინფორმაცია არასწორია");
}
}
