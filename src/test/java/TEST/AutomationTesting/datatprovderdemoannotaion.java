package TEST.AutomationTesting;

import org.testng.annotations.Test;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.DataProvider;

public class datatprovderdemoannotaion {

  @Test(dataProvider = "data")
  public void f(String user, String pass)  {

      // Correct driver setup (for Edge)
      System.setProperty("webdriver.chrome.driver",
              "D:\\STS_NEW\\AutomationTesting\\driverresource\\chromedriver.exe");

      EdgeDriver driver = new EdgeDriver();

      driver.manage().window().maximize();
      
     
      driver.get("https://www.saucedemo.com/");
      
      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

      
      driver.findElement(By.id("user-name")).sendKeys(user);
      driver.findElement(By.id("password")).sendKeys(pass);

      driver.findElement(By.id("login-button")).click();

      driver.findElement(By.id("react-burger-menu-btn")).click();
      driver.findElement(By.id("logout_sidebar_link")).click();

      driver.quit();
  }

  @DataProvider
  public Object[][] data() {
    return new Object[][] {
      { "standard_user", "secret_sauce" },
      { "problem_user", "secret_sauce" }
    };
  }
}