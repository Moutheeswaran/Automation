package batchExecution;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class m2 extends baseclass{
@Test(priority = 0)
	public void chat() {
		Reporter.log("click on chats",true);
	}
@Test(priority = 1)
	public void list() {
		Reporter.log("click on friends chat",true);
	}
@Test(priority = 2)
	public void message() {
		Reporter.log("send a message",true);
	}
@Test(priority = 3)
	public void react() {
		Reporter.log("reacting for message",true);
	}
@Test(priority = 4)
	public void remreact() {
		Reporter.log("remove the reaction",true);
	}
@Test(priority = 5)
	public void delmessage() {
		Reporter.log("unsend the message",true);
	}
@Test(priority = 6)
	public void back() {
		Reporter.log("go back to the chatlist",true);
	}
}
