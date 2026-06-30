package com.qa.banking;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstBrowserTest {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://parabank.parasoft.com/parabank/index.htm");
        String title = driver.getTitle();
        System.out.println("Page title is: " + title);

        if(title.contains("ParaBank")){
            System.out.println("PASS: We are on the ParaBank page.");
        }else {
            System.out.println("FAIL:Unexpected page.");
        }

        WebElement usernameField = driver.findElement(By.name("username"));
        WebElement passwordField = driver.findElement(By.name("password"));

        usernameField.sendKeys("john");
        passwordField.sendKeys("demo");

        System.out.println("Typed username and password into the login form");

        WebElement loginButton = driver.findElement(By.cssSelector("input[value= 'Log In']"));
        loginButton.click();

        System.out.println("Clicked login button.");

        Thread.sleep(3000);

        String afterLoginTitle = driver.getTitle();
        System.out.println("Page title after login: " + afterLoginTitle);

        driver.quit();
    }
}
