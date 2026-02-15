package GoRest;

import org.junit.*;

public class annotations {
	
	
	@Test
	public void test1() {
		System.out.println("Test 1");
	}
	
	
	@Test
	public void test2() {
		System.out.println("Test 2");
	}
	
	
	 @Test 
	public void test3() {
		System.out.println("Test 3");
	}
	
	 @Before 
	public void test4() { 
		System.out.println("Before");
	}
	
	
	@After
	public void test5() {
		System.out.println("After");
	}
	
	
	@BeforeClass
	public static void test6() {
		System.out.println("Before Class");
	}
	
	
	@AfterClass
	public static void test7() {
		System.out.println("After Class");
	}

}
