package demos;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Assertions_equals {

	@Test
	public void test1() {
		String exptitle = "Google";
		String acttitle = "google";
		Assert.assertEquals(acttitle, exptitle.toLowerCase());
	}
	
	@Test
	public void test2()
	{
		
			String exptitle = "Google";
			String acttitle = "Gmail";
			Assert.assertEquals(acttitle, exptitle);
	}
	
}
