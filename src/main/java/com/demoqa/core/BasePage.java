package com.demoqa.core;

import org.assertj.core.api.SoftAssertions;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;

public class BasePage {

    protected WebDriver driver;
    public static JavascriptExecutor js;
    public static SoftAssertions softly;
    public static Actions actions;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this); // отвечает за инициализацию страницы и элементов
        js = (JavascriptExecutor) driver;
        softly = new SoftAssertions();
        actions = new Actions(driver);
    }

    public void click(WebElement element) {
        element.click();
    }

    public void scrollWithJs(int x, int y) {
        js.executeScript("window.scrollBy(" + x + "," + y + ")");
    }

    public void clickWithJS(WebElement element, int x, int y) {
        scrollWithJs(x, y);
        click(element);

    }

    public void typeWithJS(WebElement element, String text, int x, int y) {
        scrollWithJs(x, y);
        type(element, text);
    }

    public void type(WebElement element, String text) {
        if (text != null) {
            click(element);
            element.clear();
            element.sendKeys(text);
        }
    }

    public boolean containsText(String text, WebElement element) {
        return element.getText().contains(text);
    }

    public boolean isAlertPresent(int time) {
        Alert alert = getWait(time)
                .until(ExpectedConditions.alertIsPresent());
        if (alert == null) {
            return false;
        } else {
            alert.accept();
            return true;
        }
    }

    protected boolean shouldHaveText(WebElement element, String text, int time) {
        return getWait(time)
                .until(ExpectedConditions.textToBePresentInElement(element, text));
    }

    public WebDriverWait getWait(int time) {
        return new WebDriverWait(driver, Duration.ofSeconds(time));
    }

    public void pause(int millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean isElementVisible(WebElement element) {
        try {
            element.isDisplayed();
            return true;
        } catch (NoSuchElementException e) {
            e.getMessage();
            return false;
        }

    }

    public void waitAndScroll(int millis, int x, int y) {
        pause(millis);
        scrollWithJs(x, y);
    }

    public void verifyLinks(String url) {
        // initialise java class URl
        try {
            URL linkUrl = new URL(url);
            // create URL connection and get repsonse code
            HttpURLConnection connection = (HttpURLConnection) linkUrl.openConnection(); // устанавливается туннель
            connection.setConnectTimeout(5000);
            connection.connect(); // устанавливаем соединение
            if (connection.getResponseCode() >= 400) {
                System.out.println(url + " - " + connection.getResponseMessage() + " is a Broken link");
                softly.fail(url + " - " + connection.getResponseMessage() + " is a Broken link");
            } else {
                softly.assertThat("url" + connection.getResponseMessage());
                System.out.println(url + "- " + connection.getResponseMessage());
            }
        } catch (Exception e) {
            softly.fail(url + " - " + e.getMessage() + "ERROR occured ");
            System.out.println(url + " - " + e.getMessage() + "ERROR occured ");
        }
            softly.assertAll();
    }
}
