package base;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PredefinedActions {

    static private WebDriver driver;
    private WebDriverWait webDriverWait=new WebDriverWait(driver, Duration.ofSeconds(10));

    public static void initialiseBrowser(String url){

        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(url);
    }

    protected WebElement getElement(String locatortype,String locatorValue,boolean isWaitReq){
        WebElement element=null;
        switch(locatortype.toLowerCase()){

            case"xpath":
                if(isWaitReq){
                    element=webDriverWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(locatorValue)));
                }
                else{
                    element=driver.findElement((By.xpath(locatorValue)));
                }
                break;
            case"cssselector":
                if(isWaitReq){
                    element=webDriverWait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(locatorValue)));
                }
                else{
                    element=driver.findElement(By.cssSelector(locatorValue));
                }
                break;
            case"linktext":
                if(isWaitReq)
                    element=webDriverWait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText(locatorValue)));
                else{
                    element=driver.findElement(By.linkText(locatorValue));
                }
                break;
            case"partiallinktext":
                if(isWaitReq){
                    element=webDriverWait.until(ExpectedConditions.visibilityOfElementLocated(By.partialLinkText(locatorValue)));
                }
                else{
                    element=driver.findElement(By.partialLinkText(locatorValue));
                }
                break;
            case"id":
                if(isWaitReq){
                    element=webDriverWait.until(ExpectedConditions.visibilityOfElementLocated(By.id(locatorValue)));
                }
                else{
                    element= driver.findElement(By.id(locatorValue));
                }
                break;
            case"name":
                if(isWaitReq){
                    element=webDriverWait.until(ExpectedConditions.visibilityOfElementLocated(By.name(locatorValue)));
                }
                else{
                    element= driver.findElement(By.name(locatorValue));
                }
                break;
            case"tagname":
                if(isWaitReq){
                    element=webDriverWait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName(locatorValue)));
                }
                else{
                    element=driver.findElement(By.tagName(locatorValue));
                }
                break;
            case"classname":
                if(isWaitReq){
                    element=webDriverWait.until(ExpectedConditions.visibilityOfElementLocated(By.className(locatorValue)));
                }
                else{
                    element= driver.findElement(By.className(locatorValue));
                }
                break;
            default:
                System.out.println("Invalid Locator");
        }
        return element;
    }
    protected void clickOnElement(WebElement element){
        element.click();
    }
    protected void clickOnElement(String locatorType,String locatorValue,boolean isWaitReq){
        getElement(locatorType,locatorValue,isWaitReq).click();
    }
    protected void sendText(WebElement element ,String text){
        element.sendKeys(text);
    }
    protected void sendText(String locatorType,String locatorValue,boolean isWaitReq,String text){
        getElement(locatorType,locatorValue,isWaitReq).sendKeys(text);
    }
    protected void clearText(String locatortype,String locatorValue,boolean isWaitReq){
        getElement(locatortype,locatorValue,isWaitReq).clear();
    }
}
