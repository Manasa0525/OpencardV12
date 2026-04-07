package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.HomePage;
import pageObject.LoginPage;
import pageObject.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC_LoginDDT  extends BaseClass{
	@Test(dataProvider = "LoginData",dataProviderClass = DataProviders.class,groups="datadriven")
	public void verify_loginDTT(String email,String password,String exp)
	{
			HomePage hp= new HomePage(driver);
			hp.clickmyaccountbtn();
			hp.clickloginbtn();
			
			LoginPage lp=new LoginPage(driver);
			lp.setemail(email);
			lp.setpassword(password);
			lp.clicklogin();

			MyAccountPage Mp= new MyAccountPage(driver);
			Boolean target=Mp.isMyAccountPageExists();
			if(exp.equalsIgnoreCase("Valid"))
			{
				if(target==true)
				{
				Mp.clicklogout();
				Assert.assertTrue(true);
				}
				else
				{
					Assert.assertTrue(false);
				}
	
				if(exp.equalsIgnoreCase("InValid"))
				{
					if(target==true)
					{
					Mp.clicklogout();
					Assert.assertTrue(false);
					}
					else
					{
						Assert.assertTrue(true);
					}
				}
			}
	

	}
}
