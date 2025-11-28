package pratice;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(genericUtility.ListenersImplementation.class)
public class TestNGPratice {
	
	@Test(priority=1,dependsOnMethods= {"deleteUser","modifyUser"})
	public void createUser(){
		System.out.println("User is Created");
	}
	
	@Test()
	public void modifyUser() {
		System.out.println("User is Modify");
	}
	@Test()
	public void deleteUser() {
		System.out.println("User is Deleted");
	}
}
 