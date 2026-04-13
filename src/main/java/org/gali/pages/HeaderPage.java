package org.gali.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;


public class HeaderPage extends BaseFactory {

    @FindBy(id = "nav-link-home")
    @CacheLookup
    private WebElement homeButton;

    @FindBy(id = "nav-link-profile")
    @CacheLookup
    private WebElement profileButton;

    @FindBy(id = "nav-link-new-post")
    @CacheLookup
    private WebElement newPostButton;

   @FindBy(id = "search-bar")
    private WebElement searchField;

    @FindBy(css = "a.post-user")
    private WebElement userNameField;

    //@FindBy(css = ".dropdown-search")
    //private WebElement dropdown;
    private final By dropdownLocator = By.cssSelector(".dropdown-search");
    protected static final String HOME_URL = "http://training.skillo-bg.com:4200/posts/all";

    public HeaderPage(WebDriver driver) {
        super(driver);
    }
    public void clickHomeLink() {
        click(homeButton);
    }
    public void clickProfilePage() {
        click(profileButton);
    }
    public void clickNewPost() {
        click(newPostButton);
    }
    public void typeTextSearch(String text) {
        waitAndVisible(searchField).clear();
        waitAndVisible(searchField).sendKeys(text);
    }

    public void openUserProfile(String username) {
        waitAndVisible(searchField).clear();
        searchField.sendKeys(username);

        wait.until(ExpectedConditions.visibilityOfElementLocated(dropdownLocator));

        By userLocator = By.xpath("//a[contains(@class,'post-user') and contains(.,'" + username + "')]");
        WebElement user = wait.until(ExpectedConditions.elementToBeClickable(userLocator));
        user.click();
    }

    public void waitAndVisibleURL() {
        waitForUrlToLoad(HOME_URL);
    }
    public boolean isUserLoggedIn() {
        return waitAndVisible(homeButton).isDisplayed()
               && waitAndVisible(profileButton).isDisplayed()
               && waitAndVisible(newPostButton).isDisplayed()
               && waitAndVisible(searchField).isDisplayed();
    }
}
