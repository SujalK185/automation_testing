package testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class SwagLabs_example {
	
	WebDriver d;
	@BeforeTest
	public void browserlaunch() {
		d=new ChromeDriver();
		d.get("https://www.saucedemo.com/");
		d.manage().window().maximize();
	}
	
	@Test(priority=1)
	public void verifyLogin() {
		d.findElement(By.id("user-name")).sendKeys("standard_user");
		d.findElement(By.id("password")).sendKeys("secret_sauce");
		d.findElement(By.id("login-button")).click();
	}
	
	@Test(priority=2)
	public void verifyurl() {
	//	String url="https://www.saucedemo.com/inventory.html";
		String url="https://www.saudemo.com/inventory.html";
		String url2=d.getCurrentUrl();
		Assert.assertEquals(url, url2);
		if(url.equals(url2))
		{
			System.out.println("same");
		}
		else
		{
			System.out.println("not same");
		}
	}
	@Test(priority=3)
	public void verifytitle() {
	//	String title="Swag Labs";
		String title="Swags Labs";
		String title2=d.getTitle();
		Assert.assertEquals(title, title2);
		if(title.equals(title2))
		{
			System.out.println("same title");
		}
		else
		{
			System.out.println("not same title");
		}
	}
	@Test(priority=4)
	public void dropdown()  {
		WebElement a=d.findElement(By.xpath("//select[@data-test='product-sort-container']"));
		Select s=new Select(a);
		s.selectByIndex(2);
		
	}
	
	@AfterTest
	public void close() {
		d.quit();
	}
	
}
