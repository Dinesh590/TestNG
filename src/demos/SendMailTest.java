package demos;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import utils.AppUtils;

public class SendMailTest extends AppUtils {
	@Parameters({"emailid","sub"})
@Test
	public void sendMail(String email, String sub) {
		System.out.println("Mail Sent to"+ email+"with the subject "+"Test Mail"+ sub);
	}
}
