package pages;

import base.PredefinedActions;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class LoginAndAccountPage extends PredefinedActions {

    private void clickOnSignIn(){
        clickOnElement("cssSelector","#nav-link-accountList-nav-line-1",true);
    }
    public String invalidEmailMsg(){

        clickOnSignIn();
        sendText("cssSelector","#ap_email_login",true,"Rudra"+Keys.ENTER);
        return getElement("xpath","//div[@id='invalid-email-alert']//div[@class='a-alert-content']",true).getText();
    }
    public String passErrMsg() {

        clearText("cssSelector","#ap_email_login",true);
        sendText("cssSelector","#ap_email_login",true,"Rudrasoni1920@gmail.com"+Keys.ENTER);
        sendText("cssSelector","#ap_password",true,"12324"+Keys.ENTER);
        return getElement("xpath","//div[@id='auth-error-message-box']//div[@class='a-alert-content']",true).getText();
    }
    public String forgetMsg(){

        clickOnElement("xpath","//div[@class='a-column a-span7 a-text-right a-span-last']",true);
        return getElement("xpath","//div[@class='a-box-inner a-padding-extra-large']//h1",true).getText();
    }


}
