package selenium_scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Mouse_dragdrop_clickhold {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.get("https://demo.automationtesting.in/Static.html");
		WebElement a=d.findElement(By.id("angular"));
		WebElement b=d.findElement(By.id("droparea"));
		Actions act=new Actions(d);
		act.dragAndDrop(a, b).perform();
		Thread.sleep(700);
		
		WebElement c=d.findElement(By.id("node"));
		act.dragAndDrop(c, b).perform();
		
		WebElement s=d.findElement(By.id("mongo"));
		act.clickAndHold(s).release(b).perform();

	}

}
