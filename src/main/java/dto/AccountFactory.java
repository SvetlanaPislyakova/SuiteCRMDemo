package dto;

import com.github.javafaker.Faker;

public class AccountFactory {

    public static Account getAccount(String type, String industry) {
        Faker faker = new Faker();
        return new Account(faker.company().name(), faker.phoneNumber().phoneNumber(), faker.internet().url(),
                faker.phoneNumber().phoneNumber(), faker.address().streetAddress(), faker.address().cityName(),
                faker.address().state(), faker.address().countryCode(), faker.address().country(), true,
                faker.lorem().characters(), type, industry, faker.commerce().price(), faker.name().fullName());
    }
}

