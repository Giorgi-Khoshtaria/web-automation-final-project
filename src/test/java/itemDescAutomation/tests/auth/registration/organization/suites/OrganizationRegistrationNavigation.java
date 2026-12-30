package itemDescAutomation.tests.auth.registration.organization.suites;

import itemDescAutomation.base.BaseTest;
import itemDescAutomation.dataObject.registrationData.organization.OrganizationTestData;
import itemDescAutomation.pages.OrganizationRegistrationPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class OrganizationRegistrationNavigation extends BaseTest {

  private static OrganizationTestData.OrganizationData currentOrganizationData;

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
