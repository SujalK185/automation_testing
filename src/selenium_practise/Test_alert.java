package selenium_practise;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Test_alert {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.get("https://www.tutorialspoint.com/selenium/practice/alerts.php");
		d.manage().window().maximize();
		d.findElement(By.xpath("//button[@onclick='showAlert()']")).click();
		Thread.sleep(1000);
		Alert a1=d.switchTo().alert();
		a1.accept();
		Thread.sleep(1000);
		
	
		
		d.findElement(By.xpath("//button[@onclick='myMessage()']")).click();
		WebDriverWait wait=new WebDriverWait(d,Duration.ofSeconds(30));
		
		wait.until(ExpectedConditions.alertIsPresent());
		Thread.sleep(1000);
		Alert a2=d.switchTo().alert();
		a2.accept(); 
		
		d.findElement(By.xpath("//button[@onclick='myDesk()']")).click();
		Thread.sleep(500);
		a1.dismiss();
		Thread.sleep(500);
		
		d.findElement(By.xpath("//button[@onclick='myPromp()']")).click();
		Alert a3=d.switchTo().alert();
		a3.sendKeys("admin");
		Thread.sleep(1000);
		a3.accept();
		Thread.sleep(1000);
		
		

	}

}
