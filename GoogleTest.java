package com.mycompany.seleniumdemo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class GoogleTest {
    public static void main(String[] args) {
        WebDriver driver = new EdgeDriver();

        driver.get("https://www.google.com");
        System.out.println(driver.getTitle());

        driver.quit();
    }
}