package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ContactCreatedPage extends BasePage {

    private final By TITLE = By.cssSelector(".module-title-text");

    public ContactCreatedPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public BasePage open() {
        return null;
    }

    @Override
    public ContactCreatedPage isPageOpened() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(TITLE));
        return this;
    }

    public String getName() {
        return driver.findElement(TITLE).getText();
    }
}
