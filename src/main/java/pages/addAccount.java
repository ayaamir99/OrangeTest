package pages;

import com.github.javafaker.Faker;
import io.qameta.allure.Step;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class addAccount extends HomeScreen{
// CityCode_Label_1
    public final By LandLineField = By.xpath("//input[@aria-label='Land Line']");
    public final By phoneField = By.name("s_1_1_18_0");
    public final By nameField = By.xpath("//input[@aria-label='First Name']");
    // First Name
    public final By nameField2 = By.name("s_1_1_29_0");
    // s_1_1_27_0
    public final By IDTypeField = By.name("s_1_1_27_0");
    public final By IDField = By.name("s_1_1_26_0");
    // s_1_1_19_0
    // Bill Cycle

    public final By ADDRESSField = By.xpath("//input[@aria-label='Street Line1']");
    //public final By errorField = By.name("SWEPassword");
    ///
    public final By LineOwnerField = By.name("s_1_1_7_0");
    // StreetLine2_Label_1

    public final By ADDRESSField2 = By.xpath("//input[@aria-label='Street Line2']");
    public final By codeField = By.xpath("//input[@aria-labelledby='CityCode_Label_1']");

    public final By PaymentTypeField = By.xpath("//input[@aria-labelledby='PaymentType_Label_1']");
    public final By AccessTypeField = By.xpath("//input[@aria-label='Access Type']");
    public final By NationalityField = By.xpath("//input[@aria-label='Nationality']");
    public final By CityField = By.xpath("//input[@aria-label='City']");
    public final By BillCycleField = By.xpath("//input[@aria-labelledby='Billcycle_Label_1']");



    public addAccount(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }
//    public void selectRandomOptionFromInput(By inputLocator, By optionsLocator) {
//
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        Random random = new Random();
//
//        // افتح ال dropdown
//        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(inputLocator));
//        input.click();
//
//        // هات كل الاختيارات
//        List<WebElement> options = wait.until(
//                ExpectedConditions.visibilityOfAllElementsLocatedBy(optionsLocator)
//        );
//
//        // اختار اختيار عشوائي
//        int randomIndex = random.nextInt(options.size());
//        options.get(randomIndex).click();
//    }
public void fillField(By locator, String value) {
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    field.click();         // explicitly focus the field first
    field.clear();
    field.sendKeys(value);
}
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
        FileInputStream file = new FileInputStream("C:\\Users\\NANABODEY\\IdeaProjects\\OrangeTest\\src\\main\\resources\\create_temp.xlsx");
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
        FileOutputStream out = new FileOutputStream("C:\\Users\\NANABODEY\\IdeaProjects\\OrangeTest\\src\\main\\resources\\errors.xlsx");

        for (int i = 1; i <= sheet.getLastRowNum(); i++) {

            try {
                System.out.println("Processing row: " + i);
                Row row = sheet.getRow(i);
                if (row == null) continue;
//            String Code = row.getCell(0).getStringCellValue();
//            String LandLine = row.getCell(1).getStringCellValue();
//            String phone = row.getCell(2).getStringCellValue();
//            String Name = row.getCell(3).getStringCellValue();
//            String NationalId = row.getCell(4).getStringCellValue();
//            String Address = row.getCell(5).getStringCellValue();
                DataFormatter formatter = new DataFormatter();
                String Code = formatter.formatCellValue(row.getCell(0));
                String LandLine = formatter.formatCellValue(row.getCell(1));
                String phone = formatter.formatCellValue(row.getCell(2));
                String Name = formatter.formatCellValue(row.getCell(3));
                //String NationalId = formatter.formatCellValue(row.getCell(4));
                String NationalId = new BigDecimal(row.getCell(4).toString()).toPlainString();
                String Address = formatter.formatCellValue(row.getCell(5));

                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

                /*******************************************************
                driver.findElement(nameField).clear();
                driver.findElement(nameField).sendKeys(Name);
                driver.findElement(LineOwnerField).clear();
                driver.findElement(LineOwnerField).sendKeys(faker.name().fullName());

                driver.findElement(IDTypeField).sendKeys("National ID");
                // National ID
                driver.findElement(IDField).clear();
                driver.findElement(IDField).sendKeys(NationalId);

                driver.findElement(phoneField).clear();
                driver.findElement(phoneField).sendKeys(phone);

                driver.findElement(LandLineField).clear();
                driver.findElement(LandLineField).sendKeys(LandLine);
                driver.findElement(ADDRESSField).clear();
                driver.findElement(ADDRESSField).sendKeys(Address);

                driver.findElement(ADDRESSField2).clear();
                driver.findElement(ADDRESSField2).sendKeys(faker.address().fullAddress());
                // bill cycle
                wait.until(ExpectedConditions.elementToBeClickable(BillCycleField));
                driver.findElement(BillCycleField).sendKeys("new");

                wait.until(ExpectedConditions.elementToBeClickable(NationalityField));

                driver.findElement(NationalityField).sendKeys("Kyrgyzstan");
                // Payment Type
                wait.until(ExpectedConditions.elementToBeClickable(PaymentTypeField));
                driver.findElement(PaymentTypeField).sendKeys("Postpaid");

                wait.until(ExpectedConditions.elementToBeClickable(CityField));

                driver.findElement(CityField).clear();
                driver.findElement(CityField).sendKeys(faker.country().capital());
                // access type
                wait.until(ExpectedConditions.elementToBeClickable(AccessTypeField));
                driver.findElement(AccessTypeField).clear();
                driver.findElement(AccessTypeField).sendKeys("Copper Access");

                wait.until(ExpectedConditions.elementToBeClickable(codeField));
                driver.findElement(codeField).clear();
                driver.findElement(codeField).sendKeys(Code);*/
                fillField(nameField, Name);
                fillField(LineOwnerField, faker.name().fullName());
                driver.findElement(IDTypeField).sendKeys("National ID");
                fillField(IDField, NationalId);
                fillField(LandLineField, LandLine);
                fillField(ADDRESSField, Address);
                fillField(ADDRESSField2, faker.address().fullAddress());
                fillField(BillCycleField, "RANDOM");
                fillField(PaymentTypeField, "Postpaid");
                fillField(AccessTypeField, "Copper Access");
              //  fillField(PACKAGE, Name);
                fillField(NationalityField, "");
                fillField(CityField, "CityField");
                fillField(codeField, Code);







                wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("s_1_1_45_0_Ctrl")));
                driver.findElement(By.id("s_1_1_45_0_Ctrl")).click();
                Thread.sleep(2000);

                List<String> errors = new ArrayList<>();
                try {
                    Alert alert = wait.until(ExpectedConditions.alertIsPresent());
                    String alertText = alert.getText();

                    errors.add(alertText);

                    alert.accept();


                } catch (NoAlertPresentException e) {
                    System.out.println("No alert present");
                }
                // حفظ ملف الأخطاء
                if (!errors.isEmpty()) {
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
                        fw.close();
                    }

                }


            }

              catch (Exception e) {
                e.printStackTrace();
                continue;  // 🔥 مهم علشان يكمل لباقي الصفوف
            }
            out.close();
            errorWorkbook.close();
            workbook.close();
        }
        return new HomeScreen(driver);
    }


}
