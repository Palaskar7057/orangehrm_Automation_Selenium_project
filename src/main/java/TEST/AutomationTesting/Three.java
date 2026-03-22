package TEST.AutomationTesting;

import org.testng.annotations.Test;

public class Three {

	@Test(priority=0)        //this second  run after priority 0
	void one() {
		System.out.println("this is the one");
	}
	
	@Test(priority=-1)   //this frist run after priority -1
	void two() {
		System.out.println("this is the two");
	}
}



