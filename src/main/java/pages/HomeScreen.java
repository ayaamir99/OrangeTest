package pages;

import io.qameta.allure.Step;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomeScreen {
    public  WebDriver driver;

    public HomeScreen(WebDriver driver) {
        //super(driver);
        this.driver = driver;
    }

    public static WebElement element=null;
    @Step("click On Side Menu Then open add account")
    public login  login() throws InterruptedException {
        driver.get("https://resellerportal.orange.eg/siebel/app/partnerportal/enu?SWECmd=GotoView&SWEView=OEG+ADSL+Account+Service+Request+View&SWERF=1&SWEHo=&SWEBU=1&SWEApplet0=OEG+ADSL+Revamp+Service+Account+Form+Applet&SWERowId0=1-GODU5I6S&SWEApplet1=OEG+ADSL+Service+Request&SWERowId1=1-GODU5I7K&SWEApplet2=Service+Request+Attachment+List+Applet&SWERowId2=1-GODU5I7Y");

        return new login(driver);
    }
    @Step("click On Side Menu Then open add account")
    public addAccount  OpenDSLAccount() throws InterruptedException {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.alertIsPresent());
        try {
            Alert alert = driver.switchTo().alert();
            String message = alert.getText();
            alert.accept();
        } catch (Exception ignored) {}
       // wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#ui-id-58")));

        driver. findElement(By.cssSelector("#ui-id-58")).click();
        driver.findElement(By.cssSelector("#s_1_1_46_0_Ctrl")).click();
        return new addAccount(driver);
    }

}
