package orange_HRM_Testcases;

import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import orangeHRMlibrary.Loginpage;
import utils.AppUtils;

public class AdminLoginTestwithValidData extends AppUtils {

	@Parameters({"adminuid", "adminpwd"})
@Test
public void checkAdminLogin(String uid, String pwd) {
	
	Loginpage lp = new Loginpage();
	//lp.login("Admin", "Qedge123!@#");
	lp.login(uid, pwd);
	boolean res = lp.isAdminModuleDisplayed();
	Assert.assertTrue(res);
	lp.logout();
}
	
}
