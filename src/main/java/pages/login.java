package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.io.IOException;

public class login  extends HomeScreen{

    private final By UserNameField = By.name("SWEUserName");
    private final By PasswordField = By.name("SWEPassword");
    String  username = "AGENTCAIRODATARESELLER";
    String  password = "mN9vuMj#Ju8j";


    /************************************************************************************************************************************/
    private final By LoginButton = By.id("s_swepi_22");
    // #kt_body > div > div > div > div > div > div:nth-child(2) > div > form > button
    public login(WebDriver driver) {
        super(driver);
    }

    @Step("login Using Valid Email And Password ==> user Name: [{username}], password: [{password}]")
    public HomeScreen loginUsingValidEmailAndPassword() throws IOException, InterruptedException {

        driver.findElement(UserNameField).clear();
        driver.findElement(UserNameField).sendKeys(username);

        driver.findElement(PasswordField).sendKeys(password);


        driver.findElement(LoginButton).click();
        return new HomeScreen(driver);
    }

}
