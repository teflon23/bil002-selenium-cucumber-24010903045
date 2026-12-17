package tr.edu.sakarya.bil002.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** SauceDemo giriş sayfası ({@code /}). */
public class LoginPage extends BasePage {

    private static final By USERNAME = By.cssSelector("[data-test='username']");
    private static final By PASSWORD = By.cssSelector("[data-test='password']");
    private static final By LOGIN_BUTTON = By.cssSelector("[data-test='login-button']");
    private static final By ERROR_MESSAGE = By.cssSelector("[data-test='error']");
    private static final By LOGIN_LOGO = By.className("login_logo");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage open() {
        open("/");
        visible(LOGIN_BUTTON);
        return this;
    }

    /** Kullanıcı adı ve şifreyi yazıp "Login" düğmesine basar. Boş değer alan boş bırakılır. */
    public void loginAs(String username, String password) {
        type(USERNAME, username);
        type(PASSWORD, password);
        click(LOGIN_BUTTON);
    }

    public InventoryPage loginSuccessfully(String username, String password) {
        loginAs(username, password);
        InventoryPage inventory = new InventoryPage(driver);
        inventory.waitUntilLoaded();
        return inventory;
    }

    public String errorMessage() {
        return textOf(ERROR_MESSAGE);
    }

    public boolean isLoaded() {
        return visible(LOGIN_LOGO).isDisplayed() && visible(LOGIN_BUTTON).isDisplayed();
    }
}
