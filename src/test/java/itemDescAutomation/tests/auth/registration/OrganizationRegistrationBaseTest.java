package itemDescAutomation.tests.auth.registration;

import itemDescAutomation.base.BaseTest;
import itemDescAutomation.tests.auth.registration.organization.suites.OrganizationRegistrationNavigation;
import itemDescAutomation.utils.AppRoutes;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class OrganizationRegistrationBaseTest extends BaseTest {

  @BeforeMethod
  public void redirectToRegisterPage() {
    driver.get(AppRoutes.register);
  }

  @Test
  public void organizationRegistrationHappyPath() {
  }
  @Test
 public void  OrganizationRegistrationNavigation(){

 }
}