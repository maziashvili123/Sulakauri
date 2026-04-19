package org.example.login;

import Pages.LoginAndAddProductsPage;
import Pages.PoemPage;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

public class LoginAndAddProductsTest extends BaseTest{


    @Test
    public void addItemsTest(@Optional("marimazia@gmail.com") String email, @Optional("marikuna1321")String password){
        LoginAndAddProductsPage loginAndAddProductsPage = new LoginAndAddProductsPage(driver);
        PoemPage poemPage = new PoemPage(driver);


        //login
        loginAndAddProductsPage.login(email, password);

        //check title text
        assertString(loginAndAddProductsPage.getMyAccountText(), "ჩემი ანგარიში");

        //refresh page
        loginAndAddProductsPage.refreshPage();

        //click catalogue and poems
        loginAndAddProductsPage.clickCatalogueAndPoems();

        assertString(poemPage.getCurrentUrl(),"https://sulakauri.ge/product-category/tsignebi/genre-poema/");

    }

}
