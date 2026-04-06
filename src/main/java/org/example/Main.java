package org.example;

import org.testng.TestNG;
import org.testng.xml.XmlClass;
import org.testng.xml.XmlSuite;
import org.testng.xml.XmlTest;
import pages.AutomationRunner;

import java.util.Collections;
import java.util.Scanner;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) throws Exception {
//        TestNG testng = new TestNG();
//        testng.setTestSuites(Collections.singletonList("app/testng.xml"));
//        testng.run();
        System.out.println("Starting OrangeTest Automation...");

        // ── Step 1: Run Login Test ──────────────────
        System.out.println("\n>>> Running Login Test...");
        runTest("LoginSuite", "com.orangetest.LoginTest");
        System.out.println("\n✅ All tests finished!");

    }
    private static void runTest(String suiteName, String className) {
        try {
            TestNG testng = new TestNG();
            XmlSuite suite = new XmlSuite();
            suite.setName(suiteName);

            XmlTest test = new XmlTest(suite);
            test.setName(suiteName + "_Test");
            test.setClasses(Collections.singletonList(new XmlClass(className)));

            testng.setXmlSuites(Collections.singletonList(suite));
            testng.run();
        } catch (Exception e) {
            System.out.println("Error running " + className + ": " + e.getMessage());
        }
    }
}