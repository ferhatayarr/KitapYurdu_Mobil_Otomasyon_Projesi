package com.testinium.And.PageSteps.KitapYurduLogin;

import com.testinium.And.PageElement.PageElementModel;
import com.testinium.And.PageElement.TestiniumTextBox;
import com.testinium.And.Pages.KitapYurduLogin.KitapYurduSearchPage;
import com.testinium.And.Pages.LandingPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en_scouse.An;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class KitapYurduSearchSteps {
    private final KitapYurduSearchPage kitapYurduSearchPage = new KitapYurduSearchPage();
    private static final Logger log = LoggerFactory.getLogger(KitapYurduSearchPage.class);

    @Given("Kullanıcı arama tuşuna basar")
    public void clickSearch() {
        log.info("Kullanıcı arama işlemi yapıyor: ");
        kitapYurduSearchPage.clickSearch();
    }
    @And("Kullanıcı test değerini arama yapar")
    public void inputSearch() {
        log.info("Kullanıcı test değerini arama yapar: ");
        kitapYurduSearchPage.inputSearch();
    }


}
