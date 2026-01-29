package batchExecution;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
@Listeners(generic.ListenerImplementation.class)
public class m1 extends baseclass{
@Test(priority = 0)
	public void un() {
		Reporter.log("Enter un",true);
	}
@Test(priority = 1)
	public void pwd() {
		Reporter.log("Enter pwd",true);
	}
@Test(priority = 2)
    public void login() {
    	Reporter.log("login successfull",true);
    }
@Test(priority = 3)
    public void homep() {
	    Reporter.log("home",true);
    }
}
