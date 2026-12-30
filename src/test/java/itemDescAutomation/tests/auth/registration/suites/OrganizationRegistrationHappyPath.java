package itemDescAutomation.tests.auth.registration.suites;

import itemDescAutomation.base.BaseTest;
import itemDescAutomation.dataObject.registrationData.organization.OrganizationTestData;

import itemDescAutomation.pages.OrganizationRegistrationPage;
import itemDescAutomation.utils.AppRoutes;
import org.testng.Assert;
import org.testng.annotations.Test;

public class OrganizationRegistrationHappyPath extends BaseTest {


@Test
  public void registerOrganization(){
  OrganizationRegistrationPage organizationRegistrationPage =new OrganizationRegistrationPage(driver);

  Assert.assertEquals(organizationRegistrationPage.getTitle(),"ორგანიზაციის რეგისტრაცია");

  OrganizationTestData.OrganizationData organization =
          OrganizationTestData.generateOrganizationData();

  organizationRegistrationPage.submitOrganization(organization);

  Assert.assertEquals(driver.getCurrentUrl(), AppRoutes.register);
  Assert.assertEquals(organizationRegistrationPage.getTitle(),"ადმინისტრატორის ანგარიში");

}
}
