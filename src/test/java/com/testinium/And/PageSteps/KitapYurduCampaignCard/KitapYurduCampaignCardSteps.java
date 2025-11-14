package com.testinium.And.PageSteps.KitapYurduCampaignCard;

import com.testinium.And.PageSteps.LandingPageSteps;
import com.testinium.And.Pages.KitapYurduCampaignCard.KitapYurduCampaignCardPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;

public class KitapYurduCampaignCardSteps {
    private KitapYurduCampaignCardPage kitapYurduCampaignCardPage = new KitapYurduCampaignCardPage();
    private static final Logger log = LoggerFactory.getLogger(LandingPageSteps.class);

    @Given("Kampanyalar butonuna tıklanır")
    public void clickButtonCampaign(){
        kitapYurduCampaignCardPage.clickButtonCampaign();
    }

    @And("Kampanya kartı seçilir")
    public void clickButtonCampaignCard(){
        kitapYurduCampaignCardPage.clickButtonCampaignCard();
    }

    @Then("Doğru kampanya seçildiği kontrol edilir")
    public void assertCampaignName(){
        kitapYurduCampaignCardPage.assertCampaignName();
    }
}
