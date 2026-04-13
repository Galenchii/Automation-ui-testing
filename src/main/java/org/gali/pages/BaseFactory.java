package org.gali.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BaseFactory {

    protected WebDriver driver;
    protected WebDriverWait wait;
    protected static final String BASE_URL = "http://training.skillo-bg.com:4200";

    public BaseFactory(WebDriver driver, int timeout) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        PageFactory.initElements(new AjaxElementLocatorFactory(driver, timeout), this);
    }
    public BaseFactory(WebDriver driver) {
        this(driver, 20);
    }

    protected WebElement waitAndVisible(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element));
    }
    protected WebElement waitAndClickable(WebElement element) {
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }
    protected void waitForTextToChange(WebElement element, String oldText) {
        wait.until(driver -> !element.getText().equals(oldText));
    }

    protected void navigateTo(String url) {
        driver.get(BASE_URL + url);
    }

    public void waitForUrlToLoad(String url) {
        wait.until(ExpectedConditions.urlToBe(url));
    }

    protected boolean isElementPresent(WebElement webElement) {
        try {
            wait.until(ExpectedConditions.visibilityOf(webElement));
            return true;
        } catch (Exception e) {
            System.out.println("Element not present");
            return false;
        }
    }

    protected void typeText(WebElement element, String text) {
        wait.until(ExpectedConditions.visibilityOf(element));
        element.clear();
        element.sendKeys(text);
    }

    protected void click(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element));
        element.click();
    }
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

}

