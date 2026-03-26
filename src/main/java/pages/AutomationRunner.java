package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutomationRunner {


        public static void run(String excelPath, int batchSize, int retryCount, int windows) throws Exception {

            for (int w = 0; w < windows; w++) {

                new Thread(() -> {
                    try {
                        WebDriver driver = new ChromeDriver();
                      //  LoginPage login = new login(driver);
                     //   login.login(username, password);
                        AddAccountWithNOfFile add = new AddAccountWithNOfFile(driver);
                        add.ADDAccount(excelPath, batchSize, retryCount, windows);

                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }).start();
            }
        }

}
