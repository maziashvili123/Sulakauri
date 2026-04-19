package org.example.login;

import Pages.*;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

public class BasketTest extends BaseTest{

    @Test
    public void basketTest(@Optional("marimazia@gmail.com") String email, @Optional("marikuna1321")String password){
        LoginAndAddProductsPage loginAndAddProductsPage = new LoginAndAddProductsPage(driver);
        PoemPage poemPage = new PoemPage(driver);
        BasketPage basketPage = new BasketPage(driver);
        CheckOutPage checkOutPage = new CheckOutPage(driver);

        //login
        loginAndAddProductsPage.login(email, password);

        //refresh page
        loginAndAddProductsPage.refreshPage();

        //click catalogue and poems
        loginAndAddProductsPage.clickCatalogueAndPoems();

        //add products
        poemPage.addFirstItem();
        poemPage.addSecondItem();

        //open basket
        poemPage.openBasket();

        //add quantity
        basketPage.increaseNumberOfFirstItem();

        //delete item from basket
        basketPage.deleteSecondItem();

        //order accept
        basketPage.orderAccept();

        //check current url
        assertString(checkOutPage.getCurrentUrl(),"https://sulakauri.ge/checkout/");

    }
}
