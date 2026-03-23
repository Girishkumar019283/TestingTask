package Demo_package;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PracticeTestAutomation {
	public static void main(String[] args) {
		WebDriver d=new ChromeDriver();
		d.get("https://practicetestautomation.com/practice-test-login/");
		d.manage().window().maximize();
		WebElement username=d.findElement(By.id("username"));
		username.click();
		username.sendKeys("Student");
//		WebElement password=d.findElement(By.id("password"));
//		password.click();
//		password.sendKeys("Password123");
//		WebElement button=d.findElement(By.id("submit"));
//		button.click();
//		WebElement errormsg=d.findElement(By.id("error"));
//		String s=errormsg.getText();
//		System.out.println(s);
		String s1=username.getAttribute("value");
		System.out.println(s1);
		System.out.println(username.getTagName());
		System.out.println(username.getSize());
		System.out.println(username.isDisplayed());
		System.out.println(username.isEnabled());
		System.out.println(username.isSelected());
	}
}
