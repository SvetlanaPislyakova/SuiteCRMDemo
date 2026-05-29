package wrappers;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

@Log4j2
public class CheckBox {

    private final WebDriver driver;
    private final String label;

    public CheckBox(WebDriver driver, String label) {
        this.driver = driver;
        this.label = label;
    }

    public void check() {
        log.info("Select checkbox '{}'", label);
        WebElement checkbox = driver.findElement(By.xpath(String.format
                ("//*[contains(text(), '%s')]/parent::tr//input", label)));
        if (!checkbox.isSelected()) { checkbox.click(); }
    }
}
