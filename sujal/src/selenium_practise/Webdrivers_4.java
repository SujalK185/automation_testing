package selenium_practise;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Webdrivers_4 {

	public static void main(String[] args) {
		WebDriver d=new FirefoxDriver();
		d.get("https://www.saucedemo.com/");
		System.out.println(d.getTitle());
		System.out.println(d.getCurrentUrl());
		System.out.println(d.getPageSource());

	}

}
