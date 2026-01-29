package batchExecution;

import java.security.PublicKey;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class m3 extends baseclass{
@Test(priority = 0)
	public void chats() {
		Reporter.log("chatlist",true);
	}
@Test(priority = 1)
	public void back() {
		Reporter.log("go back",true);
	}
@Test(priority = 2)
	public void home() {
		Reporter.log("homepage is displayed",true);
	}
@Test(priority = 3)
	public void profile() {
		Reporter.log("go to profile",true);
	}
@Test(priority = 4)
	public void scroll() {
		Reporter.log("scroll till logout",true);
	}
@Test(priority = 5)
	public void click() {
		Reporter.log("click on logout",true);
	}
@Test(priority = 6)
	public void confirm() {
		Reporter.log("confirm to logout",true);
	}
@Test(priority = 7)
	public void login() {
		Reporter.log("login page is displayed",true);
	}
}
