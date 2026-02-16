package selenium_practise;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElements_Methods {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.get("https://www.facebook.com/");
		
		WebElement f=d.findElement(By.xpath("//input[@class='inputtext _55r1 _6luy']"));
		f.sendKeys("asdfg");
		Thread.sleep(1000);
		f.clear();
		f.sendKeys("admin");
		
		WebElement p=d.findElement(By.xpath("//input[@data-testid='royal-pass']"));
		p.sendKeys("1234");
		
		boolean img=d.findElement(By.xpath("//img[@class='fb_logo _8ilh img']")).isDisplayed();
		System.out.println(img);
		
		boolean password=d.findElement(By.xpath("//input[@class='inputtext _55r1 _6luy _9npi']")).isEnabled();
		System.out.println(password);
		
//	d.findElement(By.xpath("//button[@value='1']")).submit();
	
	WebElement text=d.findElement(By.xpath("//h2[text()='Facebook helps you connect and share with the people in your life.']"));
	System.out.println(text.getText());
	System.out.println(text.getTagName());
	System.out.println(text.getCssValue("font-style"));
	
	WebElement b=d.findElement(By.xpath("//button[@value='1']"));
	System.out.println(b.getText());
	System.out.println(b.getSize());
	System.out.println(b.getAttribute("class"));
	System.out.println(b.getCssValue("font-size"
			+ ""));
		
		 

	}

}
