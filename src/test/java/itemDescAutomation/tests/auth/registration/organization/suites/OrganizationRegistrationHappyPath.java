package itemDescAutomation.tests.auth.registration.organization.suites;

import itemDescAutomation.base.BaseTest;
import itemDescAutomation.dataObject.registrationData.organization.OrganizationTestData;

import itemDescAutomation.pages.OrganizationRegistrationPage;
import itemDescAutomation.utils.AppRoutes;
import itemDescAutomation.utils.Colors;
import org.testng.Assert;
import org.testng.annotations.Test;

public class OrganizationRegistrationHappyPath extends BaseTest {


@Test
  public void registerOrganization(){
  OrganizationRegistrationPage organizationRegistrationPage =new OrganizationRegistrationPage(driver);

  String expectedColor = Colors.darkBlue;
  Assert.assertEquals(organizationRegistrationPage.getProgressBackground(0), expectedColor);

  Assert.assertEquals(organizationRegistrationPage.getTitle(),"ორგანიზაციის რეგისტრაცია");

  OrganizationTestData.OrganizationData organization = OrganizationTestData.generateOrganizationData();

  organizationRegistrationPage.submitOrganization(organization);

  Assert.assertEquals(driver.getCurrentUrl(), AppRoutes.register);
  Assert.assertEquals(organizationRegistrationPage.getTitle(),"ადმინისტრატორის ანგარიში");
  Assert.assertEquals(organizationRegistrationPage.getProgressBackground(0), expectedColor);
  Assert.assertEquals(organizationRegistrationPage.getProgressBackground(1), expectedColor);


}
}
