package org.gali.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PostModal extends BaseFactory {

    @FindBy(css = "input[type='file']")
    private WebElement uploadInput;

    @FindBy(css = "input[formcontrolname='caption']")
    private WebElement captionField;

    public PostModal(WebDriver driver) {
        super(driver);
    }

    public void uploadImage(String filePath){
        uploadInput.sendKeys(filePath);
    }

    public void enterCaption(String caption){
        captionField.clear();
        captionField.sendKeys(caption);
    }

    public void submitCreatePostForm() {
        WebElement form = driver.findElement(By.cssSelector("app-create-post form"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].requestSubmit();", form);
    }
    public void createPost(String filePath, String caption) {
        uploadImage(filePath);
        enterCaption(caption);
        submitCreatePostForm();
    }

    public void waitUntilPostModalClosed() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.invisibilityOfElementLocated(
                        By.cssSelector("app-create-post")));
    }

}
