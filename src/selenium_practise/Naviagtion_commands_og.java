package selenium_practise;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Naviagtion_commands_og {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.get("https://demoqa.com/");
		d.manage().window().maximize();
		d.navigate().to("https://www.facebook.com/");
		d.navigate().back();
		d.navigate().forward();
		d.navigate().refresh();
		d.close();		

	}

}
