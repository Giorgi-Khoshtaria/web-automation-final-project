package itemDescAutomation.pages;

import itemDescAutomation.base.BasePage;
import itemDescAutomation.dataObject.registrationData.organization.OrganizationTestData;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OrganizationRegistrationPage extends BasePage {
  private final By
          organizationNameField = By.cssSelector("[data-testid='organization-name']"),
          organizationIdentificationCodeField = By.cssSelector("[data-testid='organization-identification-code']"),
          organizationTypeField = By.cssSelector("[data-testid='organization-type']"),
          taxpayerTypeDropdown = By.cssSelector("[data-testid='organization-taxpayer-type']"),
          municipalityDropdown = By.cssSelector("[data-testid='organization-municipality']"),
          organizationEmailField = By.cssSelector("[data-testid='organization-email']"),
          organizationPhoneField = By.cssSelector("[data-testid='organization-phone-number']"),

          organizationNextButton = By.cssSelector("[data-testid='organization-submit']"),
          textInputError = By.cssSelector("input[aria-invalid='true']"),
          selectInputError = By.cssSelector("input[aria-invalid='true']"),

          sectionTitle =  By.cssSelector("[data-testid='registration-step-title']"),
          progressbar = By.className("StepProgress-module-scss-module__dmdqPq__bar"),
          goBack = By.cssSelector("[data-testid='admin-back']");





  public OrganizationRegistrationPage(WebDriver driver) {
    super(driver);
  }

  public String getTitle(){

    return  getText(sectionTitle);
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
  public void waitForTitle(String title){
    waitUntilTextIsPresent(sectionTitle,title);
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
