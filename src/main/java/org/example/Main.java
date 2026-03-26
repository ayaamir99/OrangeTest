package org.example;

import pages.AutomationRunner;

import java.util.Scanner;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
//
//        System.out.print("Enter number of tabs: ");
//        int threads = sc.nextInt();
//
//        List<UserData> allData = readExcel("data.xlsx");
//
//        System.out.println("Total: " + allData.size());
//
//        WebDriver driver = login();
//
//        BufferedWriter errorWriter = new BufferedWriter(new FileWriter("errors.txt"));
//
//        AtomicInteger success = new AtomicInteger(0);
//        AtomicInteger errors = new AtomicInteger(0);
//
//        ExecutorService executor = Executors.newFixedThreadPool(threads);
//
//        int chunkSize = (int) Math.ceil((double) allData.size() / threads);
//
//        for (int i = 0; i < threads; i++) {
//            int start = i * chunkSize;
//            int end = Math.min(start + chunkSize, allData.size());
//
//            if (start >= end) break;
//
//            List<UserData> subList = allData.subList(start, end);
//
//            executor.execute(new Worker(subList, driver, errorWriter, success, errors));
//        }
//
//        executor.shutdown();
//        executor.awaitTermination(1, TimeUnit.HOURS);
//
//        errorWriter.close();
//
//        System.out.println("=================================");
//        System.out.println("✅ Success: " + success.get());
//        System.out.println("❌ Errors: " + errors.get());
//
//        driver.quit();
    }
}