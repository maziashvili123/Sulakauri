package org.example.login;

import Pages.BasketPage;
import Pages.LoginAndAddProductsPage;

import Pages.PoemPage;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

public class PoemTest extends BaseTest{
    @Test

    public void addPoemItemsToBasket(@Optional("marimazia@gmail.com") String email, @Optional("marikuna1321")String password){
        LoginAndAddProductsPage loginAndAddProductsPage = new LoginAndAddProductsPage(driver);
        PoemPage poemPage = new PoemPage(driver);
        BasketPage basketPage = new BasketPage(driver);



        //login
        loginAndAddProductsPage.login(email, password);
        //refresh page
        loginAndAddProductsPage.refreshPage();

        //click catalogue and poems
        loginAndAddProductsPage.clickCatalogueAndPoems();

        //add first item
        poemPage.addFirstItem();

        //add second item
        poemPage.addSecondItem();

        //click basket and open it
        poemPage.openBasket();

        //check products name
        assertString(basketPage.getFirstItemNameFromBasket(),poemPage.getFirstItemName());
        assertString(basketPage.getSecondItemNameFromBasket(),poemPage.getSecondItemName());
    }

}
