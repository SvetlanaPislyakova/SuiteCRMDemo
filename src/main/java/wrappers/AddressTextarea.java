package wrappers;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

@Log4j2
public class AddressTextarea {

    private final WebDriver driver;
    private final String addressLabel;
    private final String label;

    public AddressTextarea(WebDriver driver, String addressLabel, String label) {
        this.driver = driver;
        this.addressLabel = addressLabel;
        this.label = label;
    }

    public void write(String text) {
        log.info("Writing '{}' into '{}'", text, label);
        driver.findElement(By.xpath(String.format("//*[contains(text(), '%s')]" +
                "/ancestor::div[contains(@class, 'edit-view-row-item')]//label[contains(text(), '%s')]" +
                "/ancestor::tr//textarea", addressLabel, label))).sendKeys(text);
    }
}
