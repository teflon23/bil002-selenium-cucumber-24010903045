package tr.edu.sakarya.bil002.ui.stepdefs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.cucumber.java.tr.Diyelimki;
import io.cucumber.java.tr.Eğerki;
import io.cucumber.java.tr.Ozaman;
import io.cucumber.java.tr.Ve;

import tr.edu.sakarya.bil002.ui.pages.LoginPage;

/** Giriş ve oturum adımları (01_authentication.feature). */
public class GirisAdimlari {

    private final TestContext context;

    public GirisAdimlari(TestContext context) {
        this.context = context;
    }

    @Diyelimki("giriş sayfasındayım")
    public void girisSayfasindayim() {
        context.loginPage().open();
    }

    @Diyelimki("{string} kullanıcısıyla oturum açmış durumdayım")
    public void oturumAcmisDurumdayim(String username) {
        context.loginPage().open().loginSuccessfully(username, TestContext.DEMO_PASSWORD);
    }

    @Eğerki("{string} kullanıcı adı ve {string} şifresiyle giriş yaparsam")
    public void girisYaparsam(String username, String password) {
        context.loginPage().loginAs(username, password);
    }

    @Eğerki("oturumu kapatırsam")
    public void oturumuKapatirsam() {
        context.inventoryPage().header().logout();
    }

    @Eğerki("oturum açmadan ürünler sayfasına doğrudan gitmeye çalışırsam")
    public void dogrudanGitmeyeCalisirsam() {
        context.inventoryPage().openDirectly();
    }

    @Ozaman("{string} başlıklı ürünler sayfasını görmeliyim")
    public void urunlerSayfasiniGormeliyim(String expectedTitle) {
        var inventory = context.inventoryPage();
        inventory.waitUntilLoaded();
        assertEquals(expectedTitle, inventory.title());
        assertTrue(inventory.currentUrl().endsWith("/inventory.html"), "URL: " + inventory.currentUrl());
    }

    @Ozaman("giriş hata mesajı {string} olmalı")
    public void girisHataMesajiOlmali(String expectedMessage) {
        assertEquals(expectedMessage, context.loginPage().errorMessage());
    }

    @Ozaman("giriş sayfasına yönlendirilmeliyim")
    public void girisSayfasinaYonlendirilmeliyim() {
        LoginPage login = context.loginPage();
        assertTrue(login.isLoaded(), "Giriş formu görünmüyor");
        assertFalse(login.currentUrl().contains("inventory"), "Hâlâ ürün sayfasındayım: " + login.currentUrl());
    }

    @Ve("ürünler sayfasına erişememeliyim")
    public void urunlerSayfasinaErisememeliyim() {
        assertFalse(context.loginPage().currentUrl().contains("/inventory.html"),
                "Oturumsuz kullanıcı ürün sayfasına erişti");
    }
}
