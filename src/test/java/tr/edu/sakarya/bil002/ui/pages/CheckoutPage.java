package tr.edu.sakarya.bil002.ui.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Ödeme akışının üç adımı: bilgi formu ({@code /checkout-step-one.html}), sipariş özeti
 * ({@code /checkout-step-two.html}) ve onay ({@code /checkout-complete.html}).
 */
public class CheckoutPage extends BasePage {

    private static final String STEP_ONE = "/checkout-step-one.html";
    private static final String STEP_TWO = "/checkout-step-two.html";
    private static final String COMPLETE = "/checkout-complete.html";

    private static final By FIRST_NAME = By.cssSelector("[data-test='firstName']");
    private static final By LAST_NAME = By.cssSelector("[data-test='lastName']");
    private static final By POSTAL_CODE = By.cssSelector("[data-test='postalCode']");
    private static final By CONTINUE = By.cssSelector("[data-test='continue']");
    private static final By CANCEL = By.cssSelector("[data-test='cancel']");
    private static final By ERROR_MESSAGE = By.cssSelector("[data-test='error']");

    private static final By SUMMARY_ITEM_NAME = By.cssSelector("[data-test='inventory-item-name']");
    private static final By SUBTOTAL = By.cssSelector("[data-test='subtotal-label']");
    private static final By TAX = By.cssSelector("[data-test='tax-label']");
    private static final By TOTAL = By.cssSelector("[data-test='total-label']");
    private static final By FINISH = By.cssSelector("[data-test='finish']");

    private static final By COMPLETE_HEADER = By.cssSelector("[data-test='complete-header']");
    private static final By BACK_HOME = By.cssSelector("[data-test='back-to-products']");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public void waitForInformationStep() {
        waitForUrlContaining(STEP_ONE);
        visible(FIRST_NAME);
    }

    /** Bilgi formunu doldurur ve "Continue" düğmesine basar. Boş değerler alanı boş bırakır. */
    public void submitInformation(String firstName, String lastName, String postalCode) {
        type(FIRST_NAME, firstName);
        type(LAST_NAME, lastName);
        type(POSTAL_CODE, postalCode);
        click(CONTINUE);
    }

    public void waitForOverviewStep() {
        waitForUrlContaining(STEP_TWO);
        visible(TOTAL);
    }

    public String errorMessage() {
        return textOf(ERROR_MESSAGE);
    }

    public CartPage cancelInformationStep() {
        click(CANCEL);
        return new CartPage(driver).waitUntilLoaded();
    }

    public List<String> overviewItemNames() {
        return allVisible(SUMMARY_ITEM_NAME).stream().map(e -> e.getText().trim()).toList();
    }

    public double itemTotal() {
        return parsePrice(textOf(SUBTOTAL));
    }

    public double tax() {
        return parsePrice(textOf(TAX));
    }

    public double total() {
        return parsePrice(textOf(TOTAL));
    }

    public void finish() {
        click(FINISH);
        waitForUrlContaining(COMPLETE);
    }

    public String confirmationHeader() {
        return textOf(COMPLETE_HEADER);
    }

    public InventoryPage backHome() {
        click(BACK_HOME);
        InventoryPage inventory = new InventoryPage(driver);
        inventory.waitUntilLoaded();
        return inventory;
    }

    public boolean isOnInformationStep() {
        return currentUrl().contains(STEP_ONE);
    }
}
