package lbrce.WiproJFS;
import org.junit.*;
public class TestSample {

	// Test Case - 1
	@Test
	public void myTest1() {
		int[] a = {10,5,23,22,1,-10};
		Assert.assertEquals(23, Sample.findMax(a));
	}
	
	@Test
	public void myTest2() {
		int[] a = {1,0,1,0,1};
		Assert.assertEquals(1, Sample.findMax(a));
	}
	@Test
	public void myTest3() {
		int[] a = {1,0,1,0,1};
		Assert.assertEquals(1, Sample.findMax(a));
	}
	@Test
	public void myTest4() {
		int[] a = {1,0,1,0,1};
		Assert.assertEquals(1, Sample.findMax(a));
	}
	@Test
	public void myTest5() {
		int[] a = {1,0,1,0,1};
		Assert.assertEquals(1, Sample.findMax(a));
	}
	@BeforeClass
	public static void myTest3Before() {
		System.out.println("Test Class is ready to start testing");
	}
	
	@AfterClass
	public static void myTest3After() {
		System.out.println("Testing Completed.");
	}
	
}
