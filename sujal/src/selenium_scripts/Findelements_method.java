package selenium_scripts;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Findelements_method {

	public static void main(String[] args) {
		WebDriver d=new ChromeDriver();
		d.get("https://www.tutorialspoint.com/selenium/practice/links.php");
		List<WebElement> links=d.findElements(By.tagName("a"));
		System.out.println(links.size());
		
		for(WebElement list:links)
		{
			System.out.println(list.getAttribute("href"));
		}

	}

}
