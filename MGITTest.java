package com.mycompany.seleniumdemo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class MGITTest {
    public static void main(String[] args) {
        WebDriver driver = new EdgeDriver();

        driver.get("https://mgit.ac.in/");
        System.out.println(driver.getTitle());

        driver.quit();
    }
}