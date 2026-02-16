package selenium_practise;



import java.io.File;
import java.io.IOException;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;

public class Practise_website {

	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver d=new ChromeDriver();
		d.get("https://artoftesting.com/samplesiteforselenium");
		d.manage().window().maximize();
		Thread.sleep(500);
		JavascriptExecutor js=(JavascriptExecutor)d;
		js.executeScript("window.scrollBy(0, 500)");
		Thread.sleep(500);
		d.findElement(By.id("fname")).sendKeys("admin");
		Thread.sleep(500);
		d.findElement(By.id("idOfButton")).click();
		Thread.sleep(500);
		WebElement a=d.findElement(By.id("dblClkBtn"));
		Thread.sleep(500);
		Actions act=new Actions(d);
		act.doubleClick(a).perform();
		Thread.sleep(500);
		Alert a1=d.switchTo().alert();
		a1.accept();
		Thread.sleep(500);
		d.findElement(By.id("male")).click();
		Thread.sleep(1000);
		js.executeScript("window.scrollBy(500, 550)");
		Thread.sleep(500);
		d.findElement(By.xpath("//input[@value='Automation']")).click();
		d.findElement(By.xpath("//input[@value='Performance']")).click();
		Thread.sleep(500);
		WebElement b=d.findElement(By.id("testingDropdown"));
		Select s1=new Select(b);
		s1.selectByIndex(1);
		Thread.sleep(500);
		d.findElement(By.xpath("//button[@onclick='generateAlertBox()']")).click();
		a1.accept();
		Thread.sleep(500);
		d.findElement(By.xpath("//button[@onclick='generateConfirmBox()']")).click();
		a1.dismiss();
		Thread.sleep(1000);
		js.executeScript("window.scrollBy(550, 560)");
		Thread.sleep(500);
		WebElement x=d.findElement(By.xpath("//img[@decoding='async']"));
		WebElement z=d.findElement(By.id("targetDiv"));
		act.dragAndDrop(x, z).perform();
		
		
		File source=((TakesScreenshot)d).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(source, new File("C:\\Users\\admin\\OneDrive\\Documents\\img2.png"));
		System.out.println("screenshot done");
		
		

	}

}
