package testng;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;


public class Cross_Browser_Testing {
	WebDriver d;
	@BeforeTest
	@Parameters("browser")
	public void setup(String b) {
		if (b.equalsIgnoreCase("chrome")) {
			d =new ChromeDriver();
		}
		else if (b.equalsIgnoreCase("firefox")) {
			d=new FirefoxDriver();
		}
		else if(b.equalsIgnoreCase("edge")) {
			d=new EdgeDriver();
		}
		else {
			System.out.println("no browser found");
		}
		d.get("https://www.facebook.com/");
	}
	
	@Test
	public void verifytitle() {
		Assert.assertEquals("Facebook - लॉग इन किंवा साइन अप", d.getTitle());
	}
	
	@Test
	public void verifyurl() {
		Assert.assertEquals("https://www.facebook.com/", d.getCurrentUrl());
	}
	
	@AfterTest
	public void close() {
		d.quit();
	}
	}
