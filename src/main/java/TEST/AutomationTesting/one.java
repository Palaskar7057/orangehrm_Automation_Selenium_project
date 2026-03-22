package TEST.AutomationTesting;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class one {

	@Test
	void show() {
      ChromeDriver driver=new ChromeDriver();
      driver.manage().window().maximize();
      driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	  driver.findElement(By.name("username")).sendKeys("Ganesh");
	  driver.findElement(By.name("password")).sendKeys("Ganesh@123");
	  
	  
	}
	
	
}


//
//<?xml version="1.0" encoding="UTF-8"?>
//<!DOCTYPE suite SYSTEM "https://testng.org/testng-1.0.dtd">
//<suite name="Suite">
//  <test thread-count="5" name="Test">
//    <classes>
//     <class name="TEST.AutomationTesting.AppTest"/> 
//      <class name="TEST.AutomationTesting.one"></class>
//      <class name="TEST.AutomationTesting.Three"></class>
//      <class name="TEST.AutomationTesting.Two"></class>
//    </classes>
//  </test> <!-- Test -->
//</suite> <!-- Suite -->    //=> run all the class so use 




