package testng;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Assertion_fail {
	@Test
	public void test1() {
		Assert.assertFalse(true);
	}
	
	@Test
	public void test2() {
		String a="java";
		String b="JAVA";
		Assert.assertEquals(a,b );
	}
	
	@Test
	public void test3() {
		String str=null;
		Assert.assertNotNull(str);
	}


}
