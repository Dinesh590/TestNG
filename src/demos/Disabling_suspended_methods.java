package demos;

import org.testng.annotations.Test;

public class Disabling_suspended_methods {
@Test
public void test1() {
	System.out.println("This is TestCase1");
}
@Test(enabled = true)

public void test2() {
	System.out.println("This is TestCase2");
}
@Test(enabled = false)
public void test3() {
	System.out.println("This is TestCase3");
}
	
}
