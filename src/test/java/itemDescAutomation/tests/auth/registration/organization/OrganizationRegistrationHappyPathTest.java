package itemDescAutomation.tests.auth.registration.organization;

import itemDescAutomation.base.BaseTest;
import itemDescAutomation.dataObject.registrationData.organization.OrganizationTestData;

import itemDescAutomation.pages.OrganizationRegistrationPage;
import itemDescAutomation.utils.AppRoutes;
import itemDescAutomation.utils.Colors;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class OrganizationRegistrationHappyPathTest extends BaseTest {


  @BeforeMethod
  public void redirectToRegisterPage() {
    driver.get(AppRoutes.register);
  }

@Test
  public void registerOrganization(){
  OrganizationRegistrationPage organizationRegistrationPage =new OrganizationRegistrationPage(driver);

//  String expectedColor = Colors.darkBlue;
// Assert.assertEquals(organizationRegistrationPage.getProgressBackground(0), expectedColor);
  Assert.assertEquals(organizationRegistrationPage.getTitle(),"ორგანიზაციის რეგისტრაცია");

  OrganizationTestData.OrganizationData organization = OrganizationTestData.generateOrganizationData();
  organizationRegistrationPage.submitOrganization(organization);

  organizationRegistrationPage.waitForTitle("ადმინისტრატორის ანგარიში");
  
  Assert.assertEquals(driver.getCurrentUrl(), AppRoutes.register);
  Assert.assertEquals(organizationRegistrationPage.getTitle(),"ადმინისტრატორის ანგარიში");


//  Assert.assertEquals(organizationRegistrationPage.getProgressBackground(0), expectedColor);
//  Assert.assertEquals(organizationRegistrationPage.getProgressBackground(1), expectedColor);


}
}
