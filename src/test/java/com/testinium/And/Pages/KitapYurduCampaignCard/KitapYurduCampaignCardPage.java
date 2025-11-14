package com.testinium.And.Pages.KitapYurduCampaignCard;

import com.testinium.And.PageElement.PageElementModel;
import com.testinium.And.PageElement.TestiniumButton;
import com.testinium.And.PageElement.TestiniumLabel;
import com.testinium.And.PageSteps.LandingPageSteps;
import com.testinium.And.Pages.TestiniumMasterPage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;

public class KitapYurduCampaignCardPage extends TestiniumMasterPage {
    private static final Logger log = LoggerFactory.getLogger(LandingPageSteps.class);

    private static TestiniumButton BTN_Campaign = new TestiniumButton(PageElementModel.selectorNames.ID,"com.mobisoft.kitapyurdu:id/navigation_campaigns");
    private static TestiniumButton BTN_CampaignCard = new TestiniumButton(
            PageElementModel.selectorNames.XPATH, "(//android.widget.RelativeLayout[@resource-id=\"com.mobisoft.kitapyurdu:id/containerView\"])[3]");
    private static TestiniumLabel LBL_CardName= new TestiniumLabel(
            PageElementModel.selectorNames.XPATH,"(//android.widget.TextView[@resource-id=\"com.mobisoft.kitapyurdu:id/textViewTitle\"])[13]");
    private static TestiniumLabel BTN_CardName = new TestiniumLabel(
            PageElementModel.selectorNames.XPATH, "(//android.widget.TextView[@resource-id=\"com.mobisoft.kitapyurdu:id/textViewTitle\"])[3]");

    public void clickButtonCampaign(){
        BTN_Campaign.click();
    }

    public void clickButtonCampaignCard(){
        BTN_CampaignCard.click();
    }

    public void assertCampaignName(){
        log.info("Kampanya Başlığı alınıyor");
        String actualData = LBL_CardName.getElementText();
        log.info("Kampanya Kartı text'i alınıyor: " + actualData);
        String expectedData = BTN_CardName.getElementText();
        log.info("Kampanya Kartı texti: " + expectedData + " Kampanya Başlığı: " + actualData);
        Assert.assertEquals(expectedData,actualData);
    }
}
