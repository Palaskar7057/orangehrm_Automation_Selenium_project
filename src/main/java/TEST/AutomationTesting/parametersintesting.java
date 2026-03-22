package TEST.AutomationTesting;


import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class parametersintesting {

	@Parameters({"num"})  //this is value pass
	@Test
	void para(int a)
	{
		System.out.println("parameter is: "+a);
	}
	
	@Test(groups= {"smoke"})
	void add() {
		System.out.println(2+6);
	}
}
