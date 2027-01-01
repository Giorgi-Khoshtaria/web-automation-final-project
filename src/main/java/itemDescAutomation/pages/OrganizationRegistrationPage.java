package itemDescAutomation.pages;

import itemDescAutomation.base.BasePage;
import itemDescAutomation.base.OrganizationBasePage;
import itemDescAutomation.dataObject.registrationData.organization.OrganizationTestData;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OrganizationRegistrationPage extends OrganizationBasePage {
  private final By
          organizationNameField = By.cssSelector("[data-testid='organization-name']"),
          organizationIdentificationCodeField = By.cssSelector("[data-testid='organization-identification-code']"),
          organizationTypeField = By.cssSelector("[data-testid='organization-type']"),
          taxpayerTypeDropdown = By.cssSelector("[data-testid='organization-taxpayer-type']"),
          municipalityDropdown = By.cssSelector("[data-testid='organization-municipality']"),
          organizationEmailField = By.cssSelector("[data-testid='organization-email']"),
          organizationPhoneField = By.cssSelector("[data-testid='organization-phone-number']"),
          organizationNextButton = By.cssSelector("[data-testid='organization-submit']"),

          progressbar = By.className("StepProgress-module-scss-module__dmdqPq__bar"),
          goBack = By.cssSelector("[data-testid='admin-back']"),

  // Organization step
  organizationNameError = By.cssSelector("[data-testid='organization-name-error']"),
  organizationIdentificationCodeError = By.cssSelector("[data-testid='organization-identification-code-error']"),
  organizationTypeError = By.cssSelector("[data-testid='organization-type-error']"),
  organizationTaxpayerTypeError = By.cssSelector("[data-testid='organization-taxpayer-type-error']"),
  organizationMunicipalityError = By.cssSelector("[data-testid='organization-municipality-error']"),
  organizationEmailError = By.cssSelector("[data-testid='organization-email-error']"),
  organizationPhonePrefixError = By.cssSelector("[data-testid='organization-phone-prefix-error']"),
  organizationPhoneNumberError = By.cssSelector("[data-testid='organization-phone-number-error']"),
  organizationFormError = By.cssSelector("[data-testid='organization-form-error']"),

  // Admin step
  adminFirstNameError = By.cssSelector("[data-testid='admin-first-name-error']"),
  adminLastNameError = By.cssSelector("[data-testid='admin-last-name-error']"),
  adminPersonalIdError = By.cssSelector("[data-testid='admin-personal-id-error']"),
  adminGenderError = By.cssSelector("[data-testid='admin-gender-error']"),
  adminEmailError = By.cssSelector("[data-testid='admin-email-error']"),
  adminPhonePrefixError = By.cssSelector("[data-testid='admin-phone-prefix-error']"),
  adminPhoneNumberError = By.cssSelector("[data-testid='admin-phone-number-error']"),
  adminPasswordError = By.cssSelector("[data-testid='admin-password-error']"),
  adminPasswordConfirmError = By.cssSelector("[data-testid='admin-password-confirm-error']"),
  adminFormError = By.cssSelector("[data-testid='admin-form-error']"),

  // Code step
  registrationCodeError = By.cssSelector("[data-testid='registration-code-error']");



  public OrganizationRegistrationPage(WebDriver driver) {
    super(driver);
  }



  public String getProgressBackground(int index){
    return  getElements(progressbar).get(index).getCssValue("background");
  }
  public void submitOrganization(OrganizationTestData.OrganizationData data){
    sendKeys(organizationNameField, data.organizationName());
    sendKeys(organizationIdentificationCodeField,data.identificationCode());
    selectOption(organizationTypeField,data.organizationType());
    selectOption(taxpayerTypeDropdown,data.taxpayerType());
    selectOption(municipalityDropdown,data.municipality());
    sendKeys(organizationEmailField,data.email());
    sendKeys(organizationPhoneField,data.phone());

    click(organizationNextButton);

  }

  public void goBack(){
    click(goBack);
  }
  public OrganizationTestData.OrganizationData getOrganizationFormData(){
    return  new OrganizationTestData.OrganizationData(
            getAttribute(organizationNameField, "value"),
            getAttribute(organizationIdentificationCodeField, "value"),
            getAttribute(organizationTypeField, "value"),
            getAttribute(taxpayerTypeDropdown, "value"),
            getAttribute(municipalityDropdown, "value"),
            getAttribute(organizationEmailField, "value"),
            getAttribute(organizationPhoneField, "value")
    );
  }

}
