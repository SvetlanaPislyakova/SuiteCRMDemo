package steps;

import dto.Contact;
import org.openqa.selenium.WebDriver;
import pages.ContactCreatedPage;
import pages.CreateContactPage;

import static org.testng.Assert.assertEquals;

public class CreateContactSteps {

    private final WebDriver driver;
    private final CreateContactPage createContactPage;
    private final ContactCreatedPage contactCreatedPage;

    public CreateContactSteps(WebDriver driver) {
        this.driver = driver;
        createContactPage = new CreateContactPage(driver);
        contactCreatedPage = new ContactCreatedPage(driver);
    }

    public void createNewContact(Contact contact) {
        createContactPage.open()
                .isPageOpened()
                .createContact(contact)
                .saveBtnClick()
                .isPageOpened();
        assertEquals(expectedName(contact), contactCreatedPage.getName());
    }

    private String expectedName(Contact contact) {
        return String.format("%s %s %s", contact.getShortAddress(), contact.getFirstName(), contact.getLastName())
                .trim().toUpperCase();
    }
}
