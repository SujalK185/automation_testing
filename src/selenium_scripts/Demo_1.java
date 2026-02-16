package selenium_scripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;

public class Demo_1 {

	public static void main(String[] args) {
		WebDriver d=new ChromeDriver();
		d.get("https://www.google.com/");
	//	WebDriver d=new FirefoxDriver();
	//	d.get("https://www.google.com/");
	//	WebDriver d=new EdgeDriver();
	//	d.get("https://www.google.com/");
		WebDriver a=new InternetExplorerDriver();
		a.get("https://www.google.com/");
		

	}

}
