package selenium_practise;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Navigation_commands {

	public static void main(String[] args) {
		WebDriver d=new ChromeDriver();
		d.get("https://demoqa.com/");
	    System.out.println(d.getTitle());
	    System.out.println(d.getCurrentUrl());
	System.out.println(   d.getPageSource());
	d.close();
	
	   
	

	}

}
