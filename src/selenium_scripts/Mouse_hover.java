package selenium_scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Mouse_hover {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.get("https://demoqa.com/menu");
		d.manage().window().maximize();
		
		JavascriptExecutor js=(JavascriptExecutor)d;
		js.executeScript("window.scrollBy(0, 350)");
		
		WebElement a=d.findElement(By.xpath("//a[text()='Main Item 2']"));
		Actions act=new Actions(d);
		act.moveToElement(a).perform();
		Thread.sleep(1000);
		WebElement b=d.findElement(By.xpath("//a[text()='SUB SUB LIST »']"));
		act.moveToElement(b).perform();

	}

}
