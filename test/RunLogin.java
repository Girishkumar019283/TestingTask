package test;

import org.testng.annotations.Test;

import Base1.LaunchWebsite;
import Pages.LoginPage;

public class RunLogin extends LaunchWebsite{
  @Test
  public void run() {
	  LoginPage lp=new LoginPage(dr);
	  lp.enterUserName("abcd");
	  lp.enterPassword("23455");
  }
}
