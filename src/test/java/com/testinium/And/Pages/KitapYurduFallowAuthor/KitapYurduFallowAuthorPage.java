package com.testinium.And.Pages.KitapYurduFallowAuthor;

import com.testinium.And.PageElement.*;
import com.testinium.And.PageSteps.LandingPageSteps;
import com.testinium.And.Pages.TestiniumMasterPage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;

public class KitapYurduFallowAuthorPage extends TestiniumMasterPage {
    private static final Logger log = LoggerFactory.getLogger(LandingPageSteps.class);

    private static TestiniumButton BTN_Book = new TestiniumButton(PageElementModel.selectorNames.XPATH,"(//android.widget.ImageView[@resource-id=\"com.mobisoft.kitapyurdu:id/imageViewProduct\"])[1]");
    private static TestiniumButton BTN_Avatar = new TestiniumButton(PageElementModel.selectorNames.ID,"com.mobisoft.kitapyurdu:id/imageViewAuthor");
    private static TestiniumButton BTN_Fallow = new TestiniumButton(PageElementModel.selectorNames.XPATH, "//android.widget.ImageView[@resource-id=\"com.mobisoft.kitapyurdu:id/imageViewAuthor\"]");
    private static TestiniumLabel LBL_AuthorName = new TestiniumLabel(PageElementModel.selectorNames.ID,"com.mobisoft.kitapyurdu:id/textViewAuthorFollow");
    private static TestiniumButton BTN_LoginRegister = new TestiniumButton(PageElementModel.selectorNames.XPATH,"//android.widget.RelativeLayout[@content-desc=\"Giriş Yap / Üye Ol\"]");
    private static TestiniumTextBox TXT_Email = new TestiniumTextBox(
            PageElementModel.selectorNames.XPATH,
            "(//android.widget.EditText[@resource-id=\"com.mobisoft.kitapyurdu:id/inputEditText\"])[1]");
    private static TestiniumTextBox TXT_Password = new TestiniumTextBox(
            PageElementModel.selectorNames.XPATH,"(//android.widget.EditText[@resource-id=\"com.mobisoft.kitapyurdu:id/inputEditText\"])[2]");
    private static TestiniumButton BTN_Login = new TestiniumButton(
            PageElementModel.selectorNames.ID,
            "com.mobisoft.kitapyurdu:id/btnLogin");

    public void clickButtonBook(){
        BTN_Book.click();
    }

    public void clickButtonAuthor(){
        BTN_Avatar.click();
    }

    public void clickButtonFallow(){
        TestiniumSwipe testiniumSwipe = new TestiniumSwipe(PageElementModel.selectorNames.ID, "com.mobisoft.kitapyurdu:id/productImageCanvas");
        testiniumSwipe.swipe("up");
        BTN_Fallow.click();
    }

    public void clickButtonLoginRegister(){
        BTN_LoginRegister.click();
    }

    public void inputEmail(){
        TXT_Email.type("ferhat.ayar28@gmail.com");
    }

    public void inputPassword(){
        TXT_Password.type("Fa639845");
    }

    public void clickButtonLogin(){
        BTN_Login.click();
    }

    public void assertAuthorName(){
        log.info("Takip et butonu texti alınıyor");
        String actualData = LBL_AuthorName.getElementText();
        log.info("Takip et butonu texti: " + actualData);
        String expectedData = "Takip Ediliyor";
        log.info("Takip et butonu beklenen text: " + expectedData + " gelen texti: " + actualData);
        Assert.assertEquals(expectedData,actualData);
    }


}
