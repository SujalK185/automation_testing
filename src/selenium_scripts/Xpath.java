package selenium_scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath {

	public static void main(String[] args) {
		WebDriver d=new ChromeDriver();
		d.get("https://www.saucedemo.com/v1/");
		d.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("standard_user");
		d.findElement(By.xpath("//input[@data-test='password']")).sendKeys("secret_sauce");
		d.findElement(By.xpath("//input[@value='LOGIN']")).click();
		
		

	}

}
