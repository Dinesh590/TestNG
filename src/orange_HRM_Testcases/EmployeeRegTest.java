package orange_HRM_Testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import orangeHRMlibrary.AdminUtils;
import orangeHRMlibrary.Employee;
import utils.AppUtils;

public class EmployeeRegTest extends AdminUtils {
	
	@Test
	public void checkEmpReg() {
		
		Employee emp= new Employee();
		boolean res = emp.addEmployee("Richards", "John");
		Assert.assertTrue(res);
		
		
	}

}
