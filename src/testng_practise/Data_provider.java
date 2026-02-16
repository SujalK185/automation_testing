package testng_practise;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Data_provider {
	WebDriver d;
	@BeforeMethod
	public void BrowserLaunch() throws InterruptedException {
		d=new ChromeDriver();
		d.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		d.manage().window().maximize();
		Thread.sleep(700);
	}
	@Test(priority=1, dataProvider="testlogin")
	public void data(String a,String b) throws InterruptedException {
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));

		d.findElement(By.name("username")).sendKeys(a);
		d.findElement(By.name("password")).sendKeys(b);
		d.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(700);
	}
	@DataProvider
	public Object[][] testlogin(){
		return new Object[][] {
			{"Admin","admin123"},{"user","user123"},{"student","student123"}};
		}
	
	@AfterMethod
	public void close() {
		d.quit();
		
	}

}
