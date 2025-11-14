Feature: Mobil Uygulama Test Senaryoları
  Background: Mobil uygulamada temel test senaryolarının çalışması

  @tag1 @tag2
  Scenario: Giriş Yapma Senaryosu
    Given Giriş işlemi uygulanır
    And Email Girilir
    And Şifre Girilir
    And Giriş Yap butonuna tıklanır
    Then Giriş yaptığı doğrulanır

  Scenario: Kampanya Kart Doğrulama Senaryosu
    Given Kampanyalar butonuna tıklanır
    And Kampanya kartı seçilir
    Then Doğru kampanya seçildiği kontrol edilir


  @tag1 @tag2
  Scenario: Temel kontrol senaryosu
    Given Login test case'i çalıştır
    And   Kullanıcı arama tuşuna basar
    And   Kullanıcı test değerini arama yapar

  @tag1 @tag2
  Scenario: Sepete ekleme senaryosu
    Given Arama butonuna tıklanır
    And Arama kısmına yazı yazılır
    And Giriş Yap veya Üye ol butonuna tıklanır
    And Sepet Ekranında Email Girilir
    And Sepet Ekranında Şifre Girilir
    And Sepet Ekranında Giriş Yap butonuna tıklanır

  Scenario: Yazar Takip Etme Senaryosu
    Given Kitap seçilir
    And Yazar avatarına tıklanır
    And Takip Et butonuna tıklanır
    And Giriş Yap veya Üye ol butonuna tıklanır
    And Yazar Takip Ekranında Email Girilir
    And Yazar Takip Ekranında Şifre Girilir
    And Yazar Takip Ekranında Giriş Yap butonuna tıklanır
    Then Takip edildiği doğrulanıyor
