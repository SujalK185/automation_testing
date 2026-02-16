package selenium_practise;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scrolling {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.get("https://artoftesting.com/samplesiteforselenium");
		d.manage().window().maximize();
		Thread.sleep(500);
		
		WebElement a=d.findElement(By.id("testingDropdown"));
		JavascriptExecutor js=(JavascriptExecutor)d;
		js.executeScript("arguments[0].scrollIntoView()",a);
		Thread.sleep(1000);
		WebElement b=d.findElement(By.id("fname"));
		js.executeScript("arguments[0].scrollIntoView()", b);

	}

}
