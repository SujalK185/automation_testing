package testng;

import org.testng.annotations.Test;

public class Demo_1 {
	
	@Test
	public void setup() {
		System.out.println("this is testcase 1");
	}
	
	@Test
	public void verifytitle() {
		System.out.println("this is testcase 2"
				+ "");
	}
	
	@Test
	public void verifyurl() {
		System.out.println("this is testcase 3");
	}

}
