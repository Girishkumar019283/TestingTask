package TaskTest;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import Pages.LoginPage;
import TaskBase.TaskLaunchWebsite;
import TaskPages.TaskLoginPage;


public class TaskRunLogic extends TaskLaunchWebsite {
		  @Test
		  public void run() throws InterruptedException {
			  TaskLoginPage lpt=new TaskLoginPage(dr);
			  Thread.sleep(3000);
			  lpt.enterFirstname("Girish");
			  lpt.enterLastname("Kumar");
			  lpt.enterEmail("girish@gmail");
			  lpt.enterPassword("1234");
			  
		  }
}
