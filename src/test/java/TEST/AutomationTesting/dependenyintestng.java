package TEST.AutomationTesting;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class dependenyintestng {
ChromeDriver driver;

    @Test(groups= {"smoke"})
	void login_test() {
		
		driver=new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
	    driver.findElement(By.tagName("button")).click();
	}
	@Test(dependsOnMethods= {"login_test"})   //until and ulessnot run the method because the depends on login_test 
	void dashboard_test() {
		System.out.println("currenturl: " +driver.getCurrentUrl());
		System.out.print("title: "+driver.getTitle());
		driver.close();
	}

}