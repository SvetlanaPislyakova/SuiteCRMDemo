package pages;

import dto.Account;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import wrappers.*;

@Log4j2
public class CreateAccountPage extends BasePage {

    private final By TITLE = By.cssSelector(".module-title-text");
    private final By SAVE_BTN = By.id("SAVE");

    public CreateAccountPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public CreateAccountPage open() {
        log.info("CreateAccountPage opening");
        driver.get(BASE_URL + "index.php?module=Accounts&action=" +
                "EditView&return_module=Accounts&return_action=DetailView");
        return this;
    }

    @Override
    public CreateAccountPage isPageOpened() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(TITLE));
        return this;
    }

    public AccountCreatedPage saveBtnClick() {
        log.info("Click save button");
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", driver.findElement(SAVE_BTN));
        return new AccountCreatedPage(driver);
    }

    public CreateAccountPage createAccount(Account account) {
        log.info("Create new account '{}'", account.getName());
        new Input(driver, "Name").write(account.getName());
        new Input(driver, "Website").write(account.getWebsite());
        new Input(driver, "Office Phone").write(account.getPhone());
        new Input(driver, "Fax").write(account.getFax());
        new AddressTextarea(driver, "Billing Address", "Street").write(account.getBillingStreet());
        new AddressInput(driver, "Billing Address", "City").write(account.getBillingCity());
        new AddressInput(driver, "Billing Address", "State/Region").write(account.getBillingRegion());
        new AddressInput(driver, "Billing Address", "Postal Code").write(account.getBillingPostalCode());
        new AddressInput(driver, "Billing Address", "Country").write(account.getBillingCountry());
        if (account.isCopyAddress()) { new CheckBox(driver,"Copy address from left").check(); }
        new Textarea(driver, "Description").write(account.getDescription());
        new DropDown(driver, "Type").selectOption(account.getType());
        new DropDown(driver, "Industry").selectOption(account.getIndustry());
        new Input(driver, "Annual Revenue").write(account.getRevenue());
        new Input(driver, "Employees").write(account.getEmployees());
        return this;
    }
}
