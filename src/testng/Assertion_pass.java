package testng;


import org.testng.Assert;
import org.testng.annotations.Test;

public class Assertion_pass {
	@Test
	public void test1() {
		Assert.assertFalse(false);
	}
	
	@Test
	public void test2() {
		String a="java";
		String b="java";
		Assert.assertEquals(a,b );
	}
	
	@Test
	public void test3() {
		String str=null;
		Assert.assertNull(str);
	}

}
