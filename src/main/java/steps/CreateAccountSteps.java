package steps;

import dto.Account;
import org.openqa.selenium.WebDriver;
import pages.AccountCreatedPage;
import pages.CreateAccountPage;

import static org.testng.Assert.assertEquals;

public class CreateAccountSteps {

    private final WebDriver driver;
    private final CreateAccountPage createAccountPage;
    private final AccountCreatedPage accountCreatedPage;

    public CreateAccountSteps(WebDriver driver) {
        this.driver = driver;
        createAccountPage = new CreateAccountPage(driver);
        accountCreatedPage = new AccountCreatedPage(driver);
    }

    public void createNewAccount(Account account) {
        createAccountPage.open()
                .isPageOpened()
                .createAccount(account)
                .saveBtnClick()
                .isPageOpened();
        assertEquals(account.getName().toUpperCase(), accountCreatedPage.getName());
    }
}
