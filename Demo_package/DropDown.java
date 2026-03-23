package Demo_package;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDown {
	public static void main(String[] args) {
		WebDriver wd=new ChromeDriver();
		wd.get("https://artoftesting.com/samplesiteforselenium");
		WebElement dropdown= wd.findElement(By.id("testingDropdown"));
		Select s= new Select(dropdown);
		s.selectByVisibleText("Database Testing");
		
	}

}
