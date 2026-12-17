package tr.edu.sakarya.bil002.ui.config;

import java.time.Duration;

/**
 * Çalışma zamanı ayarlarını sistem özelliklerinden ({@code -Dkey=value}) okur.
 *
 * <ul>
 *   <li>{@code baseUrl}  — test edilen sitenin adresi (varsayılan: https://www.saucedemo.com)</li>
 *   <li>{@code headless} — tarayıcı arayüzsüz mü çalışsın (varsayılan: false; CI'da true)</li>
 *   <li>{@code timeout}  — açık bekleme süresi, saniye (varsayılan: 10)</li>
 *   <li>{@code browser.binary} — isteğe bağlı Chrome/Chromium çalıştırılabilir dosya yolu</li>
 * </ul>
 */
public final class TestConfig {

    private static final String DEFAULT_BASE_URL = "https://www.saucedemo.com";
    private static final long DEFAULT_TIMEOUT_SECONDS = 10;

    private TestConfig() {
    }

    public static String baseUrl() {
        String url = System.getProperty("baseUrl", DEFAULT_BASE_URL);
        if (url.isBlank()) {
            url = DEFAULT_BASE_URL;
        }
        return url.endsWith("/") ? url.substring(0, url.length() - 1) : url;
    }

    public static boolean headless() {
        return Boolean.parseBoolean(System.getProperty("headless", "false"));
    }

    public static Duration timeout() {
        String value = System.getProperty("timeout", "");
        long seconds = value.isBlank() ? DEFAULT_TIMEOUT_SECONDS : Long.parseLong(value.trim());
        return Duration.ofSeconds(seconds);
    }

    public static String browserBinary() {
        return System.getProperty("browser.binary", "");
    }
}
