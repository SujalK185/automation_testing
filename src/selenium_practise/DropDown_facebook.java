package selenium_practise;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDown_facebook {

	public static void main(String[] args) {
		WebDriver d=new ChromeDriver();
		d.get("https://www.facebook.com/r.php?entry_point=login");
		d.findElement(By.name("firstname")).sendKeys("admin");
		d.findElement(By.name("lastname")).sendKeys("user");
		
		WebElement a=d.findElement(By.id("day"));
		Select a1=new Select(a);
		a1.selectByValue("18");		
		WebElement b=d.findElement(By.id("month"));
		Select b1=new Select(b);
		b1.selectByIndex(4);
		WebElement c=d.findElement(By.id("year"));
		Select c1=new Select (c);
		c1.selectByVisibleText("2004");
		
		d.findElement(By.xpath("//input[@value='2']")).click();
		d.findElement(By.name("reg_email__")).sendKeys("123456");
		d.findElement(By.id("password_step_input")).sendKeys("abcd");
	//	d.close();		
		
		
		

	}

}
