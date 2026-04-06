package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.*;
import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomeScreen  {
    public  WebDriver driver;

    public HomeScreen(WebDriver driver) {
        //super(driver);
        this.driver = driver;
    }
    public static int successCount = 0;
    public static int errorCount = 0;
    String base = System.getProperty("user.dir");
    String Create_path = base + "\\src\\main\\resources\\create_temp.xlsx";
    String Login_path = base + "\\src\\main\\resources\\loginData.xlsx";



    public static WebElement element=null;
    @Step("click On Side Menu Then open add account")
    public login  login()  {
        driver.get("https://resellerportal.orange.eg/siebel/app/partnerportal/enu?SWECmd=GotoView&SWEView=OEG+ADSL+Account+Service+Request+View&SWERF=1&SWEHo=&SWEBU=1&SWEApplet0=OEG+ADSL+Revamp+Service+Account+Form+Applet&SWERowId0=1-GODU5I6S&SWEApplet1=OEG+ADSL+Service+Request&SWERowId1=1-GODU5I7K&SWEApplet2=Service+Request+Attachment+List+Applet&SWERowId2=1-GODU5I7Y");

        return new login(driver);
    }
    @Step("click On Side Menu Then open add account")
    public addAccount  OpenDSLAccount() {

//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
//        wait.until(ExpectedConditions.alertIsPresent());
//        try {
//            Alert alert = driver.switchTo().alert();
//            String message = alert.getText();
//            alert.accept();
//        } catch (TimeoutException e) {
//            System.out.println("Alert did not appear within the wait time.");
//        }
        handleAlertIfPresent(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#ui-id-58")));
        driver. findElement(By.cssSelector("#ui-id-58")).click();
        driver.findElement(By.cssSelector("#s_1_1_46_0_Ctrl")).click();
        return new addAccount(driver);
    }
    public void handleAlertIfPresent(WebDriver driver) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        try {
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
            String message = alert.getText();
            System.out.println("Alert message: " + message);
            alert.accept();

            // wait until alert disappear
            wait.until(ExpectedConditions.not(ExpectedConditions.alertIsPresent()));

        } catch (TimeoutException e) {
            System.out.println("No alert appeared.");
        } catch (NoAlertPresentException e) {
            System.out.println("Alert disappeared before handling it.");
        }
    }
}
