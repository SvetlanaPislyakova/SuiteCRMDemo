package tests;

import com.github.javafaker.Faker;
import dto.Contact;
import dto.ContactFactory;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class CreateContactTest extends BaseTest {

    Faker faker = new Faker();
    Contact contact1 = ContactFactory.getContact("Mrs.", "Email");
    Contact contact2 = Contact.builder()
            .lastName(faker.name().lastName())
            .build();

    @DataProvider(name = "Тестовые данные для создания контакта")
    public Object[][] contactData() {
        return new Object[][]{
                { contact1 }, { contact2 }
        };
    }

    @Test(testName = "Создание контакта",
            description = "Проверка создания контакта",
            dataProvider = "Тестовые данные для создания контакта")
    public void createNewContact(Contact contact) {
        loginSteps.login("will", "will");
        createContactSteps.createNewContact(contact);
    }
}
