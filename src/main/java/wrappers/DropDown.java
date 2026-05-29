package wrappers;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

@Log4j2
public class DropDown {

    private final WebDriver driver;
    private final String label;
    private final String DROP_DOWN_TEMPLATE = "//*[contains(text(), '%s')]" +
            "/ancestor::div[contains(@class, 'edit-view-row-item')]";

    public DropDown(WebDriver driver, String label) {
        this.driver = driver;
        this.label = label;
    }

    public void selectOption(String option) {
        log.info("Select '{}' from '{}'", option, label);
        driver.findElement(By.xpath(String.format(DROP_DOWN_TEMPLATE + "//select", label))).click();
        driver.findElement(By.xpath(String.format(DROP_DOWN_TEMPLATE + "//option[contains(text(), '%s')]",
                label, option))).click();
    }
}
