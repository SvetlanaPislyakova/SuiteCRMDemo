package dto;

import com.github.javafaker.Faker;

public class ContactFactory {

    public static Contact getContact(String shortAddress, String leadSource) {
        Faker faker = new Faker();
        return new Contact(shortAddress, faker.name().firstName(), faker.name().lastName(),
                faker.phoneNumber().phoneNumber(), faker.phoneNumber().phoneNumber(), faker.job().title(),
                faker.company().name(), faker.phoneNumber().phoneNumber(),
                faker.address().fullAddress(), faker.address().cityName(), faker.address().state(),
                faker.address().countryCode(), faker.address().country(), faker.lorem().characters(), true,
                leadSource);
    }
}
