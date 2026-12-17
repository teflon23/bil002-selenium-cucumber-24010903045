package tr.edu.sakarya.bil002.ui.stepdefs;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import tr.edu.sakarya.bil002.ui.driver.DriverFactory;

/**
 * Senaryo yaşam döngüsü kancaları.
 *
 * <p>Her senaryo temiz (gizli pencere) bir tarayıcıda başlar; böylece sepet ve oturum gibi durumlar
 * senaryolar arasında taşınmaz. Başarısız senaryoda ekran görüntüsü hem Cucumber HTML raporuna
 * gömülür hem de {@code target/screenshots/} altına PNG olarak kaydedilir.</p>
 */
public class Hooks {

    private static final Path SCREENSHOT_DIR = Paths.get("target", "screenshots");

    @Before
    public void openBrowser() {
        DriverFactory.start();
    }

    @After
    public void closeBrowser(Scenario scenario) {
        try {
            // Tarayıcı hiç açılamadıysa asıl hatayı gizlememek için ekran görüntüsü denenmez.
            if (scenario.isFailed() && DriverFactory.isStarted()) {
                captureScreenshot(scenario);
            }
        } finally {
            DriverFactory.quit();
        }
    }

    private void captureScreenshot(Scenario scenario) {
        byte[] png = ((TakesScreenshot) DriverFactory.get()).getScreenshotAs(OutputType.BYTES);
        scenario.attach(png, "image/png", scenario.getName());
        try {
            Files.createDirectories(SCREENSHOT_DIR);
            String fileName = scenario.getName().replaceAll("[^\\p{L}\\p{N}_-]+", "_") + ".png";
            Files.write(SCREENSHOT_DIR.resolve(fileName), png);
        } catch (IOException e) {
            scenario.log("Ekran görüntüsü dosyaya yazılamadı: " + e.getMessage());
        }
    }
}
