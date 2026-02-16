package selenium_scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Webelements_Methods {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.get("https://demo.automationtesting.in/Register.html");
		WebElement firstname=d.findElement(By.xpath("//input[@ng-model='FirstName']"));
		firstname.sendKeys("asdfg");
		Thread.sleep(1000);
		firstname.clear();
		firstname.sendKeys("admin");
		
	boolean	img=d.findElement(By.xpath("//img[@alt='image not displaying']")).isDisplayed();
	System.out.println(img);
	
	boolean lastname=d.findElement(By.xpath("//input[@placeholder='Last Name']")).isEnabled();
	System.out.println(lastname);
	
	boolean x=d.findElement(By.xpath("//input[@value='Male']")).isSelected();
	System.out.println(x);
	
	WebElement text=d.findElement(By.xpath("//label[text()='Full Name* ']"));
	System.out.println(text.getText());
	System.out.println(text.getTagName());
	System.out.println(text.getAttribute("class"));
	System.out.println(text.getSize());
	System.out.println(text.getCssValue("font-style"));
	System.out.println(text.getCssValue("font-size"));
	
	Thread.sleep(1000);
//	d.quit();

	}

}
