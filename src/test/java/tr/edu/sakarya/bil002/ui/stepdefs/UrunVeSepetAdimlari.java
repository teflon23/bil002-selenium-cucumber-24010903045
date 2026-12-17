package tr.edu.sakarya.bil002.ui.stepdefs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import io.cucumber.java.tr.Eğerki;
import io.cucumber.java.tr.Ozaman;
import io.cucumber.java.tr.Ve;

import tr.edu.sakarya.bil002.ui.pages.InventoryPage;

/** Ürün listeleme, sıralama ve sepet adımları (02_inventory_and_cart.feature). */
public class UrunVeSepetAdimlari {

    private final TestContext context;

    public UrunVeSepetAdimlari(TestContext context) {
        this.context = context;
    }

    @Eğerki("ürünleri {string} seçeneğine göre sıralarsam")
    public void urunleriSiralarsam(String option) {
        context.inventoryPage().sortBy(option);
    }

    @Eğerki("sepete şu ürünleri eklersem:")
    public void sepeteSuUrunleriEklersem(List<String> products) {
        products.forEach(this::addToCart);
    }

    @Ve("sepetimde şu ürünler var:")
    public void sepetimdeSuUrunlerVar(List<String> products) {
        sepeteSuUrunleriEklersem(products);
        context.inventoryPage().header().waitForCartBadgeCount(products.size());
    }

    @Eğerki("{string} ürününü sepete eklersem")
    public void urunuSepeteEklersem(String product) {
        addToCart(product);
    }

    @Eğerki("{string} ürününü ürünler sayfasında sepetten çıkarırsam")
    public void urunuUrunlerSayfasindaCikarirsam(String product) {
        context.inventoryPage().removeFromCart(product);
        context.forgetCartItem(product);
    }

    @Eğerki("sepete gidersem")
    public void sepeteGidersem() {
        context.inventoryPage().header().openCart().waitUntilLoaded();
    }

    @Eğerki("sepet sayfasında {string} ürününü çıkarırsam")
    public void sepetSayfasindaCikarirsam(String product) {
        context.cartPage().remove(product);
        context.forgetCartItem(product);
    }

    @Ozaman("envanterde {int} ürün listelenmeli")
    public void envanterdeUrunListelenmeli(int expectedCount) {
        assertEquals(expectedCount, context.inventoryPage().itemCount());
    }

    @Ve("tüm ürünlerin fiyatı sıfırdan büyük olmalı")
    public void tumUrunlerinFiyatiPozitif() {
        List<Double> prices = context.inventoryPage().itemPrices();
        assertTrue(prices.stream().allMatch(price -> price > 0), "Fiyatlar: " + prices);
    }

    @Ozaman("ilk ürün {string} olmalı")
    public void ilkUrunOlmali(String expectedFirst) {
        assertEquals(expectedFirst, context.inventoryPage().itemNames().get(0));
    }

    @Ve("ürünler {string} sırasında listelenmeli")
    public void urunlerSirasindaListelenmeli(String rule) {
        InventoryPage inventory = context.inventoryPage();
        switch (rule) {
            case "ada göre artan" -> assertSorted(inventory.itemNames(), Comparator.naturalOrder());
            case "ada göre azalan" -> assertSorted(inventory.itemNames(), Comparator.reverseOrder());
            case "fiyata göre artan" -> assertSorted(inventory.itemPrices(), Comparator.naturalOrder());
            case "fiyata göre azalan" -> assertSorted(inventory.itemPrices(), Comparator.reverseOrder());
            default -> throw new IllegalArgumentException("Bilinmeyen sıralama kuralı: " + rule);
        }
    }

    @Ozaman("sepet simgesi {int} ürün göstermeli")
    public void sepetSimgesiGostermeli(int expectedCount) {
        var header = context.inventoryPage().header();
        header.waitForCartBadgeCount(expectedCount);
        assertEquals(expectedCount, header.cartBadgeCount());
    }

    @Ve("sepette şu ürünler bulunmalı:")
    public void sepetteSuUrunlerBulunmali(List<String> expected) {
        var cart = context.inventoryPage().header().openCart();
        assertEquals(expected, cart.itemNames());
        expected.forEach(product -> assertEquals(1, cart.quantityOf(product), product + " adedi"));
    }

    @Ozaman("sepet boş olmalı")
    public void sepetBosOlmali() {
        var cart = context.cartPage();
        assertTrue(cart.itemNames().isEmpty(), "Sepette kalan ürünler: " + cart.itemNames());
        assertEquals(0, context.inventoryPage().header().cartBadgeCount());
    }

    @Ve("{string} ürününün düğmesi {string} olmalı")
    public void urununDugmesiOlmali(String product, String expectedText) {
        assertEquals(expectedText, context.inventoryPage().buttonTextOf(product));
    }

    private void addToCart(String product) {
        InventoryPage inventory = context.inventoryPage();
        context.rememberCartItem(product, inventory.priceOf(product));
        inventory.addToCart(product);
    }

    private static <T> void assertSorted(List<T> actual, Comparator<? super T> order) {
        List<T> expected = new ArrayList<>(actual);
        expected.sort(order);
        assertEquals(expected, actual, "Liste beklenen sırada değil");
    }
}
