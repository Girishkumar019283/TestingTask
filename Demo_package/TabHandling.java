package Demo_package;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class TabHandling {
	public static void main(String[] args) {
		WebDriver d= new ChromeDriver();
		d.get("https://www.google.com");
		d.switchTo().newWindow(WindowType.TAB);
		d.get("https://www.facebook.com");
	}

}
