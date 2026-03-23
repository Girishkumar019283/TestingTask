package Demo_package;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class AfterDemo {
	public static void main(String[] args) throws InterruptedException {
		WebDriver d= new ChromeDriver();
		d.get("https://artoftesting.com/samplesiteforselenium");
		WebElement button=d.findElement(By.xpath("//button[@onclick='generateAlertBox()']"));
		button.click();
		Alert al=d.switchTo().alert();
		Thread.sleep(4000);
		al.accept();
	}

}
