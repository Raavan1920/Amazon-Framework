package testscripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginAndAccountPage;

public class ValidateAmazon extends TestBase {

    @Test
    void validateLoginCredentials(){

        LoginAndAccountPage l1=getLoginAccountPageObject();
        String emailResult="Invalid email address.";
        String passResult="Your password is incorrect";

        String expectedEmaiiResult=l1.invalidEmailMsg();
        String expectedPassResult=l1.passErrMsg();
        String actualForgotResult="Password assistance";
        String expectedForgotResult=l1.forgetMsg();
        Assert.assertEquals(emailResult,expectedEmaiiResult);
        Assert.assertTrue(passResult.contains(expectedPassResult));
        Assert.assertTrue(actualForgotResult.contains(expectedForgotResult));

    }

}
