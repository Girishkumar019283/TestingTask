package Demo_package;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Navigate_page {
	public static void main(String[] args) throws InterruptedException {
		WebDriver wd=new ChromeDriver();
		wd.get("https://codeshare.io/");
		Thread.sleep(3000);
		wd.get("https://mail.changepond.com/aurora9/");
		Thread.sleep(3000);
		wd.navigate().back();
		wd.navigate().forward();
		wd.navigate().refresh();
		
	}

}
