package pages;

import dto.Contact;
import lombok.SneakyThrows;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import wrappers.*;

import static java.lang.Thread.sleep;

@Log4j2
public class CreateContactPage extends BasePage {

    private final By TITLE = By.cssSelector(".module-title-text");
    private final By SAVE_BTN = By.id("SAVE");

    public CreateContactPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public CreateContactPage open() {
        log.info("CreateContactPage opening");
        driver.get(BASE_URL + "index.php?module=Contacts&action=EditView&return_module=Contacts&return_action=" +
                "DetailView");
        return this;
    }

    @Override
    public CreateContactPage isPageOpened() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(TITLE));
        return this;
    }

    public ContactCreatedPage saveBtnClick() {
        log.info("Click save button");
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", driver.findElement(SAVE_BTN));
        return new ContactCreatedPage(driver);
    }

    public CreateContactPage createContact(Contact contact) {
        log.info("Create new contact '{}'", contact.getLastName());
        new DropDown(driver, "First Name").selectOption(contact.getShortAddress());
        new Input(driver, "First Name").write(contact.getFirstName());
        new Input(driver, "Last Name").write(contact.getLastName());
        new Input(driver, "Office Phone").write(contact.getOfficePhone());
        new Input(driver, "Mobile").write(contact.getMobile());
        new Input(driver, "Job Title").write(contact.getJobTitle());
        new Input(driver, "Department").write(contact.getDepartment());
        new Input(driver, "Fax").write(contact.getFax());
        new AddressTextarea(driver, "Primary Address", "Address").write(contact.getPrimaryAddress());
        new AddressInput(driver, "Primary Address", "State/Region").write(contact.getPrimaryRegion());
        new AddressInput(driver, "Primary Address", "Postal Code").write(contact.getPrimaryPostalCode());
        new AddressInput(driver, "Primary Address", "Country").write(contact.getPrimaryCountry());
        new AddressInput(driver, "Primary Address", "City").write(contact.getPrimaryCity());
        if (contact.isCopyAddress()) new CheckBox(driver, "Copy address from left").check();
        new Textarea(driver, "Description").write(contact.getDescription());
        new DropDown(driver, "Lead Source").selectOption(contact.getLeadSource());
        return this;
    }
}
