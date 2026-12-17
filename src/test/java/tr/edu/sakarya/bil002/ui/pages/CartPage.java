package tr.edu.sakarya.bil002.ui.pages;

import java.util.List;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/** Sepet sayfası ({@code /cart.html}). */
public class CartPage extends BasePage {

    private static final String PATH = "/cart.html";

    private static final By TITLE = By.cssSelector("[data-test='title']");
    private static final By CART_ITEM = By.cssSelector("[data-test='inventory-item']");
    private static final By ITEM_NAME = By.cssSelector("[data-test='inventory-item-name']");
    private static final By ITEM_QUANTITY = By.cssSelector("[data-test='item-quantity']");
    private static final By REMOVE_BUTTON = By.cssSelector("button.cart_button");
    private static final By CHECKOUT_BUTTON = By.cssSelector("[data-test='checkout']");
    private static final By CONTINUE_SHOPPING = By.cssSelector("[data-test='continue-shopping']");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public CartPage waitUntilLoaded() {
        waitForUrlContaining(PATH);
        visible(TITLE);
        return this;
    }

    public String title() {
        return textOf(TITLE);
    }

    /** Sepetteki ürün adları; sepet boşsa boş liste döner. */
    public List<String> itemNames() {
        waitUntilLoaded();
        return driver.findElements(ITEM_NAME).stream().map(e -> e.getText().trim()).toList();
    }

    public int quantityOf(String productName) {
        return Integer.parseInt(cartRow(productName).findElement(ITEM_QUANTITY).getText().trim());
    }

    public void remove(String productName) {
        click(cartRow(productName).findElement(REMOVE_BUTTON));
        wait.until(d -> !itemNames().contains(productName));
    }

    public CheckoutPage checkout() {
        click(CHECKOUT_BUTTON);
        CheckoutPage checkout = new CheckoutPage(driver);
        checkout.waitForInformationStep();
        return checkout;
    }

    public InventoryPage continueShopping() {
        click(CONTINUE_SHOPPING);
        InventoryPage inventory = new InventoryPage(driver);
        inventory.waitUntilLoaded();
        return inventory;
    }

    private WebElement cartRow(String productName) {
        return allVisible(CART_ITEM).stream()
                .filter(row -> productName.equals(row.findElement(ITEM_NAME).getText().trim()))
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("Sepette ürün yok: " + productName));
    }
}
