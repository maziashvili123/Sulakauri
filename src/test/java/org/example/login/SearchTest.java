package org.example.login;

import Pages.DogmenPage;
import Pages.SearchPage;
import org.testng.annotations.Test;

public class SearchTest extends BaseTest{
    @Test
    public void searchProducts() {
        SearchPage searchpage = new SearchPage(driver);
        DogmenPage dogmenPage = new DogmenPage(driver);

        searchpage.search("დოგმენი");

        //check search result
        assertString(dogmenPage.getSearchItemName(), "ძიების შედეგი: დოგმენი");

    }
}