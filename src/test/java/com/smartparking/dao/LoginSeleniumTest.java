package com.smartparking.dao;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginSeleniumTest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();
            driver.get("http://localhost:8081/SmartParking/login.jsp");

            WebElement emailField = driver.findElement(By.name("email"));
            WebElement passwordField = driver.findElement(By.name("password"));
            WebElement loginButton = driver.findElement(By.cssSelector("button[type='submit']"));

            emailField.sendKeys("testuser@example.com");
            passwordField.sendKeys("password123");
            loginButton.click();

            Thread.sleep(2000);

            String currentUrl = driver.getCurrentUrl();
            System.out.println("Current URL after login: " + currentUrl);

            if (currentUrl.contains("userDashboard.jsp")) {
                System.out.println("✅ User login successful!");
            } else if (currentUrl.contains("adminDashboard.jsp")) {
                System.out.println("✅ Admin login successful!");
            } else {
                System.out.println("❌ Login failed or invalid credentials!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}
