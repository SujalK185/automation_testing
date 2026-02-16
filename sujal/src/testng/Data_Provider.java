package testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Data_Provider {
	
	WebDriver d;
	@BeforeMethod
	public void browserlaunch() {
		d=new ChromeDriver();
		d.get("https://www.saucedemo.com/");
		d.manage().window().maximize();
	}
	@Test(priority=1, dataProvider ="testlogin")
	public void verifyLogin(String u, String p) {
		d.findElement(By.id("user-name")).sendKeys(u);
		d.findElement(By.id("password")).sendKeys(p);
		d.findElement(By.id("login-button")).click();
	}
	@DataProvider
	public Object[][] testlogin(){
		return new Object[][] {
			{"standard_user","secret_sauce"},{"locked_out_user","secret_sauce"},
			{"problem_user","secret_sauce"},{"admin","admin123"}};
		}
	@AfterMethod
	public void close() {
		d.quit();
	
}
	

}
