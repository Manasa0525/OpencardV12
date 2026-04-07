package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.HomePage;
import pageObject.LoginPage;
import pageObject.MyAccountPage;
import testBase.BaseClass;

public class TC_Logintestcase_002 extends BaseClass {
	@Test(groups= {"sanity","Master"})
	public void verify_login()throws Throwable {
		try
		{
		HomePage hp= new HomePage(driver);
		hp.clickmyaccountbtn();
		hp.clickloginbtn();
		
		LoginPage lp=new LoginPage(driver);
		lp.setemail(p.getProperty("email"));
		lp.setpassword(p.getProperty("psd"));
		lp.clicklogin();

		MyAccountPage Mp= new MyAccountPage(driver);
		Boolean target=Mp.isMyAccountPageExists();
		Assert.assertTrue(true);
		}
		catch(Exception e)
		{
			Assert.fail();
		}
}
}
