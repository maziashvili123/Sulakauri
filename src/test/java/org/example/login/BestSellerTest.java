package org.example.login;

import Pages.BestSellerPage;
import Pages.DogmenPage;
import Pages.SearchPage;
import org.testng.annotations.Test;

public class BestSellerTest extends BaseTest {

        @Test
        public void addDogmenToBasket() {
            SearchPage searchPage = new SearchPage(driver);
            DogmenPage dogmenPage = new DogmenPage(driver);
            BestSellerPage bestSellerPage = new BestSellerPage(driver);
//        PoemPage poemPage = new PoemPage(driver);


            searchPage.search("დოგმენი");

            dogmenPage.clickToBestsellerCehckBox();

            bestSellerPage.addDogmenToBasket();
        }
    }
