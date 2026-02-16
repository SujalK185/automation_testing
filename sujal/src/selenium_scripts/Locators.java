package selenium_scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators {

	public static void main(String[] args) {
		WebDriver d=new ChromeDriver();
		d.get("https://www.saucedemo.com/v1/");
		/*d.findElement(By.id("user-name")).sendKeys("standard_user");
		d.findElement(By.id("password")).sendKeys("secret_sauce");
		d.findElement(By.id("login-button")).click(); 	
		
		d.findElement(By.name("user-name")).sendKeys("standard_user");
		d.findElement(By.name("password")).sendKeys("secret_sauce");
		d.findElement(By.id("login-button")).click(); 
		
		d.findElement(By.name("user-name")).sendKeys("standard_user");
		d.findElement(By.id("password")).sendKeys("secret_sauce");
		d.findElement(By.id("login-button")).click(); 	*/
		
		d.findElement(By.tagName("input")).sendKeys("standard_user");
		d.findElement(By.name("password")).sendKeys("secret_sauce");
		d.findElement(By.id("login-button")).click();
		

	}

}
