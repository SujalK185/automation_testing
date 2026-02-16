package selenium_practise;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Test_dropdown {

	public static void main(String[] args) {
		WebDriver d=new ChromeDriver();
		d.get("https://www.hyrtutorials.com/p/html-dropdown-elements-practice.html");
		d.manage().window().maximize();
		JavascriptExecutor js=(JavascriptExecutor)d;
		js.executeScript("window.scrollBy(0,200)");
		WebElement a=d.findElement(By.id("course"));
		Select s1=new Select(a);
		s1.selectByIndex(2);
		
		WebElement b=d.findElement(By.id("ide"));
		Select s2=new Select(b);
		s2.selectByVisibleText("NetBeans");
		
		
		

	}

}
