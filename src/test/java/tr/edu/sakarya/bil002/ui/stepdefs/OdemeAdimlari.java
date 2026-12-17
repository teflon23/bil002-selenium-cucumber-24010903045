package tr.edu.sakarya.bil002.ui.stepdefs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

import io.cucumber.java.tr.Eğerki;
import io.cucumber.java.tr.Ozaman;
import io.cucumber.java.tr.Ve;

import tr.edu.sakarya.bil002.ui.pages.CartPage;
import tr.edu.sakarya.bil002.ui.pages.CheckoutPage;

/** Ödeme (checkout) akışı adımları (03_checkout_e2e.feature). */
public class OdemeAdimlari {

    /** Tutarların kuruş düzeyinde karşılaştırılması için tolerans. */
    private static final double CENT = 0.001;
    private static final int PERCENT = 100;

    private final TestContext context;

    public OdemeAdimlari(TestContext context) {
        this.context = context;
    }

    @Eğerki("ödeme işlemine geçersem")
    public void odemeIslemineGecersem() {
        context.inventoryPage().header().openCart().waitUntilLoaded().checkout();
    }

    @Ve("teslimat bilgilerini {string}, {string}, {string} olarak girersem")
    public void teslimatBilgileriniGirersem(String firstName, String lastName, String postalCode) {
        context.checkoutPage().submitInformation(firstName, lastName, postalCode);
    }

    @Eğerki("bilgi adımında iptal edersem")
    public void bilgiAdimindaIptalEdersem() {
        context.checkoutPage().cancelInformationStep();
    }

    @Eğerki("siparişi tamamlarsam")
    public void siparisiTamamlarsam() {
        context.checkoutPage().finish();
    }

    @Ozaman("sipariş özetinde sepetteki ürünler bulunmalı")
    public void siparisOzetindeUrunlerBulunmali() {
        CheckoutPage checkout = context.checkoutPage();
        checkout.waitForOverviewStep();
        assertEquals(new ArrayList<>(context.cartPrices().keySet()), checkout.overviewItemNames());
    }

    @Ve("ara toplam ürün fiyatlarının toplamına eşit olmalı")
    public void araToplamDogruOlmali() {
        assertEquals(context.expectedItemTotal(), context.checkoutPage().itemTotal(), CENT);
    }

    @Ve("vergi ara toplamın yüzde {int} oranında hesaplanmalı")
    public void vergiDogruHesaplanmali(int ratePercent) {
        CheckoutPage checkout = context.checkoutPage();
        double expectedTax = BigDecimal.valueOf(checkout.itemTotal())
                .multiply(BigDecimal.valueOf(ratePercent))
                .divide(BigDecimal.valueOf(PERCENT), 2, RoundingMode.HALF_UP)
                .doubleValue();
        assertEquals(expectedTax, checkout.tax(), CENT);
    }

    @Ve("genel toplam ara toplam ile verginin toplamına eşit olmalı")
    public void genelToplamDogruOlmali() {
        CheckoutPage checkout = context.checkoutPage();
        assertEquals(checkout.itemTotal() + checkout.tax(), checkout.total(), CENT);
    }

    @Ozaman("{string} onay mesajını görmeliyim")
    public void onayMesajiniGormeliyim(String expectedHeader) {
        assertEquals(expectedHeader, context.checkoutPage().confirmationHeader());
    }

    @Ozaman("ödeme formu {string} hata mesajını göstermeli")
    public void odemeFormuHataGostermeli(String expectedMessage) {
        assertEquals(expectedMessage, context.checkoutPage().errorMessage());
    }

    @Ve("bilgi adımında kalmalıyım")
    public void bilgiAdimindaKalmaliyim() {
        assertTrue(context.checkoutPage().isOnInformationStep(), "URL: " + context.checkoutPage().currentUrl());
    }

    @Ozaman("sepet sayfasına geri dönmeliyim ve sepetteki ürünler korunmalı")
    public void sepeteGeriDonmeliyim() {
        CartPage cart = context.cartPage().waitUntilLoaded();
        List<String> expected = new ArrayList<>(context.cartPrices().keySet());
        assertEquals(expected, cart.itemNames());
    }

    @Ve("ana sayfaya döndüğümde sepet boşalmış olmalı")
    public void anaSayfadaSepetBos() {
        var inventory = context.checkoutPage().backHome();
        assertEquals(0, inventory.header().cartBadgeCount());
    }
}
