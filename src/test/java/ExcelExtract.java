import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.*;

import pages.HomeScreen;
import pages.login;

import java.io.FileOutputStream;
import java.time.Duration;
import java.util.List;

public class ExcelExtract {
    public ChromeDriver driver;
    public static WebElement element=null;
    @BeforeSuite()
    public void SetUp() {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\NANABODEY\\IdeaProjects\\OrangeTest\\src\\main\\resources\\chromedriver-win64 (5)\\chromedriver-win64\\chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        //driver.get("https://resellerportal.orange.eg/siebel/app/partnerportal/enu?SWECm
        // d=GotoView&SWEView=OEG+ADSL+Account+Service+Request+View&SWERF=1&SWEHo=&SWEB
        // U=1&SWEApplet0=OEG+ADSL+Revamp+Service+Account+Form+Applet&SWERowId0
        // =1-GODU5I6S&SWEApplet1=OEG+ADSL+Service+Request&SWERowId1=1-GODU5I7K&SW
        // EApplet2=Service+Request+Attachment+List+Applet&SWERowId2=1-GODU5I7Y");
    }
    @Test()
    public void LoginScenario() throws IOException, InterruptedException {
        new login(driver)
                .login()
                .loginUsingValidEmailAndPassword();
    }

    @Test(dependsOnMethods = {"LoginScenario"})
    public void AddNewAccount () throws IOException, InterruptedException {

        new HomeScreen(driver)

                 .OpenDSLAccount()
                .ADDAccount();
    }
}
