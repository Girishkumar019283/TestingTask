package TaskBase;

import org.testng.annotations.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TaskLaunchWebsite {
	protected WebDriver dr;
	  
	  @BeforeMethod
	  public void setUp() {
		  dr=new ChromeDriver();
		  dr.get("https://sauce-demo.myshopify.com/account/register");
		  dr.manage().window().maximize();
	  }

	  @AfterMethod
	  public void tearDown() throws InterruptedException {
		  Thread.sleep(3000);
		  dr.quit();
	  }

	}

