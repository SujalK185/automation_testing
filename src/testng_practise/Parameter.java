package testng_practise;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Parameter {
	WebDriver d;
	@BeforeTest
	public void BrowserLaunch() 
	{
		d=new ChromeDriver();
		d.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		d.manage().window().maximize();
		
	}
	
	@Test(priority=1)
	@Parameters({"uname","password"})
	public void data(String a,String b) 
	{
	d.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
		d.findElement(By.name("username")).sendKeys(a);
		d.findElement(By.name("password")).sendKeys(b);
		d.findElement(By.xpath("//button[@type='submit']")).click();
	}

}
