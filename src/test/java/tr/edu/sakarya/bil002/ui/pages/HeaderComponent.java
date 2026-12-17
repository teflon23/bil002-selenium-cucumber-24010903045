package tr.edu.sakarya.bil002.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Giriş sonrası tüm sayfalarda bulunan üst çubuk: sepet simgesi, sepet rozeti ve yan menü.
 */
public class HeaderComponent extends BasePage {

    private static final By CART_LINK = By.cssSelector("[data-test='shopping-cart-link']");
    private static final By CART_BADGE = By.cssSelector("[data-test='shopping-cart-badge']");
    private static final By MENU_BUTTON = By.id("react-burger-menu-btn");
    private static final By LOGOUT_LINK = By.cssSelector("[data-test='logout-sidebar-link']");

    public HeaderComponent(WebDriver driver) {
        super(driver);
    }

    /** Sepet rozetindeki sayı; rozet yoksa (sepet boş) 0 döner. */
    public int cartBadgeCount() {
        if (!isDisplayedNow(CART_BADGE)) {
            return 0;
        }
        return Integer.parseInt(textOf(CART_BADGE));
    }

    public void waitForCartBadgeCount(int expected) {
        if (expected == 0) {
            waitUntilGone(CART_BADGE);
        } else {
            wait.until(d -> cartBadgeCount() == expected);
        }
    }

    public CartPage openCart() {
        click(CART_LINK);
        return new CartPage(driver);
    }

    public LoginPage logout() {
        click(MENU_BUTTON);
        click(LOGOUT_LINK);
        return new LoginPage(driver);
    }
}
