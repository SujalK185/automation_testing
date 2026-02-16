package selenium_practise;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Webdriver_3 {

	public static void main(String[] args) {
		WebDriver d=new FirefoxDriver();
		d.get("https://www.guru99.com/");
		System.out.println(d.getTitle());
		System.out.println(d.getCurrentUrl());
		System.out.println(d.getPageSource());
		d.close();

	}

}
