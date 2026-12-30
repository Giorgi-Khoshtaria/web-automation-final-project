package itemDescAutomation.pages;

import itemDescAutomation.base.BasePage;
import itemDescAutomation.dataObject.registrationData.organization.OrganizationTestData;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class OrganizationRegistrationPage extends BasePage {
  private final By
          organizationNameField = By.id("mantine-xjxqai0h7"),
          organizationIdentificationCodeField = By.id("mantine-qx08thwbk"),
          organizationTypeField=By.id("mantine-2s1hpkq99"),
          taxpayerTypeDropdown = By.id("mantine-eyx04oh1i"),
          municipalityDropdown = By.id("mantine-67a3xf747"),
          organizationEmailField = By.id("mantine-xadxn4n54"),
          organizationPhoneField = By.id("mantine-vxwfo185u"),
          textInputError=By.className("mantine-TextInput-wrapper"),
          selectInpuTError=By.className("mantine-Select-error"),
          nextButton=By.className("m_80f1301b"),
          sectionTitle =By.className("mantine-Title-root"),
          progressLabel=By.className("StepProgress-module-scss-module__dmdqPq__label"),
          progressbar=By.className("StepProgress-module-scss-module__dmdqPq__bar"),
          goBack=By.className("m_811560b9");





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

    click(nextButton);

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
