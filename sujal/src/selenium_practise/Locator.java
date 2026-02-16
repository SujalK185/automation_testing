package selenium_practise;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locator {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.get("https://www.tutorialspoint.com/selenium/practice/text-box.php");
		d.findElement(By.name("fullname")).sendKeys("user");
		d.findElement(By.id("email")).sendKeys("abc@gmail.com");
		d.findElement(By.id("address")).sendKeys("mumbai");
		d.findElement(By.id("password")).sendKeys("1234");
		Thread.sleep(1000);
		d.findElement(By.linkText("Selenium Tutorial")).click();
		
	
	}

}
