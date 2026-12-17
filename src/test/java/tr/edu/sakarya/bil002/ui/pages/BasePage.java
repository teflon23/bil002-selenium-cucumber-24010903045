package tr.edu.sakarya.bil002.ui.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import tr.edu.sakarya.bil002.ui.config.TestConfig;

/**
 * Tüm Page Object sınıflarının ortak tabanı.
 *
 * <p>Element etkileşimleri yalnızca açık bekleme ({@link WebDriverWait} + {@link ExpectedConditions})
 * üzerinden yapılır. Projede hiçbir yerde {@code Thread.sleep} kullanılmaz.</p>
 */
public abstract class BasePage {

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, TestConfig.timeout());
    }

    protected void open(String path) {
        driver.get(TestConfig.baseUrl() + path);
    }

    protected WebElement visible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected List<WebElement> allVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
    }

    protected void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    protected void click(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }

    protected void type(By locator, String text) {
        WebElement field = visible(locator);
        field.clear();
        if (text != null && !text.isEmpty()) {
            field.sendKeys(text);
        }
    }

    protected String textOf(By locator) {
        return visible(locator).getText().trim();
    }

    /** Öğe sayfada görünür mü? Beklemeden, anlık kontrol eder (yokluk doğrulaması için). */
    protected boolean isDisplayedNow(By locator) {
        List<WebElement> found = driver.findElements(locator);
        return !found.isEmpty() && found.get(0).isDisplayed();
    }

    protected void waitUntilGone(By locator) {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    protected void waitForUrlContaining(String fragment) {
        wait.until(ExpectedConditions.urlContains(fragment));
    }

    public String currentUrl() {
        return driver.getCurrentUrl();
    }

    /** Fiyat metnini ("$29.99", "Total: $32.39") sayıya çevirir. */
    protected static double parsePrice(String text) {
        String digits = text.substring(text.indexOf('$') + 1).trim();
        return Double.parseDouble(digits);
    }
}
