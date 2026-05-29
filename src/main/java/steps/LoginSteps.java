package steps;

import org.openqa.selenium.WebDriver;
import pages.LoginPage;

public class LoginSteps {

    private WebDriver driver;
    private LoginPage loginPage;

    public LoginSteps(WebDriver driver) {
        this.driver = driver;
        loginPage = new LoginPage(driver);
    }

    public void login(String name, String password) {
        loginPage.open()
                .isPageOpened()
                .login(name, password)
                .isPageOpened();
    }
}
