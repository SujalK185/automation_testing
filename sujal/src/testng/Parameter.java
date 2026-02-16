package testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Parameter {
	
	WebDriver d;
	@BeforeTest
	public void browserlaunch() {
		d=new ChromeDriver();
		d.get("https://www.saucedemo.com/");
		d.manage().window().maximize();
	}
	
	@Test(priority=1)
	@Parameters({"uname","password"})
	public void verifyLogin(String u,String p)
	{
		d.findElement(By.id("user-name")).sendKeys(u);
		d.findElement(By.id("password")).sendKeys(p);
		d.findElement(By.id("login-button")).click();
	}
	
	@AfterTest
	public void quit() {
	//	d.quit();
	}

}
