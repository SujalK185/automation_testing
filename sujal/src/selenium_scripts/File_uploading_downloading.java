package selenium_scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class File_uploading_downloading {

	public static void main(String[] args) {
		WebDriver d=new ChromeDriver();
		d.get("https://www.tutorialspoint.com/selenium/practice/upload-download.php");
		d.findElement(By.id("downloadButton")).click();
		d.findElement(By.id("uploadFile")).sendKeys("C:\\Gomathy\\PORTION DETAILS\\JMETER PORTION.txt");

	}

}
