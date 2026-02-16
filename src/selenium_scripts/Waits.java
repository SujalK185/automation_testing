package selenium_scripts;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Waits {

	public static void main(String[] args) {
		WebDriver d=new ChromeDriver();
		d.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		d.manage().window().maximize();
		
	/*	d.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		d.findElement(By.name("username")).sendKeys("Admin");
		d.findElement(By.name("password")).sendKeys("admin123");
		d.findElement(By.xpath("//button[@type='submit']")).click();  */
		
		WebDriverWait w=new WebDriverWait(d,Duration.ofSeconds(50));
		w.until(ExpectedConditions.visibilityOfElementLocated(By.name("username"))).sendKeys("Admin");
		
		WebDriverWait w1=new WebDriverWait(d,Duration.ofSeconds(40));
		w1.until(ExpectedConditions.visibilityOfElementLocated(By.name("password"))).sendKeys("admin123");
		
		w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@type='submit']"))).click();
		
	}

}
