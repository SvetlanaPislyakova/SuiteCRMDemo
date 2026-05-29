package pages;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.support.ui.ExpectedConditions;

@Log4j2
public class LoginPage extends BasePage {

    private final By USERNAME = By.id("user_name");
    private final By PASSWORD = By.id("username_password");
    private final By LOGIN_BTN = By.id("bigbutton");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public LoginPage open() {
        log.info("LoginPage opening");
        driver.get(BASE_URL);
        return this;
    }

    @Override
    public LoginPage isPageOpened() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(LOGIN_BTN));
        return this;
    }

    public MainPage login(String username, String password) {
        log.info("Log in with credentials: username - '{}', password - '{}'", username, password);
        driver.findElement(USERNAME).sendKeys(username);
        driver.findElement(PASSWORD).sendKeys(password);
        driver.findElement(LOGIN_BTN).click();
        return new MainPage(driver);
    }
}
