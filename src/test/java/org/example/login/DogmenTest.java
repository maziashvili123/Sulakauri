package org.example.login;

import Pages.BestSellerPage;
import Pages.DogmenPage;
import Pages.SearchPage;
import org.testng.annotations.Test;

public class DogmenTest extends BaseTest{


    @Test
    public void dogmenTest() {
        SearchPage searchPage = new SearchPage(driver);
        DogmenPage dogmenPage = new DogmenPage(driver);
        BestSellerPage bestSellerPage = new BestSellerPage(driver);


        searchPage.search("დოგმენი");

        dogmenPage.clickToBestsellerCehckBox();

        //check text on Bestseller page
        assertString(bestSellerPage.getFilterTextFromBestsellerPage(),"ფილტრის გაუქმება");
    }
}
