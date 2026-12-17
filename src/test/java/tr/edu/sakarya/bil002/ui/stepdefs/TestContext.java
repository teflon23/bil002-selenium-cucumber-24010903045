package tr.edu.sakarya.bil002.ui.stepdefs;

import java.util.LinkedHashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;

import tr.edu.sakarya.bil002.ui.driver.DriverFactory;
import tr.edu.sakarya.bil002.ui.pages.CartPage;
import tr.edu.sakarya.bil002.ui.pages.CheckoutPage;
import tr.edu.sakarya.bil002.ui.pages.InventoryPage;
import tr.edu.sakarya.bil002.ui.pages.LoginPage;

/**
 * Bir senaryo boyunca adım sınıfları arasında paylaşılan durum.
 *
 * <p>PicoContainer her senaryo için yeni bir örnek oluşturup tüm adım sınıflarına enjekte eder;
 * senaryolar birbirinin verisini görmez. Page nesneleri tembel (lazy) oluşturulur, çünkü tarayıcı
 * {@code @Before} kancasında açılır.</p>
 */
public class TestContext {

    /** SauceDemo'nun giriş sayfasında herkese açık olarak verdiği demo şifresi. */
    public static final String DEMO_PASSWORD = "secret_sauce";

    private final Map<String, Double> cartPrices = new LinkedHashMap<>();

    public WebDriver driver() {
        return DriverFactory.get();
    }

    public LoginPage loginPage() {
        return new LoginPage(driver());
    }

    public InventoryPage inventoryPage() {
        return new InventoryPage(driver());
    }

    public CartPage cartPage() {
        return new CartPage(driver());
    }

    public CheckoutPage checkoutPage() {
        return new CheckoutPage(driver());
    }

    /** Envanterde görülen fiyatı, sonraki sayfalardaki tutarlarla karşılaştırmak için saklar. */
    public void rememberCartItem(String productName, double price) {
        cartPrices.put(productName, price);
    }

    public void forgetCartItem(String productName) {
        cartPrices.remove(productName);
    }

    public Map<String, Double> cartPrices() {
        return cartPrices;
    }

    public double expectedItemTotal() {
        return cartPrices.values().stream().mapToDouble(Double::doubleValue).sum();
    }
}
