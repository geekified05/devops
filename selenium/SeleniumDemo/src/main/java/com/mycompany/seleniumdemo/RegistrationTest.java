package com.mycompany.seleniumdemo;

import org.openqa.selenium.*;
import org.openqa.selenium.edge.EdgeDriver;

public class RegistrationTest {
    public static void main(String[] args) {
        WebDriver driver = new EdgeDriver();

        driver.get("file:///C:/Registration/index.html");

        driver.findElement(By.id("name")).sendKeys("Rahul");
        driver.findElement(By.id("email")).sendKeys("test@gmail.com");
        driver.findElement(By.id("password")).sendKeys("12345");

        driver.findElement(By.id("submit")).click();

        String result = driver.findElement(By.id("result")).getText();

        if(result.equals("Registration Successful"))
            System.out.println("PASS");
        else
            System.out.println("FAIL");

        driver.quit();
    }
}