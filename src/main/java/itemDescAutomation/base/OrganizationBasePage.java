package itemDescAutomation.base;

import itemDescAutomation.dataObject.registrationData.RegistrationError;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OrganizationBasePage extends  BasePage{
  private final By
          sectionTitle =  By.cssSelector("[data-testid='registration-step-title']");

  protected OrganizationBasePage(WebDriver driver) {
    super(driver);
  }

  public String getTitle() {
    return getText(sectionTitle);
  }

  public void waitForTitle(String title) {
    waitUntilTextIsPresent(sectionTitle, title);
  }


  public static String getErrorMessage(RegistrationError error) {
    return getText(error.getLocator());
  }
//  public String getProgressBackground(int index) {
//    return getElements(progressbar).get(index).getCssValue("background");
//  }
}
