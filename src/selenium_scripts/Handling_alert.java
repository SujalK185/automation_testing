package selenium_scripts;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handling_alert {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.get("https://demo.automationtesting.in/Alerts.html");
		d.findElement(By.xpath("//a[@href='#OKTab']")).click();
		d.findElement(By.xpath("//button[@onclick='alertbox()']")).click();
		Alert a1=d.switchTo().alert();
		a1.accept();
		Thread.sleep(1000);
		
		d.findElement(By.xpath("//a[@href='#CancelTab']")).click();
		d.findElement(By.xpath("//button[@onclick='confirmbox()']")).click();
		Alert a2=d.switchTo().alert();
		a2.dismiss();
		Thread.sleep(1000);
		
		d.findElement(By.xpath("//a[@href='#Textbox']")).click();
		d.findElement(By.xpath("//button[@onclick='promptbox()']")).click();
		Alert a3=d.switchTo().alert();
		a3.sendKeys("admin");
		Thread.sleep(1000);
		System.out.println(a1.getText());
		Thread.sleep(1000);
		a1.accept();
		Thread.sleep(10000);

	}

}
