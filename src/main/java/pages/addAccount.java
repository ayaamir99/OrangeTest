package pages;

import com.github.javafaker.Faker;
import io.qameta.allure.Step;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.Random;

public class addAccount extends HomeScreen{

    public final By codeField = By.name("SWEUserName");
    public final By LandLineField = By.name("SWEPassword");
    public final By phoneField = By.name("SWEPassword");
    public final By nameField = By.name("SWEPassword");
    public final By IDField = By.name("SWEPassword");
    public final By ADDRESSField = By.name("SWEPassword");
    //public final By errorField = By.name("SWEPassword");
    ///
    public final By LineOwnerField = By.name("SWEPassword");
    public final By ADDRESSField2 = By.name("SWEPassword");


    public addAccount(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }
//    public static void selectDropdown(WebDriver driver, By locator, String type, String value) {
//
//        WebElement element = driver.findElement(locator);
//        Select dropdown = new Select(element);
//
//        switch (type) {
//
//            case "value":
//                dropdown.selectByValue(value);
//                break;
//
//            case "text":
//                dropdown.selectByVisibleText(value);
//                break;
//
//            case "index":
//                dropdown.selectByIndex(Integer.parseInt(value));
//                break;
//        }
//    }
    public static void selectRandomOption(WebDriver driver, By locator) {

        WebElement element = driver.findElement(locator);
        Select dropdown = new Select(element);

        List<WebElement> options = dropdown.getOptions();

        Random random = new Random();
        int index = random.nextInt(options.size());

        dropdown.selectByIndex(index);

    }
    @Step("login Using Valid Email And Password ==> user Name: [{username}], password: [{password}]")
    public HomeScreen ADDAccount() throws IOException, InterruptedException {
        Faker faker = new Faker();
        FileInputStream file = new FileInputStream("G:\\Aya\\testaddaccount\\src\\main\\resources\\create_temp.xlsx");
        Workbook workbook = new XSSFWorkbook(file);
        file.close();
        Sheet sheet = workbook.getSheetAt(0);
        Workbook errorWorkbook = new XSSFWorkbook();
        Sheet errorSheet = errorWorkbook.createSheet("Errors");

        Row header = errorSheet.createRow(0);
        header.createCell(0).setCellValue("Code");
        header.createCell(1).setCellValue("LandLine");
        header.createCell(2).setCellValue("Phone");
        header.createCell(3).setCellValue("Name");
        header.createCell(4).setCellValue("NationalId");
        header.createCell(5).setCellValue("Address");
        header.createCell(6).setCellValue("Error Message");

        int errorRowIndex = 1;

        for(int i = 1; i <= sheet.getLastRowNum(); i++)
        {

            Row row = sheet.getRow(i);
            if (row == null) continue;
            String Code = row.getCell(0).getStringCellValue();
            String LandLine = row.getCell(1).getStringCellValue();
            String phone = row.getCell(2).getStringCellValue();
            String Name = row.getCell(3).getStringCellValue();
            String NationalId = row.getCell(4).getStringCellValue();
            String Address = row.getCell(5).getStringCellValue();

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            driver.findElement(codeField).clear();
            driver.findElement(codeField).sendKeys(Code);

            driver.findElement(LandLineField).clear();
            driver.findElement(LandLineField).sendKeys(LandLine);

            driver.findElement(phoneField).clear();
            driver.findElement(phoneField).sendKeys(phone);

            driver.findElement(nameField).clear();
            driver.findElement(nameField).sendKeys(Name);
            /*****************************************************/
            selectRandomOption(driver, By.name("action[]"));
            //selectDropdown(driver, By.id("country"), "text", "Egypt");
            //selectDropdown(driver, By.id("country"), "index", "3");
            driver.findElement(IDField).clear();
            driver.findElement(IDField).sendKeys(NationalId);

            driver.findElement(ADDRESSField).clear();
            driver.findElement(ADDRESSField).sendKeys(Address);
            /*******************************************************/
            driver.findElement(ADDRESSField2).clear();
            driver.findElement(ADDRESSField2).sendKeys(faker.address().fullAddress());
            driver.findElement(LineOwnerField).clear();
            driver.findElement(LineOwnerField).sendKeys(faker.name().fullName());
            // nationality
            selectRandomOption(driver, By.name("action[]"));
            // city
            selectRandomOption(driver, By.name("action[]"));
            // country
            selectRandomOption(driver, By.name("action[]"));
            // package
            selectRandomOption(driver, By.name("action[]"));
            // bill cycle
            selectRandomOption(driver, By.name("action[]"));
            // payment method
            selectRandomOption(driver, By.name("action[]"));
            // access type
            selectRandomOption(driver, By.name("action[]"));


            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("s_swepi_22")));

            driver.findElement(By.id("s_swepi_22")).click();

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("error")));
            // التحقق من وجود error
            List<WebElement> errors = driver.findElements(By.className("error"));

            if(errors.size() > 0)
            {

                String errorMsg = errors.get(0).getText();

                Row errorRow = errorSheet.createRow(errorRowIndex++);

                errorRow.createCell(0).setCellValue(i + 1);
                errorRow.createCell(1).setCellValue(Code);
                errorRow.createCell(2).setCellValue(LandLine);
                errorRow.createCell(3).setCellValue(phone);
                errorRow.createCell(3).setCellValue(Name);
                errorRow.createCell(3).setCellValue(NationalId);
                errorRow.createCell(3).setCellValue(Address);
                errorRow.createCell(4).setCellValue(errorMsg);

            }

        }

        // حفظ ملف الأخطاء
        FileOutputStream out = new FileOutputStream("data/errors.xlsx");
        errorWorkbook.write(out);

        out.close();
        errorWorkbook.close();
        workbook.close();

        return new HomeScreen(driver);
    }


}
