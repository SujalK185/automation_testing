package selenium_scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Radio_Checkbox {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.get("https://demo.guru99.com/test/radio.html");
		d.findElement(By.id("vfb-7-1")).click();
		d.findElement(By.xpath("//input[@value='checkbox1']")).click();
		d.findElement(By.id("vfb-6-2")).click();
		Thread.sleep(1000);
		//d.quit();

	}

}
