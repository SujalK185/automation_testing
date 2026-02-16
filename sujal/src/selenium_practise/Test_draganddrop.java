package selenium_practise;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Test_draganddrop {

	public static void main(String[] args) {
		WebDriver d=new ChromeDriver();
		d.get("https://the-internet.herokuapp.com/drag_and_drop");
		d.manage().window().maximize();
		WebElement a=d.findElement(By.id("column-a"));
		WebElement b=d.findElement(By.id("column-b"));
		Actions a1=new Actions(d);
	//	a1.dragAndDrop(a, b).perform();
		
		a1.clickAndHold(a).release(b).perform();
		System.out.println("done");

	}

}
