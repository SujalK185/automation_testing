package selenium_scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Linktext_partial_linktext {

	public static void main(String[] args) {
		WebDriver d=new ChromeDriver();
		d.get("https://www.google.com/");
		d.findElement(By.linkText("Gmail")).click();
		d.navigate().back();
		d.findElement(By.partialLinkText("Images")).click();

	}

}
