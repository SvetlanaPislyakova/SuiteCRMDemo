package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class MainPage extends  BasePage {

    private final By TITLE = By.xpath("//h1[text()='Welcome to the SuiteCRM 7 Demo']");

    public MainPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public MainPage open() {
        return null;
    }

    @Override
    public MainPage isPageOpened() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(TITLE));
        return this;
    }
}
