package selenium_practise;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alert_handling {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.get("https://www.hyrtutorials.com/p/alertsdemo.html");
		d.manage().window().maximize();
		Thread.sleep(1000);
		
		
		JavascriptExecutor js=(JavascriptExecutor)d;
		js.executeScript("window.scrollBy(0,250)");
		Thread.sleep(1000);
		
		d.findElement(By.id("alertBox")).click();
		Alert a1=d.switchTo().alert();
		Thread.sleep(500);
		a1.accept();
		Thread.sleep(1000);
		
		d.findElement(By.id("confirmBox")).click();
		Alert a2=d.switchTo().alert();
		Thread.sleep(500);
		a2.accept();
		
		d.findElement(By.id("promptBox")).click();
		Alert a3=d.switchTo().alert();
		a3.sendKeys("admin");
		Thread.sleep(1000);
		a3.accept();

	}

}
