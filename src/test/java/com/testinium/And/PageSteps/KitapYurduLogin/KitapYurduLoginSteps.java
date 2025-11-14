package com.testinium.And.PageSteps.KitapYurduLogin;

import com.testinium.And.PageSteps.LandingPageSteps;
import com.testinium.And.Pages.KitapYurduLogin.KitapYurduLoginPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;

public class KitapYurduLoginSteps {
    private KitapYurduLoginPage kitapYurduLoginPage = new KitapYurduLoginPage();
    private static final Logger log = LoggerFactory.getLogger(LandingPageSteps.class);

    @Given("Giriş işlemi uygulanır")
    public void clickButtonMyAccount(){
        log.info("Giriş işlemi yapılıyor ve hesabım butonuna tıklanıyor");
        kitapYurduLoginPage.clickButtonMyAccount();
    }

    @And("Email Girilir")
    public void inputEmail(){
        log.info("Email alanı giriliyor");
        kitapYurduLoginPage.inputEmail();
    }

    @And("Şifre Girilir")
    public void inputPassword(){
        log.info("Şifre alanı giriliyor");
        kitapYurduLoginPage.inputPassword();
    }

    @And("Giriş Yap butonuna tıklanır")
    public void clickButtonLogin(){
        log.info("Giriş Yap butonuna tıklanıyor");
        kitapYurduLoginPage.clickButtonLogin();
    }

    @Then("Giriş yaptığı doğrulanır")
    public void assertUsername(){
        log.info("Email alanı giriliyor");
        kitapYurduLoginPage.assertUsername();
    }

}