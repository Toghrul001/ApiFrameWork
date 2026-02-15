package GoRest;

import static org.junit.Assert.*;

import org.junit.Ignore;
import org.junit.Test;

public class Assertions {
	
	//assertTrue
	@Test @Ignore
	public void test1() {
		int actualStatusCode=201;
		assertTrue("Your Status code is 200 ", actualStatusCode==200);
	}
	//assertFalse
	@Test @Ignore
	public void test2() {
		int actualStatusCode=201;
		assertFalse("Your Status code is 200 ", actualStatusCode==200); }
	//assertEquals
	@Test @Ignore
	public void test3() {
		String city = "Eagan";
		assertEquals(city,"Eagan"); 
		}
	//assertNotEquals
	@Test @Ignore
	public void test4() {
		String city = "Eagan";
		assertNotEquals(city,"Eagan"); 
		}
	//assertNull
	@Test @Ignore
	public void test5() {
		String city =null;
		assertNull(city); 
		}
	//assertNotNull
	@Test 
	public void test6() {
		String city =null;
		assertNotNull(city); 
		}

}
