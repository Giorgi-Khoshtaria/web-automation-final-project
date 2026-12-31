package itemDescAutomation.tests.auth.registration.organization;

import itemDescAutomation.base.BaseTest;
import itemDescAutomation.dataObject.registrationData.organization.OrganizationTestData;
import itemDescAutomation.pages.OrganizationRegistrationPage;
import itemDescAutomation.utils.AppRoutes;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class OrganizationRegistrationNavigationTest extends BaseTest {

  private static OrganizationTestData.OrganizationData currentOrganizationData;

  @BeforeMethod
  public void redirectToRegisterPage() {
    driver.get(AppRoutes.register);
  }
  @BeforeMethod
  public static OrganizationTestData.OrganizationData getCurrentOrganization() {
    return currentOrganizationData = OrganizationTestData.generateOrganizationData();
  }


  @Test
  public void verifyOrganizationNavigation() {

    OrganizationRegistrationPage organizationRegistrationPage = new OrganizationRegistrationPage(driver);
    organizationRegistrationPage.submitOrganization(currentOrganizationData);

    organizationRegistrationPage.goBack();
    Assert.assertEquals(organizationRegistrationPage.getOrganizationFormData(), currentOrganizationData);

  }


}
