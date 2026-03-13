package orange_HRM_Testcases;

import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import orangeHRMlibrary.Loginpage;
import utils.AppUtils;

public class AdminLoginTestWithInvalidData extends AppUtils {
	@Parameters({"uid","pwd"})
	@Test
	public void checkAdminLogin(String uid, String pwd) {

		Loginpage lp = new Loginpage();
		lp.login("abc", "xvz");
		boolean res = lp.isErrMsgDisplayed();
		Assert.assertTrue(res);

	}

}
