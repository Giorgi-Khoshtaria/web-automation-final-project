package itemDescAutomation.dataObject.registrationData;

import org.openqa.selenium.By;

public enum RegistrationError {
  // Organization step
  ORGANIZATION_NAME("organization-name-error"),
  ORGANIZATION_IDENTIFICATION_CODE("organization-identification-code-error"),
  ORGANIZATION_TYPE("organization-type-error"),
  ORGANIZATION_TAXPAYER_TYPE("organization-taxpayer-type-error"),
  ORGANIZATION_MUNICIPALITY("organization-municipality-error"),
  ORGANIZATION_EMAIL("organization-email-error"),
  ORGANIZATION_PHONE_PREFIX("organization-phone-prefix-error"),
  ORGANIZATION_PHONE_NUMBER("organization-phone-number-error"),
  ORGANIZATION_FORM("organization-form-error"),

  // Admin step
  ADMIN_FIRST_NAME("admin-first-name-error"),
  ADMIN_LAST_NAME("admin-last-name-error"),
  ADMIN_PERSONAL_ID("admin-personal-id-error"),
  ADMIN_GENDER("admin-gender-error"),
  ADMIN_EMAIL("admin-email-error"),
  ADMIN_PHONE_PREFIX("admin-phone-prefix-error"),
  ADMIN_PHONE_NUMBER("admin-phone-number-error"),
  ADMIN_PASSWORD("admin-password-error"),
  ADMIN_PASSWORD_CONFIRM("admin-password-confirm-error"),
  ADMIN_FORM("admin-form-error"),

  // Code step
  CODE("registration-code-error");



  private final By locator;

  RegistrationError(String testId) {
    this.locator = By.cssSelector("[data-testid='" + testId + "']");
  };
  public By getLocator() {
    return locator;
  }
}
