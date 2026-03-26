package pages;

import com.github.javafaker.Faker;
import io.qameta.allure.Step;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;


public class AddAccountWithNOfFile extends HomeScreen {
    int batchSize = 5;
    public final By LandLineField = By.xpath("//input[@aria-label='Land Line']");
    public final By phoneField = By.name("s_1_1_18_0");
    public final By nameField = By.name("s_1_1_24_0");
    // First Name
    public final By nameField2 = By.name("s_1_1_29_0");
    public final By nameField3 = By.name("s_1_1_30_0");
    public final By ADDRESSField = By.xpath("//input[@aria-label='Street Line1']");

    public final By LineOwnerField = By.name("s_1_1_7_0");

    public final By ADDRESSField2 = By.xpath("//input[@aria-label='Street Line2']");
    public final By codeField = By.xpath("//input[@aria-label='City Code']");
    public AddAccountWithNOfFile(WebDriver driver) {
        super(driver);
    }

    public void fillField(By locator, String value) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        field.click();         // explicitly focus the field first
        field.clear();
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(locator)
        )).sendKeys(value);

    }
    public void selectFromAutoComplete(By inputLocator, String value) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(inputLocator));
        input.click();
        input.clear();
        input.sendKeys(value);

        // استني dropdown يظهر
        By option = By.xpath("//div[contains(@class,'ui-menu-item-wrapper') and text()='" + value + "']");

        WebElement selected = wait.until(ExpectedConditions.visibilityOfElementLocated(option));
        selected.click();
    }

    @Step("login Using Valid Email And Password ==> user Name: [{username}], password: [{password}]")
    public HomeScreen ADDAccount(String excelPath, int batchSize, int retryCount, int windows) throws IOException {
        excelPath = "C:\\Users\\NANABODEY\\IdeaProjects\\OrangeTest\\src\\main\\resources\\testData.xlsx";
        FileInputStream file = new FileInputStream(excelPath);
        Workbook workbook = new XSSFWorkbook(file);
        file.close();
        Sheet sheet = workbook.getSheetAt(0);
        Workbook errorWorkbook = new XSSFWorkbook();
       Sheet errorSheet = errorWorkbook.createSheet("Errors");
        //Sheet errorSheet = errorWorkbook.createSheet("C:\\Users\\NANABODEY\\IdeaProjects\\OrangeTest\\src\\main\\resources\\errors.xlsx");

        Row header = errorSheet.createRow(0);
        header.createCell(0).setCellValue("Code");
        header.createCell(1).setCellValue("LandLine");
        header.createCell(2).setCellValue("Phone");
        header.createCell(3).setCellValue("Name");
        header.createCell(4).setCellValue("NationalId");
        header.createCell(5).setCellValue("Address");
        header.createCell(6).setCellValue("Error Message");

        int errorRowIndex = 1;
        FileOutputStream out = new FileOutputStream("C:\\Users\\NANABODEY\\IdeaProjects\\OrangeTest\\src\\main\\resources\\errors.xlsx");

        for (int i = 1; i <= sheet.getLastRowNum(); i++) {

            try {

                System.out.println("Processing row: " + i);
                Row row = sheet.getRow(i);
                if (row == null) continue;

                DataFormatter formatter = new DataFormatter();
                String Code = formatter.formatCellValue(row.getCell(0));
                String LandLine = formatter.formatCellValue(row.getCell(1));
                String phone = formatter.formatCellValue(row.getCell(2));
                String Name = formatter.formatCellValue(row.getCell(3));
                String NationalId = new BigDecimal(row.getCell(4).toString()).toPlainString();
                String Address = formatter.formatCellValue(row.getCell(5));
             //   list.add(new UserData(name, phone, email));

                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                WebElement nameField = wait.until(
                        ExpectedConditions.visibilityOfElementLocated(By.name("s_1_1_24_0"))
                );
                nameField.sendKeys(Name);
                //fillField(nameField, Name);
                fillField(nameField2, Name);
                fillField(nameField3, Name);
                fillField(LineOwnerField, Name);
                driver.findElement(By.xpath("//input[@placeholder='ID Type']")).sendKeys("National ID");
                driver.findElement(By.cssSelector("input[placeholder='Payment Type']")).sendKeys("Postpaid");
                driver.findElement(By.xpath("//input[@placeholder='ID Number']")).sendKeys(NationalId);
                fillField(LandLineField, LandLine);
                fillField(ADDRESSField, Address);
                fillField(ADDRESSField2,Address );
                fillField(codeField, "0"+Code);
                fillField(phoneField, phone);
                driver.findElement(By.cssSelector("input[placeholder='Payment Type']")).sendKeys("Postpaid");
                fillField(phoneField, phone);
                selectFromAutoComplete(By.xpath("//input[@placeholder='Package']"), "Home Internet 360");
                selectFromAutoComplete(By.xpath("//input[@placeholder='Bill Cycle']"), "08");

                selectFromAutoComplete(By.xpath("//input[@placeholder='Nationality']"), "Kuwait");

                selectFromAutoComplete(By.xpath("//input[@placeholder='City']"), "Alex");
                selectFromAutoComplete(By.xpath("//input[@placeholder='Access Type']"), "MSAN Access");

                Thread.sleep(2000);

                //wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@id='s_1_1_45_0_Ctrl']//span[contains(text(),'Submit')]")));
                driver.findElement(By.xpath("//button[@id='s_1_1_45_0_Ctrl']//span[contains(text(),'Submit')]")).click();


                List<String> errors = new ArrayList<>();
                while (true) {
                    try {
                        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
                        String alertText = alert.getText();
                        errors.add(alertText);
                        alert.accept();
                        errorCount++;

                    } catch (NoAlertPresentException e) {
                        System.out.println("No alert present");
                        successCount++;
                        break;
                    }
                }
                // save errors file
                if(!errors.isEmpty()) {
                    //String errorMsg = errors.get(0);
                    for (String errorMsg : errors) {

                        Row errorRow = errorSheet.createRow(errorRowIndex++);

                        //errorRow.createCell(0).setCellValue(i + 1);
                        errorRow.createCell(0).setCellValue(Code);
                        errorRow.createCell(1).setCellValue(LandLine);
                        errorRow.createCell(2).setCellValue(phone);
                        errorRow.createCell(3).setCellValue(Name);
                        errorRow.createCell(4).setCellValue(NationalId);
                        errorRow.createCell(5).setCellValue(Address);
                        errorRow.createCell(6).setCellValue(errorMsg);
                        errorWorkbook.write(out);
                        out.flush();
                        // out.close();
                        FileWriter fw = new FileWriter("C:\\Users\\NANABODEY\\IdeaProjects\\OrangeTest\\src\\main\\resources\\errors.txt", true);
                        fw.write(errorMsg + "\n");
                        System.out.println(errorMsg);
                        fw.close();
                    }

                }

                //repeat Process
                driver.findElement(By.xpath("(//a[normalize-space()='New ADSL Account'])[1]")).click();
                Thread.sleep(1000);
                Actions actions = new Actions(driver);
                actions.sendKeys(Keys.PAGE_UP).perform();
                driver.findElement(By.xpath("//button[@id='s_1_1_46_0_Ctrl']")).click();
                Thread.sleep(2000);

            }

            catch (Exception e) {
                e.printStackTrace();
                continue;
            }


        }

        out.close();
        errorWorkbook.close();
        workbook.close();
        return new HomeScreen(driver);
    }
}
