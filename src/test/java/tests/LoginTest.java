package tests;

import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(testName = "Успешная авторизация",
            description = "Проверка авторизации с корректными значениями логина и пароля")
    public void loginWithPositiveCreds() {
        loginSteps.login("will", "will");
    }
}
