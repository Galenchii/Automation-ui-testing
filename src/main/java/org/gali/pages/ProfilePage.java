package org.gali.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProfilePage extends BaseFactory {

    @FindBy(css = ".profile-stat-count")
    private WebElement postsCount;

    public ProfilePage(WebDriver driver, int timeout) {
        super(driver, timeout);
    }

    public ProfilePage(WebDriver driver) {
        super(driver);
    }
    public int getPostsCount() {
        return Integer.parseInt(postsCount.getText());
    }
    public void waitUntilPostsIncrease(int expectedCount) {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(d -> getPostsCount() == expectedCount);
    }

}
