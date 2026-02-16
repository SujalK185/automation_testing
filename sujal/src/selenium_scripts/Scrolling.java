package selenium_scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scrolling {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.get("https://demo.automationtesting.in/Register.html");
		d.manage().window().maximize();
		
		WebElement a=d.findElement(By.id("submitbtn"));
		JavascriptExecutor js=(JavascriptExecutor)d;
		js.executeScript("arguments[0].scrollIntoView();", a);
		Thread.sleep(800);
		WebElement b=d.findElement(By.xpath("//img[@alt='image not displaying']"));
		js.executeScript("arguments[0].scrollIntoView();", b);
		

	}

}
