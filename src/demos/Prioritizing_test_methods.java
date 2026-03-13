package demos;

import org.testng.annotations.Test;

public class Prioritizing_test_methods {

	@Test(priority = 1)
	public void launchapp() {
		System.out.println("launch application");
	}
	@Test(priority = 0)
	public void closeapp() {
		System.out.println("close application");
	}
}
