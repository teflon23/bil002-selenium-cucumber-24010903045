package tr.edu.sakarya.bil002.ui.pages;

import java.util.List;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

/** Ürün listesi sayfası ({@code /inventory.html}). */
public class InventoryPage extends BasePage {

    private static final String PATH = "/inventory.html";

    private static final By TITLE = By.cssSelector("[data-test='title']");
    private static final By ITEM = By.cssSelector("[data-test='inventory-item']");
    private static final By ITEM_NAME = By.cssSelector("[data-test='inventory-item-name']");
    private static final By ITEM_PRICE = By.cssSelector("[data-test='inventory-item-price']");
    private static final By ITEM_BUTTON = By.cssSelector("button.btn_inventory");
    private static final By SORT_SELECT = By.cssSelector("[data-test='product-sort-container']");

    private final HeaderComponent header;

    public InventoryPage(WebDriver driver) {
        super(driver);
        this.header = new HeaderComponent(driver);
    }

    public HeaderComponent header() {
        return header;
    }

    /** Doğrudan URL ile sayfayı açmayı dener (oturum yoksa uygulama giriş sayfasına yönlendirir). */
    public void openDirectly() {
        open(PATH);
    }

    public void waitUntilLoaded() {
        waitForUrlContaining(PATH);
        visible(TITLE);
    }

    public String title() {
        return textOf(TITLE);
    }

    public int itemCount() {
        return allVisible(ITEM).size();
    }

    public List<String> itemNames() {
        return allVisible(ITEM_NAME).stream().map(e -> e.getText().trim()).toList();
    }

    public List<Double> itemPrices() {
        return allVisible(ITEM_PRICE).stream().map(e -> parsePrice(e.getText())).toList();
    }

    public double priceOf(String productName) {
        return parsePrice(itemCard(productName).findElement(ITEM_PRICE).getText());
    }

    /**
     * Sıralama seçeneğini görünen metniyle seçer
     * (ör. "Price (low to high)", "Name (Z to A)").
     */
    public void sortBy(String visibleOption) {
        new Select(visible(SORT_SELECT)).selectByVisibleText(visibleOption);
    }

    public void addToCart(String productName) {
        WebElement button = itemCard(productName).findElement(ITEM_BUTTON);
        click(button);
        wait.until(d -> "Remove".equals(itemCard(productName).findElement(ITEM_BUTTON).getText()));
    }

    public void removeFromCart(String productName) {
        WebElement button = itemCard(productName).findElement(ITEM_BUTTON);
        click(button);
        wait.until(d -> "Add to cart".equals(itemCard(productName).findElement(ITEM_BUTTON).getText()));
    }

    public String buttonTextOf(String productName) {
        return itemCard(productName).findElement(ITEM_BUTTON).getText().trim();
    }

    private WebElement itemCard(String productName) {
        return allVisible(ITEM).stream()
                .filter(card -> productName.equals(card.findElement(ITEM_NAME).getText().trim()))
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("Ürün bulunamadı: " + productName));
    }
}
