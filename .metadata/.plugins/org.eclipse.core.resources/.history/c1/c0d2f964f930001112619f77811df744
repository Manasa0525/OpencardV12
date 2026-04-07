package testcases;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageObject.HomePage;
import pageObject.Registrationform;
import testBase.BaseClass;


public class TC_AccountRegisteration_001  extends BaseClass{
	@Test(groups= {"regression","Master"})
	public void vertifyregistation() throws Throwable
	{
		HomePage hp = new HomePage(driver);
		hp.clickmyaccountbtn();
		hp.clickregistorbtn();
		Registrationform rf= new Registrationform(driver);
		rf.setFirstname(randomestring());
		rf.setlastname(randomestring());
		rf.setemail(randomestring()+"@gmail.com");
		rf.settelephone(randomnumber());
		String password = randomealphanumeric();
		rf.setpassword(password);
		rf.setconfirmpassword(password);
		rf.newletter();
		rf.policybtn();
		rf.continuebtn();
		String cngmg = rf.message();
		Assert.assertEquals(cngmg, "Your Account Has Been Created!");
	}


}
