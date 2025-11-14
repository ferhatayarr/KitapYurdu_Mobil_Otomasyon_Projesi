package com.testinium.And.PageSteps.KitapYurduFallowAuthor;

import com.testinium.And.PageSteps.LandingPageSteps;
import com.testinium.And.Pages.KitapYurduFallowAuthor.KitapYurduFallowAuthorPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class KitapYurduFallowAuthorSteps {
    private static final Logger log = LoggerFactory.getLogger(LandingPageSteps.class);
    private KitapYurduFallowAuthorPage kitapYurduFallowAuthorPage = new KitapYurduFallowAuthorPage();


    @Given("Kitap seçilir")
    public void clickButtonBook(){
        kitapYurduFallowAuthorPage.clickButtonBook();
    }

    @And("Yazar avatarına tıklanır")
    public void clickButtonAuthor(){
        kitapYurduFallowAuthorPage.clickButtonAuthor();
    }

    @And("Takip Et butonuna tıklanır")
    public void clickButtonFallow(){
        kitapYurduFallowAuthorPage.clickButtonFallow();
    }

    @And("Giriş Yap veya Üye ol butonuna tıklanır")
    public void clickButtonLoginRegister(){
        kitapYurduFallowAuthorPage.clickButtonLoginRegister();
    }

    @And("Yazar Takip Ekranında Email Girilir")
    public void inputEmail(){
        log.info("Email alanı giriliyor");
        kitapYurduFallowAuthorPage.inputEmail();
    }

    @And("Yazar Takip Ekranında Şifre Girilir")
    public void inputPassword(){
        log.info("Şifre alanı giriliyor");
        kitapYurduFallowAuthorPage.inputPassword();
    }

    @And("Yazar Takip Ekranında Giriş Yap butonuna tıklanır")
    public void clickButtonLogin(){
        log.info("Giriş Yap butonuna tıklanıyor");
        kitapYurduFallowAuthorPage.clickButtonLogin();
    }

    @Then("Takip edildiği doğrulanıyor")
    public void assertAuthorName(){
        kitapYurduFallowAuthorPage.assertAuthorName();
    }

}
