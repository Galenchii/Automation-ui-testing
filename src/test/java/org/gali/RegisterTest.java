package org.gali;

import junit.framework.Assert;
import org.gali.pages.HeaderPage;
import org.gali.pages.LoginPage;
import org.gali.pages.RegisterPage;
import org.gali.utils.ScreenshotUtil;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class RegisterTest extends BaseTest {

    RegisterPage registerPage;
    LoginPage loginPage;

    @BeforeMethod
    public void initPages() {
        registerPage = new RegisterPage(driver);
        loginPage = new LoginPage(driver);
        loginPage.navigateToPage();
        registerPage.navigateToPage();
    }

    @Test(groups = "smoke")
    public void testRegisterPageIsOpened() throws InterruptedException {
       Assert.assertTrue(registerPage.isPageOpened());
       Assert.assertTrue(registerPage.isSignUpLabelDisplayed());
       Thread.sleep(5000);
    }
    @Test(groups = "smoke")
    public void testValidationWithoutUsername() {
        HeaderPage homePage = new HeaderPage(driver);
        String unique = String.valueOf(System.currentTimeMillis()).substring(0, 8);
        String username = "";
        String email = "user" + unique + "@mail.bg";
        String password = "Test1234";

        registerPage.registerUser(username, email, password, password);
        Assert.assertEquals("This field is required!", registerPage.getRequiredUsernameErrorMessage());
    }
    @Test(groups = "smoke")
    public void testValidationWhenUsernameTooShort() {
        String unique = String.valueOf(System.currentTimeMillis()).substring(0, 8);
        String username = "a";
        String email = "user" + unique + "@mail.bg";
        String password = "Test1234";

        registerPage.registerUser(username, email, password, password);
        Assert.assertEquals("Minimum 2 characters !", registerPage.getTooShortUsernameErrorMessage());
    }
    @Test(groups = "smoke")
    public void testValidationWhenUsernameTooLong() {
        String unique = String.valueOf(System.currentTimeMillis()).substring(0, 8);
        String username = "aaaaaaaaaaaaaaaaaaaaa";
        String email = "user" + unique + "@mail.bg";
        String password = "Test1234";

        registerPage.registerUser(username, email, password, password);
        Assert.assertEquals("Maximum 20 characters!", registerPage.getTooLongUsernameErrorMessage());
    }
    @Test(groups = "smoke")
    public void testValidationWhenPasswordTooShort() {
        String unique = String.valueOf(System.currentTimeMillis()).substring(0, 8);
        String username = "user" + unique;
        String email = "user" + unique + "@mail.bg";
        String password = "Test";

        registerPage.registerUser(username, email, password, password);
        Assert.assertEquals("Minimum 6 characters !", registerPage.getShortPasswordErrorMessage());
    }
    @Test(groups = "smoke")
    public void testValidationWhenPasswordTooLong() {
        String unique = String.valueOf(System.currentTimeMillis()).substring(0, 8);
        String username = "user" + unique;
        String email = "user" + unique + "@mail.bg";
        String password = "12345678910121314151617181920";

        registerPage.registerUser(username, email, password, password);
        Assert.assertEquals("Maximum 20 characters!", registerPage.getLongPasswordErrorMessage());
    }
    @Test(groups = "smoke")
    public void testValidationWhenPasswordMissMatch() {
        String unique = String.valueOf(System.currentTimeMillis()).substring(0, 8);
        String username = "user" + unique;
        String email = "user" + unique + "@mail.bg";
        String password = "1234567";
        String confirmPassword = "123456789";

        registerPage.registerUser(username, email, password, confirmPassword);
        ScreenshotUtil.takeScreenshot(driver, "after_click_sign_in_button)");
        Assert.assertEquals("Passwords do not match!", registerPage.getMissMatchErrorMessage());
    }
    @Test(groups = "smoke")
    public void registerWithValidDataTest() throws InterruptedException {
        HeaderPage homePage = new HeaderPage(driver);
        String unique = String.valueOf(System.currentTimeMillis()).substring(0, 8);
        String username = "user" + unique;
        String email = "user" + unique + "@mail.bg";
        String password = "Test1234";

        registerPage.registerUser(username, email, password, password);
        homePage.waitAndVisibleURL();

        Assert.assertEquals(driver.getCurrentUrl(),
                "http://training.skillo-bg.com:4200/posts/all");

        Assert.assertTrue(homePage.isUserLoggedIn());
    }

}
