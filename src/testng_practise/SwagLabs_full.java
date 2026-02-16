package testng_practise;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class SwagLabs_full {
	
	WebDriver d;
	@Test(priority=1)
	public void browserlaunch() {
		d=new ChromeDriver();
		d.get("https://www.saucedemo.com/");
		d.manage().window().maximize();
	}
	
	@Test(priority=2)
	public void login() {
		d.findElement(By.id("user-name")).sendKeys("standard_user");
		d.findElement(By.id("password")).sendKeys("secret_sauce");
		d.findElement(By.id("login-button")).click();
	}
	
	@Test(priority=3)
	public void filter() throws InterruptedException {
	WebElement a=d.findElement(By.xpath("//select[@data-test='product-sort-container']"));
	a.click();
	Select s1=new Select(a);
	s1.selectByIndex(2);
	Thread.sleep(1000);
	}
	
	@Test(priority=4)
	public void addtocart() throws InterruptedException {
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
		d.findElement(By.name("add-to-cart-sauce-labs-onesie")).click();
		Thread.sleep(1000);
	}
	
	@Test(priority=5)
	public void cart() throws InterruptedException {
		d.findElement(By.xpath("//a[@data-test='shopping-cart-link']")).click();
		Thread.sleep(1000);
	}
	
	@Test(priority=6)
	public void checkout() throws InterruptedException {
		d.findElement(By.id("checkout")).click();
		Thread.sleep(1000);
	}
	
	@Test(priority=7)
	public void data() throws InterruptedException {
		d.findElement(By.id("first-name")).sendKeys("user");
		d.findElement(By.id("last-name")).sendKeys("admin");
		d.findElement(By.id("postal-code")).sendKeys("101010");
		Thread.sleep(1000);
	}
	
	@Test(priority=8)
	public void proceed() throws InterruptedException {
		d.findElement(By.id("continue")).click();
		Thread.sleep(1000);
	}
	
	@Test(priority=9)
	public void finish() throws InterruptedException {
		d.findElement(By.id("finish")).click();
		Thread.sleep(1000);
	}
	
	@Test(priority=10)
	public void backtohome() throws InterruptedException {
		d.findElement(By.id("back-to-products")).click();
		Thread.sleep(1000);
	}
	
	@Test(priority=11)
	public void logout() throws InterruptedException {
		d.findElement(By.id("react-burger-menu-btn")).click();
		d.findElement(By.id("logout_sidebar_link")).click();
		Thread.sleep(1000);
	}

}
