 package selenium_scripts;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Screenshot {

	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver d=new ChromeDriver();
		d.get("https://www.facebook.com/");
		File source=((TakesScreenshot)d).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(source,new File("C:\\Users\\admin\\OneDrive\\Documents\\img.png"));
		System.out.println("screenshot taken");
		Thread.sleep(1000);
		d.quit();

	}

}
