package selenium_scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSS_selector {

	public static void main(String[] args) {
		WebDriver d=new ChromeDriver();
		d.get("https://www.saucedemo.com/v1/");
		d.findElement(By.cssSelector("input#user-name")).sendKeys("standard_user");
		d.findElement(By.cssSelector("input[placeholder=Password")).sendKeys("secret_sauce");
//		d.findElement(By.cssSelector("input.btn_action")).click();
		d.findElement(By.cssSelector("input.btn_action[id=login-button")).click();

	}

}
