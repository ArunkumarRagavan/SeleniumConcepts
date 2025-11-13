package learn;

import org.testng.annotations.Test;

import pages.FramePage;

public class FrameHandling extends BrowserLaunch {
	
	@Test
	public void frameHandling() throws InterruptedException {
		FramePage framePage=new FramePage(driver);
		
		String value1=framePage.frame1();
		System.out.println(value1);
		
		int count=framePage.frame2();
		System.out.println(count);
		
		String value2=framePage.frame3();
		System.out.println(value2);
		
	}
	

}
