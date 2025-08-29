package com.demoqa.pages.alertsFrameWindows;

import com.demoqa.core.BasePage;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class NestedIFramePage extends BasePage {

    public NestedIFramePage(WebDriver driver) {
        super(driver);
    }

    @FindBy(id = "frame1")
    WebElement frame1;
    @FindBy(css = "body")
    WebElement body;
    @FindBy (css="iframe")
    List<WebElement> iframes;

    public NestedIFramePage verifyNestedIframes() {
        // switch to parent iframe by id
        driver.switchTo().frame(frame1);
        softly.assertThat(containsText("Parent frame", body));
        softly.assertThat(iframes.size()).isEqualTo(1);
        // switch to child frame
        driver.switchTo().frame(0);
        softly.assertThat(containsText("Child Iframe", body));
        // return to parent frame
        driver.switchTo().parentFrame();
        softly.assertThat(containsText("Parent frame", body));
        // необходимый ассерт для проверки всех ассертов
        softly.assertAll();
        return this;
    }
}

