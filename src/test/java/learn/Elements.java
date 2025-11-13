package learn;

import java.io.IOException;

import org.testng.annotations.Test;

import pages.ElementsPage;

public class Elements extends BrowserLaunch{
	
	
	@Test
	public void selectElement() throws IOException {
		
		ElementsPage elementPage=new ElementsPage(driver);
		elementPage.clickElement();
		elementPage.clickTextBtn();
		elementPage.userName("Arun");
		elementPage.city("Tambaram");
		elementPage.verifyTextBox();
		elementPage.clearTextValue();
		String value=elementPage.printTxt();
		System.out.println(value);
	}
	
	
	
	
	

}
