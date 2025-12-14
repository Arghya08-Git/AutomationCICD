package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown {
    public static void main(String[] args) {
        WebDriver driver= new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
        //dropdown with select tag-static
        WebElement staticDropdown = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
        //works only when we have select tag
        Select dropdown = new Select(staticDropdown);
        dropdown.selectByIndex(3);
        System.out.println("Selected item: " + dropdown.getFirstSelectedOption().getText());
        dropdown.selectByVisibleText("AED");
        System.out.println("Selected item: " + dropdown.getFirstSelectedOption().getText());
        dropdown.selectByValue("INR");
        System.out.println("Selected item: " + dropdown.getFirstSelectedOption().getText());
        driver.close();
    }
}
