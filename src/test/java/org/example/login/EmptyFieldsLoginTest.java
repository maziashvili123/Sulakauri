package org.example.login;

import Pages.LoginPage;
import org.testng.annotations.Test;

public class EmptyFieldsLoginTest extends BaseTest{

    @Test
    public void emptyLoginTest() {
        LoginPage loginPage = new LoginPage(driver);

        // login with empty fields
        loginPage.login("" , "");

        assertString(loginPage.getAuthErrorMassage(),"თქვენ მიერ მითითებული ინფორმაცია არასწორია");
    }
}
