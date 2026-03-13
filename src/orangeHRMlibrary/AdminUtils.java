package orangeHRMlibrary;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import utils.AppUtils;

public class AdminUtils extends AppUtils {

	String adminuid = "Admin";
	String adminpwd = "Qedge123!@#";

	Loginpage lp;

	@BeforeTest
	public void adminLogin() {

		lp = new Loginpage();
		lp.login(adminuid, adminpwd);
	}

	@AfterTest
	public void adminLogout() {
		lp.logout();
	}

}
