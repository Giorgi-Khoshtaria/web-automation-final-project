package itemDescAutomation.dataObject.registrationData.builder;

import itemDescAutomation.dataObject.registrationData.organization.OrganizationTestData;
import itemDescAutomation.dataObject.registrationData.organization.OrganizationField;

public class OrganizationTestDataBuilder {

  public static OrganizationTestData.OrganizationData generateOrganizationDataWithOverride(
          OrganizationField field,
          String value
  ) {

    OrganizationTestData.OrganizationData organization =
            OrganizationTestData.generateOrganizationData();

    return switch (field) {
      case ORGANIZATION_NAME -> new OrganizationTestData.OrganizationData(
              value,
              organization.identificationCode(),
              organization.organizationType(),
              organization.taxpayerType(),
              organization.municipality(),
              organization.email(),
              organization.phone()
      );
      case IDENTIFICATION_CODE -> new OrganizationTestData.OrganizationData(
              organization.organizationName(),
              value,
              organization.organizationType(),
              organization.taxpayerType(),
              organization.municipality(),
              organization.email(),
              organization.phone()
      );
      case ORGANIZATION_TYPE -> new OrganizationTestData.OrganizationData(
              organization.organizationName(),
              organization.identificationCode(),
              value,
              organization.taxpayerType(),
              organization.municipality(),
              organization.email(),
              organization.phone()
      );
      case TAXPAYER_TYPE -> new OrganizationTestData.OrganizationData(
              organization.organizationName(),
              organization.identificationCode(),
              organization.organizationType(),
              value,
              organization.municipality(),
              organization.email(),
              organization.phone()
      );
      case MUNICIPALITY -> new OrganizationTestData.OrganizationData(
              organization.organizationName(),
              organization.identificationCode(),
              organization.organizationType(),
              organization.taxpayerType(),
              value,
              organization.email(),
              organization.phone()
      );
      case EMAIL -> new OrganizationTestData.OrganizationData(
              organization.organizationName(),
              organization.identificationCode(),
              organization.organizationType(),
              organization.taxpayerType(),
              organization.municipality(),
              value,
              organization.phone()
      );
      case PHONE -> new OrganizationTestData.OrganizationData(
              organization.organizationName(),
              organization.identificationCode(),
              organization.organizationType(),
              organization.taxpayerType(),
              organization.municipality(),
              organization.email(),
              value
      );
      default -> throw new IllegalArgumentException("Unknown field: " + field);
    };
  }
}