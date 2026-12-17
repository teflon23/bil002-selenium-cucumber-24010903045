package tr.edu.sakarya.bil002.ui.driver;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import tr.edu.sakarya.bil002.ui.config.TestConfig;

/**
 * WebDriver yaşam döngüsünü yönetir.
 *
 * <p>Her iş parçacığı (thread) kendi tarayıcısını {@link ThreadLocal} içinde tutar; böylece
 * senaryolar paralel çalıştırılsa bile birbirinin tarayıcısına dokunmaz. Sürücü (chromedriver)
 * Selenium Manager tarafından otomatik indirilir.</p>
 */
public final class DriverFactory {

    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    private DriverFactory() {
    }

    /** Geçerli thread için yeni bir Chrome oturumu açar. */
    public static WebDriver start() {
        quit();
        WebDriver driver = new ChromeDriver(chromeOptions());
        DRIVER.set(driver);
        return driver;
    }

    /** Geçerli thread'in tarayıcısını döndürür; açılmamışsa hata verir. */
    public static WebDriver get() {
        WebDriver driver = DRIVER.get();
        if (driver == null) {
            throw new IllegalStateException("WebDriver başlatılmadı. Önce DriverFactory.start() çağrılmalı.");
        }
        return driver;
    }

    /** Geçerli thread için açık bir tarayıcı oturumu var mı? */
    public static boolean isStarted() {
        return DRIVER.get() != null;
    }

    /** Tarayıcıyı kapatır ve ThreadLocal kaydını temizler (bellek sızıntısını önler). */
    public static void quit() {
        WebDriver driver = DRIVER.get();
        if (driver != null) {
            try {
                driver.quit();
            } finally {
                DRIVER.remove();
            }
        }
    }

    static ChromeOptions chromeOptions() {
        ChromeOptions options = new ChromeOptions();
        if (TestConfig.headless()) {
            options.addArguments("--headless=new");
        }
        options.addArguments(
                "--window-size=1920,1080",
                "--no-sandbox",
                "--disable-dev-shm-usage",
                "--disable-notifications",
                "--disable-search-engine-choice-screen",
                "--disable-features=PasswordLeakDetection,PasswordCheck",
                "--incognito");

        // Chrome'un "Şifreniz veri ihlalinde bulundu" açılır penceresi SauceDemo'nun demo şifresinde
        // tıklamaları engelliyor; parola yöneticisi tamamen kapatılır.
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);
        options.setExperimentalOption("prefs", prefs);

        String binary = TestConfig.browserBinary();
        if (!binary.isBlank()) {
            options.setBinary(binary);
        }
        return options;
    }
}
