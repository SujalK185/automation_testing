package selenium_scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Mouse_rightclick_doubleclick {

	public static void main(String[] args) {
		WebDriver d=new ChromeDriver();
		d.get("https://demo.guru99.com/test/simple_context_menu.html");
		WebElement a=d.findElement(By.xpath("//span[text()='right click me']"));
		Actions act=new Actions(d);
		act.contextClick(a).perform();
		
		WebElement b=d.findElement(By.xpath("//button[@ondblclick='myFunction()']"));
		act.contextClick(b).perform();

	}

}
