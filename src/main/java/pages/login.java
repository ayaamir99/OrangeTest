package pages;

import io.qameta.allure.Step;
import org.apache.poi.ss.usermodel.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class login  extends HomeScreen{

    private final By UserNameField = By.name("SWEUserName");
    private final By PasswordField = By.name("SWEPassword");
   // String  username = "AGENTCAIRODATARESELLER";
    //String  password = "mN9vuMj#Ju8j";
   //String filePath = "C:\\Users\\NANABODEY\\IdeaProjects\\OrangeTest\\src\\main\\resources\\loginData.xlsx";

    String username = getCellData(Login_path, "Sheet1", 1, 0);
    String  password = getCellData(Login_path, "Sheet1", 1, 1);

    /************************************************************************************************************************************/
    private final By LoginButton = By.id("s_swepi_22");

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
    public static String getCellData(String filePath, String sheetName, int rowNum, int colNum) {
        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);
            Row row = sheet.getRow(rowNum);
            Cell cell = row.getCell(colNum);

            DataFormatter formatter = new DataFormatter();
            return formatter.formatCellValue(cell);

        } catch (IOException e) {
            throw new RuntimeException("Error reading Excel file: " + e.getMessage());
        }
    }
}
