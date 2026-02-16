package testng;
import java.io.File;
import java.io.IOException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
//import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

//import com.google.common.util.concurrent.Service.Listener;
@Listeners(Listener_methods.class)


public class Listener_execution {
	WebDriver d;
	@BeforeMethod
	public void setup() {
		 d =new ChromeDriver();
		 d.get("https://www.Facebook.com/");
	}
	
	@Test
	public void verifytitle() {
		Assert.assertEquals("acebook - लॉग इन किंवा साइन अप", d.getTitle());
	}
	
	@Test
	public void verifyurl() { 
		Assert.assertEquals("https://www.facebook.com/", d.getCurrentUrl());
	}
	@AfterMethod
	public void screenshotcode(ITestResult result) throws WebDriverException, IOException {
		if(ITestResult.FAILURE==result.getStatus())
		{
			TakesScreenshot ts=(TakesScreenshot)d;
			FileHandler.copy(ts.getScreenshotAs(OutputType.FILE), new File("./FailTestCases/"+result.getName()+".png"));
		}
		else if(ITestResult.SUCCESS==result.getStatus())
		{
			TakesScreenshot ts=(TakesScreenshot)d;
			FileHandler.copy(ts.getScreenshotAs(OutputType.FILE), new File("./PassTestCases/"+result.getName()+".png"));
		}
	}
	
	@AfterTest
	public void close() {
		d.quit();
	}
}
