package wrappers;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

@Log4j2
public class AddressInput {

    private final WebDriver driver;
    private final String addressLabel;
    private final String label;
    private final String INPUT_TEMPLATE = "//*[contains(text(), '%s')]" +
            "/ancestor::div[contains(@class, 'edit-view-row-item')]//label[contains(text(), '%s')]" +
            "/ancestor::tr//input";

    public AddressInput(WebDriver driver, String addressLabel, String label) {
        this.driver = driver;
        this.addressLabel = addressLabel;
        this.label = label;
    }

    public void write(String value) {
        log.info("Writing '{}' into '{}'", value, label);
        driver.findElement(By.xpath(String.format(INPUT_TEMPLATE, addressLabel, label))).sendKeys(value);
    }

    public String getText() {
        log.info("Get text from '{}'", label);
        return driver.findElement(By.xpath(String.format(String.valueOf(INPUT_TEMPLATE), addressLabel, label)))
                .getText();
    }
}
