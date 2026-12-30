package itemDescAutomation.base;
import itemDescAutomation.utils.AppRoutes;
import itemDescAutomation.utils.ConfigReader;
import itemDescAutomation.utils.DriverManager;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
  public static WebDriver driver;


  @BeforeMethod
  public void setUp() {
    driver = DriverManager.getDriver();
    driver.manage().window().setSize(
            new Dimension(
                    ConfigReader.getInt("window.width"),
                    ConfigReader.getInt("window.height")
            )
    );
    driver.get(AppRoutes.home);
  }

  @AfterMethod
  public void tearDown() {
    DriverManager.quitDriver();
  }
}
