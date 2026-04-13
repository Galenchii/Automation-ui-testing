package org.gali.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;


public class RegisterPage extends BaseFactory {

    @FindBy(css = "input[formcontrolname='username']")
    @CacheLookup
    private WebElement usernameField;

    @FindBy(css = "input[formcontrolname='email']")
    @CacheLookup
    private WebElement emailField;

    @FindBy(css = "input[formcontrolname='password']")
    @CacheLookup
    private WebElement passwordField;

    @FindBy(css = "input[formcontrolname='confirmPassword']")
    @CacheLookup
    private WebElement confirmPassword;

    @FindBy(id = "sign-in-button")
    @CacheLookup
    private WebElement signInButton;

    @FindBy(css= "h4.text-center")
    @CacheLookup
    private WebElement signUpLabel;

    @FindBy(xpath = "//input[@formcontrolname='username']/following-sibling::span[contains(text(),'This field is required!')]")
    private WebElement usernameRequiredErrorMessage;

    @FindBy(xpath = "//input[@formcontrolname='username']/following-sibling::span[contains(text(),'Minimum 2 characters !')]")
    private WebElement usernameTooShortErrorMessage;

    @FindBy(xpath = "//input[@formcontrolname='username']/following-sibling::span[contains(text(),'Maximum 20 characters!')]")
    private WebElement usernameTooLongErrorMessage;

    @FindBy(xpath = "//input[@formcontrolname='password']/following-sibling::span[contains(text(),'Minimum 6 characters !')]")
    private WebElement passwordTooShortErrorMessage;

    @FindBy(xpath = "//input[@formcontrolname='password']/following-sibling::span[contains(text(),'Maximum 20 characters!')]")
    private WebElement passwordTooLongErrorMessage;

    @FindBy(xpath = "//input[@formcontrolname='password']/following-sibling::span[contains(text(),'Passwords do not match!')]")
    private WebElement passwordMissMatchErrorMessage;

    private static final String REGISTER_URL = "/users/register";

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    public void navigateToPage(){
        navigateTo(REGISTER_URL);
    }

    public String getRequiredUsernameErrorMessage() {
       return waitAndVisible(usernameRequiredErrorMessage).getText();
    }
    public String getTooShortUsernameErrorMessage(){
        return usernameTooShortErrorMessage.getText();
    }
    public String getTooLongUsernameErrorMessage(){
        return usernameTooLongErrorMessage.getText();
    }
    public String getShortPasswordErrorMessage(){
        return passwordTooShortErrorMessage.getText();
    }
    public String getLongPasswordErrorMessage(){
        return passwordTooLongErrorMessage.getText();
    }
    public String getMissMatchErrorMessage(){
      return waitAndVisible(passwordMissMatchErrorMessage).getText();
    }
    public String getCurrentUrl(){
        return BASE_URL + REGISTER_URL;
    }

    public void enterUsername(String username) {
        typeText(usernameField,username);
    }
    public void enterEmail(String email) {
        typeText(emailField,email);
    }
    public void enterPassword(String password) {
        typeText(passwordField,password);
    }
    public void enterConfirmPassword(String password) {
        typeText(confirmPassword,password);
    }
    public void clickSignInButton() {
        click(signInButton);
    }

    public boolean isPageOpened(){
        return isElementPresent(usernameField) && getCurrentUrl().contains(REGISTER_URL);
    }
    public boolean isSignUpLabelDisplayed(){
        return isElementPresent(signUpLabel);
    }
    public void registerUser(String username, String email, String password, String confirmPassword) {
        enterUsername(username);
        enterPassword(password);
        enterEmail(email);
        enterConfirmPassword(confirmPassword);
        clickSignInButton();
    }

}
