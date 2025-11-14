package com.testinium.And.Pages.KitapYurduBasket;

import com.testinium.And.PageElement.PageElementModel;
import com.testinium.And.PageElement.TestiniumButton;
import com.testinium.And.PageElement.TestiniumTextBox;
import com.testinium.And.Pages.LandingPage;
import com.testinium.And.Pages.TestiniumMasterPage;
import com.testinium.And.Util.Driver.Driver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

import static org.testng.AssertJUnit.fail;

public class KitapYurduBasketPage extends TestiniumMasterPage {
    private static TestiniumButton BTN_Ara= new TestiniumButton(PageElementModel.selectorNames.ID,"com.mobisoft.kitapyurdu:id/navigation_search");
    private static TestiniumTextBox BTN_Write= new TestiniumTextBox(PageElementModel.selectorNames.ID,"com.mobisoft.kitapyurdu:id/searchEditText");
    private static final Logger log = LoggerFactory.getLogger(LandingPage.class);
    private static TestiniumButton BTN_Liste= new TestiniumButton(PageElementModel.selectorNames.XPATH,"//android.widget.TextView[@resource-id=\"com.mobisoft.kitapyurdu:id/list_content\" and @text=\"calikusu\"]");
    private static TestiniumButton BTN_Sepet= new TestiniumButton(PageElementModel.selectorNames.XPATH,"(//android.widget.LinearLayout[@resource-id=\"com.mobisoft.kitapyurdu:id/addToCartView\"])[1]");

    private static TestiniumButton BTN_LoginRegister = new TestiniumButton(PageElementModel.selectorNames.XPATH,"//android.widget.RelativeLayout[@content-desc=\"Giriş Yap / Üye Ol\"]");
    private static TestiniumTextBox TXT_Email = new TestiniumTextBox(
            PageElementModel.selectorNames.ID,
            "com.mobisoft.kitapyurdu:id/textview_mail");
    private static TestiniumTextBox TXT_Password = new TestiniumTextBox(
            PageElementModel.selectorNames.ID,"com.mobisoft.kitapyurdu:id/textview_password");
    private static TestiniumButton BTN_Login = new TestiniumButton(
            PageElementModel.selectorNames.ID,
            "com.mobisoft.kitapyurdu:id/loginButton");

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

    public void arama(){
        BTN_Ara.click();
    }

//
    /**
     * Clicks on search icon to open search functionality
     */
    public void clickSearchIcon() {
        log.info("Arama ikonu tıklanıyor...");
        try {
            BTN_Write.click();
            BTN_Write.type("Çalıkuşu");
            BTN_Liste.click();
            BTN_Sepet.click();
            log.info("Arama ikonu başarıyla tıklandı");
        } catch (Exception e) {
            log.error("Arama ikonu tıklanamadı: " + e.getMessage());
            fail("Arama ikonu tıklama işlemi başarısız");
        }
    }
}
