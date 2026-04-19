package org.example.login;

import Pages.BasketPage;
import Pages.CheckOutPage;
import Pages.LoginAndAddProductsPage;
import Pages.PoemPage;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

public class CheckOutTest extends BaseTest{


    @Test
    public void checkOutTest(@Optional("marimazia@gmail.com") String email, @Optional("marikuna1321")String password){
        LoginAndAddProductsPage loginAndAddProductsPage = new LoginAndAddProductsPage(driver);
        loginAndAddProductsPage.clickCatalogueAndPoems();
        PoemPage poemPage = new PoemPage(driver);
        CheckOutPage checkOutPage = new CheckOutPage(driver);
        BasketPage basketPage = new BasketPage(driver);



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

        //order accept
        basketPage.orderAccept();

        //use discount
        checkOutPage.useDiscount();

    }
    }
