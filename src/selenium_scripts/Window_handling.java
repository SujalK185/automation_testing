package selenium_scripts;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Window_handling {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.get("https://demo.automationtesting.in/Windows.html");
		d.manage().window().maximize();
		d.findElement(By.xpath("//button[text()='    click   ']")).click();
		System.out.println("parent window id= "+ d.getWindowHandle());
		System.out.println("child window id=" + d.getWindowHandles());
		
	Set<String>ids=d.getWindowHandles();
		Iterator<String>it=ids.iterator();
//		
//		String pid=it.next();
//		String cid=it.next();
//		Thread.sleep(1000);
//		d.switchTo().window(pid);
//		System.out.println(d.getCurrentUrl());
//		Thread.sleep(1000);
		
	/*	d.findElement(By.xpath("//a[@href='#Seperate']")).click();
		d.findElement(By.xpath("//button[@onclick='newwindow()']")).click();
		Thread.sleep(1000);
		d.switchTo().window(pid);
		Thread.sleep(1000);
		d.switchTo().window(cid);
		Thread.sleep(1000);
		d.switchTo().window(pid);   */
		
		d.findElement(By.xpath("//a[@href='#Multiple']")).click();
		d.findElement(By.xpath("//button[@onclick='multiwindow()']")).click();
		String parentid=it.next();
		String childtid=it.next();
		d.switchTo().window(childtid);
		Thread.sleep(1000);
		
		

	}

}
