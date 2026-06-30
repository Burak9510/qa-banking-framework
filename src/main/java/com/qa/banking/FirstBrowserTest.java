package com.qa.banking;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstBrowserTest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://parabank.parasoft.com/parabank/index.htm");
        String title = driver.getTitle();
        System.out.println("Page title is: " + title);

        if(title.contains("ParaBank")){
            System.out.println("PASS: We are on the ParaBank page.");
        }else {
            System.out.println("FAIL:Unexpected page.");
        }
        driver.quit();
    }
}
