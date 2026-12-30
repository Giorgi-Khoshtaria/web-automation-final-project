package itemDescAutomation.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.util.HashMap;

import java.util.Map;

public class DriverManager {

  private static WebDriver driver;


  public static WebDriver getDriver() {
    if (driver == null) {
      driver = createDriver();

    }

    return driver;
  }


  private static WebDriver createDriver() {
    String browser = ConfigReader.get("browser").toLowerCase();
    switch (browser) {
      case "chrome":
        return creteChrome();
      case "firefox":
        return createFirefox();
      default:
        throw new IllegalArgumentException("unknown browser" + browser);
    }
  }


  private static WebDriver createFirefox() {
    FirefoxOptions options = new FirefoxOptions();
    options.addPreference("signon.rememberSignons", false);
    return driver = new FirefoxDriver(options);
  }


  private static WebDriver creteChrome() {
    ChromeOptions options = new ChromeOptions();
    Map<String, Object> prefs = new HashMap<>();
    prefs.put("credentials_enable_service", false);
    prefs.put("profile.password_manager_enabled", false);
    prefs.put("profile.password_manager_leak_detection", false);
    options.setExperimentalOption("prefs", prefs);
    return driver = new ChromeDriver(options);
  }

  public static void quitDriver() {

    if (driver != null) {

      driver.quit();
      driver = null;
    }
  }
}
