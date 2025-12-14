package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class Practice_Assignment {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver= new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/loginpagePractise/");
        driver.manage().window().maximize();
        //Thread.sleep(3000);
        driver.findElement(By.id("usertype")).click();
        //driver.switchTo().alert().accept();
        driver.findElement(By.id("username")).sendKeys("rahulshettyacademy");
        driver.findElement(By.id("password")).sendKeys("learning");
        driver.findElement(By.id("terms")).click();
        driver.findElement(By.id("signInBtn")).click();
        WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.partialLinkText("Checkout")));
        System.out.println(driver.getTitle());
        List<WebElement> product= driver.findElements(By.cssSelector(".card-footer"));
        for(int i=0;i<product.size();i++)
        {
            product.get(i).click();
        }
        driver.findElement(By.partialLinkText("Checkout")).click();
        //driver.findElement(By.cssSelector((".btn.btn-success"))).click();
        driver.close();
    }
}
