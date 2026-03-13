package demos;

import org.testng.SkipException;
import org.testng.annotations.Test;

public class Skip {

	@Test
	public void test1() {
		System.out.println("This is test case1");
	}
	@Test
	public void test2() {
		System.out.println("This is test case1");
		throw new SkipException("some reason");
	}
}
