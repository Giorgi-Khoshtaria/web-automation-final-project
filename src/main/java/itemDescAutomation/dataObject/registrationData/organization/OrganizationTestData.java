package itemDescAutomation.dataObject.registrationData.organization;

import com.github.javafaker.Faker;

public class OrganizationTestData {

  private static final Faker faker = new Faker();

  public record OrganizationData(
          String organizationName,
          String identificationCode,
          String organizationType,
          String taxpayerType,
          String municipality,
          String email,
          String phone
  ) {
  }

  public static OrganizationData generateOrganizationData() {
    return new OrganizationData(
            faker.company().name(),
            faker.number().digits(9),
            faker.options().option("შპს", "სს"),
            "რეზიდენტი საწარმო",
            faker.options().option("აბაშა","თბილისი", "ქუთაისი", "ბათუმი"),
            faker.internet().emailAddress(),
            "5" + faker.number().digits(8)
    );
  }
}