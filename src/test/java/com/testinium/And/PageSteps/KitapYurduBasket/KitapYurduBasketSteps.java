package com.testinium.And.PageSteps.KitapYurduBasket;

import com.testinium.And.Pages.KitapYurduBasket.KitapYurduBasketPage;
import com.testinium.And.Pages.LandingPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import org.openqa.selenium.Keys;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class KitapYurduBasketSteps {

    KitapYurduBasketPage kitapYurduBasketPage = new KitapYurduBasketPage();

    private static final Logger log = LoggerFactory.getLogger(LandingPage.class);


    @Given("Arama butonuna tıklanır")
    public void arama(){
    kitapYurduBasketPage.arama();
    }
    @And("Arama kısmına yazı yazılır")
    public void yaziYazma()  {kitapYurduBasketPage.clickSearchIcon();};

    @And("Giriş Yap veya Üye ol butonuna tıklanır")
    public void clickButtonLoginRegister(){
        kitapYurduBasketPage.clickButtonLoginRegister();
    }

    @And("Sepet Ekranında Email Girilir")
    public void inputEmail(){
        log.info("Email alanı giriliyor");
        kitapYurduBasketPage.inputEmail();
    }

    @And("Sepet Ekranında Şifre Girilir")
    public void inputPassword(){
        log.info("Şifre alanı giriliyor");
        kitapYurduBasketPage.inputPassword();
    }

    @And("Sepet Ekranında Giriş Yap butonuna tıklanır")
    public void clickButtonLogin(){
        log.info("Giriş Yap butonuna tıklanıyor");
        kitapYurduBasketPage.clickButtonLogin();
    }

    }






