package demos;

import static org.testng.Assert.assertTrue;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Assert_true {

	@Test
	public void test1() {
		boolean actres = true;
		Assert.assertTrue(actres);
	}
	
	@Test
	public void test2() {
		boolean actres = false;
		Assert.assertTrue(actres);
	}
	@Test
	
	public void test3() {
		boolean actres = false;
		Assert.assertFalse(actres);
	}
	
	@Test
	public void test4() {
		boolean actres = true;
		Assert.assertFalse(actres);
	}
}
