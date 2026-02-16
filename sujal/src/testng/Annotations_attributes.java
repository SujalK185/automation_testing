package testng;

import org.testng.annotations.Test;

public class Annotations_attributes {
	@Test(priority=1,groups="sanity")
	public void setup()  {
		System.out.println("Testcase 1");
	}
	
	@Test(priority=2,groups="smoke",dependsOnMethods="setup")
	public void addtocart() {
		System.out.println("Testcase 2");
	}
	
	@Test(priority=3,description="this is verifylogin",groups="sanity")
	public void verifyLogin() {
		System.out.println("Testcase 3");
	}
	
	@Test(priority=4,enabled=false)
	public void VerifyURL() {
		System.out.println("Testcase 4");
	}
	
	@Test(priority=5,timeOut=200)
	public void AddtocartProduct() throws InterruptedException {
		Thread.sleep(2000);
		System.out.println("Testcase 5");
	}
	
	@Test(priority=6,dependsOnMethods="AddtocartProduct")
	public void logout() {
		System.out.println("Testcase 6");
	}
	

}
