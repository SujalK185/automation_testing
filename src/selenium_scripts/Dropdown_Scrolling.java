package selenium_scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown_Scrolling {

	public static void main(String[] args) {
		WebDriver d=new ChromeDriver();
		d.get("https://practice.expandtesting.com/dropdown");
		JavascriptExecutor js=(JavascriptExecutor)d;
		js.executeScript("window.scrollBy(0,400)");
		
		WebElement a=d.findElement(By.id("dropdown"));
		Select a1=new Select(a);
		a1.selectByIndex(1);
		
		WebElement b=d.findElement(By.id("elementsPerPageSelect"));
		Select b1=new Select(b);
		b1.selectByValue("50");
		
		WebElement c=d.findElement(By.id("country"));
		Select c1=new Select(c);
		c1.selectByVisibleText("Antarctica");

	}

}
