package org.gali.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BaseFactory {

    @FindBy(css = "input[formcontrolname='usernameOrEmail']")
    @CacheLookup
    private WebElement usernameField;

    @FindBy(css = "input[formcontrolname='password']")
    @CacheLookup
    private WebElement passwordField;

    @FindBy(id = "sign-in-button")
    private WebElement signInButton;

    @FindBy(css = "input[formcontrolname='rememberMe']")
    @CacheLookup
    private WebElement rememberCheckBoxButton;

    @FindBy(css= "p.h4.mb-4")
    @CacheLookup
    private WebElement signInLabel;

    @FindBy(xpath = "//a[text()='Register']")
    private WebElement registerButton;

    private static final String LOGIN_URL = "/users/login";

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void navigateToPage(){
        navigateTo(LOGIN_URL);
    }
    public void enterUsername(String username){
        typeText(usernameField,username);
    }
    public void enterPassword(String password){
        typeText(passwordField,password);
    }
    public void loginUser(String username, String password){
        enterUsername(username);
        enterPassword(password);
        setRememberCheckBox(false);
        clickSignInButton();
    }
    public void clickSignInButton() {
        click(signInButton);
    }
    public void setRememberCheckBox(boolean shouldBeChecked) {
       if(rememberCheckBoxButton.isSelected() != shouldBeChecked) {
           click(rememberCheckBoxButton);
       }
    }
    public void clickRegisterButton() {
    click(registerButton);
    }
    public boolean isLoginPageOpened(){
        return isElementPresent(usernameField) && getCurrentUrl().contains(LOGIN_URL);
    }
    public boolean isSignInLabelDisplayed(){
        return isElementPresent(signInLabel);
    }
    public boolean isSignInButtonDisabled(){
      return !signInButton.isEnabled();
    }
}
