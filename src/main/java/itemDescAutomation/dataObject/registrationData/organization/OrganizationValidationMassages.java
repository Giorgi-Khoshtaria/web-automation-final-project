package itemDescAutomation.dataObject.registrationData.organization;


public class OrganizationValidationMassages {

  public static class OrganizationTextInputs {
    public static final String
            nameRequired = "შეიყვანეთ ორგანიზაციის სახელი",
            nameMax = "მაქსიმუმ 100 სიმბოლო",
            identificationCodeRequired = "საჭიროა 9 ციფრი",
            identificationCodeZeros = "საიდენტიფიკაციო კოდი არ შეიძლება შედგებოდეს მხოლოდ ნულებისგან",
            identificationCodeExists = "ამ საიდენტიფიკაციო კოდით ორგანიზაცია უკვე დარეგისტრირებულია",
            emailInvalid = "შეიყვანეთ სწორი ელ. ფოსტის მისამართი",
            phoneInvalid = "ნომერი უნდა იყოს 9 ციფრი",
            phoneZeros = "ნომერი არ შეიძლება შედგებოდეს მხოლოდ ნულებისგან";
  }
  public static class OrganizationSelectInputs {

    public static final String
            organizationTypeRequired = "აირჩიეთ ორგანიზაციის ტიპი",
            organizationTypeUnavailable = "ამ ტიპის ორგანიზაციის რეგისტრაცია ჯერ შეუძლებელია",
            taxpayerTypeRequired = "აირჩიეთ გადასახადის გადამხდელის ტიპი",
            taxpayerTypeUnavailable = "ამ ტიპის გადამხდელის რეგისტრაცია ჯერ შეუძლებელია",
            municipalityRequired = "აირჩიეთ მუნიციპალიტეტი",
            municipalityUnavailable = "აირჩიეთ მუნიციპალიტეტი სიიდან",
            phonePrefixRequired = "აირჩიეთ კოდი",
            phonePrefixInvalid = "აირჩიეთ კოდი სიიდან";
  }

}


/*
  export const = {
    organization: {
      text: {
        nameRequired: 'შეიყვანეთ ორგანიზაციის სახელი',
                nameMax: 'მაქსიმუმ 100 სიმბოლო',
                identificationCodeRequired: 'საჭიროა 9 ციფრი',
                identificationCodeZeros:
        'საიდენტიფიკაციო კოდი არ შეიძლება შედგებოდეს მხოლოდ ნულებისგან',
                identificationCodeExists:
        'ამ საიდენტიფიკაციო კოდით ორგანიზაცია უკვე დარეგისტრირებულია',
                emailInvalid: 'შეიყვანეთ სწორი ელ. ფოსტის მისამართი',
                phoneInvalid: 'ნომერი უნდა იყოს 9 ციფრი',
                phoneZeros: 'ნომერი არ შეიძლება შედგებოდეს მხოლოდ ნულებისგან',
      },
      select: {
        organizationTypeRequired: 'აირჩიეთ ორგანიზაციის ტიპი',
                organizationTypeUnavailable:
        'ამ ტიპის ორგანიზაციის რეგისტრაცია ჯერ შეუძლებელია',
                taxpayerTypeRequired: 'აირჩიეთ გადასახადის გადამხდელის ტიპი',
                taxpayerTypeUnavailable:
        'ამ ტიპის გადამხდელის რეგისტრაცია ჯერ შეუძლებელია',
                municipalityRequired: 'აირჩიეთ მუნიციპალიტეტი',
                municipalityUnavailable: 'აირჩიეთ მუნიციპალიტეტი სიიდან',
                phonePrefixRequired: 'აირჩიეთ კოდი',
                phonePrefixInvalid: 'აირჩიეთ კოდი სიიდან',
      },
    },

    admin: {
      text: {
        firstNameRequired: 'შეიყვანეთ სახელი',
                lastNameRequired: 'შეიყვანეთ გვარი',
                personalIdRequired: 'საჭიროა 11 ციფრი',
                personalIdZeros:
        'პირადი ნომერი არ შეიძლება შედგებოდეს მხოლოდ ნულებისგან',
                emailInvalid: 'შეიყვანეთ სწორი ელ. ფოსტის მისამართი',
                phoneInvalid: 'ნომერი უნდა იყოს 9 ციფრი',
                phoneZeros: 'ნომერი არ შეიძლება შედგებოდეს მხოლოდ ნულებისგან',
                passwordRequired: 'შეიყვანეთ პაროლი',
                passwordTooLong: 'პაროლი ძალიან გრძელია',
                passwordInvalid: 'პაროლი ყველა მოთხოვნას უნდა აკმაყოფილებდეს',
                passwordsMismatch: 'პაროლები არ ემთხვევა',
      },
      select: {
        genderRequired: 'აირჩიეთ სქესი',
                phonePrefixRequired: 'აირჩიეთ კოდი',
                phonePrefixInvalid: 'აირჩიეთ კოდი სიიდან',
      },
    },

    code: {
      text: {
        invalid: 'კოდი არასწორია',
                invalidWithAttempts:
        'კოდი არასწორია. დარჩენილი მცდელობა: ',
                expired: 'კოდს ვადა გაუვიდა. მოითხოვეთ ახალი კოდი.',
                tooManyAttempts:
        'ძალიან ბევრი არასწორი კოდი. მოითხოვეთ ახალი კოდი.',
                alreadyUsed:
        'ეს დადასტურება უკვე გამოყენებულია. მოითხოვეთ ახალი კოდი.',
                verificationNotFound:
        'დადასტურება ვერ მოიძებნა. მოითხოვეთ ახალი კოდი.',
                generic: 'კოდი ვერ შემოწმდა. სცადეთ თავიდან.',
      },
    },
  } as const;


*/




