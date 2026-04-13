package org.gali;
import org.gali.pages.HeaderPage;
import org.gali.pages.LoginPage;
import org.junit.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest{
    LoginPage loginPage;
    HeaderPage homePage;

    @BeforeMethod
    public void initPages() {
        loginPage = new LoginPage(driver);
        homePage = new HeaderPage(driver);
        loginPage.navigateToPage();
    }

    @Test(groups = "smoke")
    public void testLoginPageIsOpened() {
        Assert.assertTrue(loginPage.isLoginPageOpened());
        Assert.assertTrue(loginPage.isSignInLabelDisplayed());
    }
    @Test(groups = "smoke")
    public void testRegisterButtonIsWorked(){
        loginPage.clickRegisterButton();
        Assert.assertEquals("http://training.skillo-bg.com:4200/users/register", driver.getCurrentUrl());
    }
    @Test(groups = "smoke")
    public void testUserLoginSuccess() {
        HeaderPage homePage = new HeaderPage(driver);

        String username = "galenchii";
        String password = "123456789";

        loginPage.loginUser(username, password);
        Assert.assertTrue(homePage.isUserLoggedIn());


    }
    @Test(groups = "smoke")
    public void testUserLoginNotSuccess() throws InterruptedException {
        String username = "";
        String password = "";

        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        Assert.assertTrue(loginPage.isSignInLabelDisplayed());



    }
}
