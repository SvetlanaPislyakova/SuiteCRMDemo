package tests;

import com.github.javafaker.Faker;
import dto.Account;
import dto.AccountFactory;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class CreateAccountTest extends BaseTest {

    Faker faker = new Faker();
    Account account1 = AccountFactory.getAccount("Analyst", "Banking");
    Account account2 = Account.builder()
            .name(faker.company().name())
            .build();

    @DataProvider(name = "Тестовые данные для создания аккаунта")
    public Object[][] accountData() {
        return new Object[][]{
                { account1 }, { account2 }
        };
    }

    @Test(testName = "Создание аккаунта,",
            description = "Проверка создания аккаунта",
            dataProvider = "Тестовые данные для создания аккаунта")
    public void checkCreateAccount(Account account) {
        loginSteps.login("will", "will");
        createAccountSteps.createNewAccount(account);
    }
}
