package itemDescAutomation.base;

import itemDescAutomation.utils.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class BasePage {
  protected WebDriver driver;
  protected static WebDriverWait wait;


  protected BasePage(WebDriver driver) {
    this.driver = driver;
    int timeout = ConfigReader.getInt("timeout.seconds");
    this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
  }


  protected static WebElement visibilityOfElementLocated(By locator) {
    return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
  }

  protected WebElement clearField(By locator) {
    WebElement element = visibilityOfElementLocated(locator);
    element.clear();
    return element;
  }

  protected void sendKeys(By locator, String text) {
    clearField(locator).sendKeys(text);
  }

  protected void click(By locator) {
    wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
  }

  protected static String getText(By locator) {
    WebElement element = visibilityOfElementLocated(locator);
    return element.getText();
  }

  protected List<WebElement> getElements(By locator) {
    List<WebElement> elements = driver.findElements(locator);
    if (elements.isEmpty()) {
      throw new NoSuchElementException(
              "No elements found: " + locator
      );
    }
    return elements;
  }

  protected void selectOption(By locator, String value) {
    click(locator);
    By option = By.xpath("//*[@role='option']//span[normalize-space()='" + value + "']");
    wait.until(ExpectedConditions.elementToBeClickable(option)).click();
  }

  protected String getAttribute(By locator,String attribute){
    return driver.findElement(locator).getAttribute(attribute);
  }
  
  protected void waitUntilTextIsPresent(By locator, String text){
    wait.until(ExpectedConditions.textToBe(locator,text));
  }

}
