package itemDescAutomation.tests.auth.registration.organization;

import itemDescAutomation.base.BaseTest;
import itemDescAutomation.dataObject.registrationData.RegistrationError;
import itemDescAutomation.dataObject.registrationData.builder.OrganizationTestDataBuilder;
import itemDescAutomation.dataObject.registrationData.organization.OrganizationField;
import itemDescAutomation.dataObject.registrationData.organization.OrganizationTestData;
import itemDescAutomation.dataObject.registrationData.organization.OrganizationValidationMassages;
import itemDescAutomation.pages.OrganizationRegistrationPage;
import itemDescAutomation.utils.AppRoutes;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class OrganizationRegistrationValidationsTest extends BaseTest {

  @BeforeMethod
  public void redirectToRegisterPage() {
    driver.get(AppRoutes.register);
  }



@Test
  public void companyNameIsEmpty(){
  OrganizationRegistrationPage organizationRegistrationPage =new OrganizationRegistrationPage(driver);
  OrganizationTestDataBuilder organizationTestData =new OrganizationTestDataBuilder();
   OrganizationTestData.OrganizationData generatedData = organizationTestData.generateOrganizationDataWithOverride(
           OrganizationField.ORGANIZATION_NAME,"");
   organizationRegistrationPage.submitOrganization(generatedData);

   Assert.assertEquals(OrganizationRegistrationPage.getErrorMessage(
           RegistrationError.ORGANIZATION_NAME),
           OrganizationValidationMassages.OrganizationTextInputs.nameRequired);

}



}
