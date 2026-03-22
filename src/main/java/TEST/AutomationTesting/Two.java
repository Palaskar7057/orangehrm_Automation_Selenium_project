package TEST.AutomationTesting;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterGroups;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeGroups;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Two {

	@Test
	void A() {
		System.out.println("Test ");
	}
	
	@AfterTest
	void B() {
		System.out.println("AfterTest");
	}
	
	
	@BeforeTest
	void C() {
		System.out.println("BeforeTest");
	}
	
	@BeforeSuite
	void D() {
		System.out.println("BeforeSuite");
	}
	
	@AfterSuite
	void E() {
		System.out.println("AfterSuite");
	}
	
	
	@AfterClass
	void F() {
		System.out.println("AfterClass");
	}
	
	
	@BeforeClass
	void G(){
		System.out.println("BeforeClass");
	}
	
	
	
	@AfterMethod
	void H() {
		System.out.println("AfterMethod");
	}
	
	@BeforeMethod
	void I() {
		System.out.println("BeforeMethod");
	}
	
	
	@BeforeGroups
	void J() {
		System.out.println("BeforeGroup");
	}
	
	@AfterGroups
	void K() {
		System.out.println("AfterGroup");
	}
	
	
}




//
//@BeforeSuite – Runs before the entire test suite
//
//@AfterSuite – Runs after the entire test suite
//
//@BeforeTest – Runs before any test method in a <test> tag
//
//@AfterTest – Runs after all test methods in a <test> tag
//
//@BeforeClass – Runs before the first method of the current class
//
//@AfterClass – Runs after all methods of the current class
//
//@BeforeMethod – Runs before each test method
//
//@AfterMethod – Runs after each test method
//
//@Test – Marks a method as a test case
//
//@BeforeGroups / @AfterGroups – Runs before/after specific groups
