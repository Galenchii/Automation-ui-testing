package org.gali.pages;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PostComponent extends BaseFactory {

    @FindBy(css = "div.post-img")
    @CacheLookup
    private WebElement postImage;

    @FindBy(css = ".like")
    private WebElement likeButton;

    @FindBy(css = ".ml-4")
    @CacheLookup
    private WebElement dislikeButton;

    @FindBy(css = "div.post-img")
    @CacheLookup
    private WebElement postResult;

    @FindBy(css = ".post-info strong")
    @CacheLookup
    private WebElement likesResult;

    public PostComponent(WebDriver driver) {
        super(driver);
    }

    public void clickLike() {
        click(likeButton);
    }
    public void clickDislike() {
        click(dislikeButton);
    }
    public void closePost() {
        Actions actions = new Actions(driver);
        actions.sendKeys(Keys.ESCAPE).perform();

    }
    public int getLikesCount() {
        String text = likesResult.getText();
        return Integer.parseInt(text.split(" ")[0]);
    }
    public boolean isLikeIncreased(){
        int before = getLikesCount();
        click(likesResult);
        waitForTextToChange(likesResult,before + "likes");
        int after = getLikesCount();
        return getLikesCount() > before;
    }
    public void clickLikesResult() {
        waitAndVisible(likesResult).click();
    }
    public void waitUntilNotLiked() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(d -> !likeButton.getAttribute("class").contains("liked"));
    }
    public void waitUntilLiked() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(d -> likeButton.getAttribute("class").contains("liked"));
    }
    public void setLiked(boolean shouldBeLiked) {
        if(isLiked() != shouldBeLiked) {
            likeButton.click();

            if(shouldBeLiked){
                waitUntilLiked();
            }else {
                waitUntilNotLiked();
            }
        }
    }
    public boolean isLiked(){
        return likeButton.getAttribute("class").contains("liked");
    }
    public void clickPostImage() {
        waitAndVisible(postResult).click();
    }


}
