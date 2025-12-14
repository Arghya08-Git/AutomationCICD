package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.util.List;

public class Practice_Tables {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,500)", "");
        List<WebElement> columns=driver.findElements(By.cssSelector(".table-display th"));
        System.out.println("Number of rows: "+columns.size());
        List<WebElement> rows=driver.findElements(By.cssSelector(".table-display tr"));
        System.out.println("Number of columns: "+(rows.size()-1));
        List<WebElement> row2=driver.findElements(By.cssSelector(".table-display tr:nth-child(3)"));
        for(int i=0;i<row2.size();i++) {

            System.out.println("Elements in 2nd row: "+row2.get(i).getText());
        }
        driver.close();
    }
}
