package com.testinium.And.Pages.KitapYurduLogin;

import com.testinium.And.PageElement.PageElementModel;
import com.testinium.And.PageElement.TestiniumButton;
import com.testinium.And.PageElement.TestiniumLabel;
import com.testinium.And.PageElement.TestiniumTextBox;
import com.testinium.And.Pages.LandingPage;
import com.testinium.And.Pages.TestiniumMasterPage;
import org.assertj.core.api.Assertions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;

public class KitapYurduLoginPage extends TestiniumMasterPage{
    private static final Logger log = LoggerFactory.getLogger(LandingPage.class);

    private static TestiniumButton BTN_MyAccount = new TestiniumButton(
            PageElementModel.selectorNames.ID,
            "com.mobisoft.kitapyurdu:id/btn_ic_header_account");
    private static TestiniumTextBox TXT_Email = new TestiniumTextBox(
            PageElementModel.selectorNames.XPATH,
            "(//android.widget.EditText[@resource-id=\"com.mobisoft.kitapyurdu:id/inputEditText\"])[1]");
    private static TestiniumTextBox TXT_Password = new TestiniumTextBox(
            PageElementModel.selectorNames.XPATH,"(//android.widget.EditText[@resource-id=\"com.mobisoft.kitapyurdu:id/inputEditText\"])[2]");
    private static TestiniumButton BTN_Login = new TestiniumButton(
            PageElementModel.selectorNames.ID,
            "com.mobisoft.kitapyurdu:id/btnLogin");
    private static TestiniumLabel LBL_Username = new TestiniumLabel(
            PageElementModel.selectorNames.ID,"com.mobisoft.kitapyurdu:id/txt_username");

    public void clickButtonMyAccount(){
        BTN_MyAccount.click();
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

    public void assertUsername(){
        log.info("Giriş yapılan hesabın username'i alınıyor");
        String actualData = LBL_Username.getElementText();
        log.info("Giriş yapılan hesap username: " + actualData);
        String expectedData = "Ferhat Ayar";
        log.info("Beklenen username: " + expectedData + " ve giriş yapılan username: " + actualData+ " karşılaştırılıyor");
        Assert.assertEquals(expectedData,actualData);
    }

}


