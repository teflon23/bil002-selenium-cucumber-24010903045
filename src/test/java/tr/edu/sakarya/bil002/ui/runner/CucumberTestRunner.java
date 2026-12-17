package tr.edu.sakarya.bil002.ui.runner;

import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

/**
 * Cucumber senaryolarını JUnit 5 Platform üzerinden çalıştırır.
 *
 * <p>Feature dosyaları: {@code src/test/resources/features}. Rapor eklentileri
 * {@code src/test/resources/junit-platform.properties} içinde tanımlıdır. Belirli bir etiketi çalıştırmak
 * için: {@code mvn test -Dcucumber.filter.tags="@negatif"}.</p>
 */
@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "tr.edu.sakarya.bil002.ui.stepdefs")
public class CucumberTestRunner {
}
