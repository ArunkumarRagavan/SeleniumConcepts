package learn;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import baseComponents.DriverFactory;

public class BrowserLaunch extends DriverFactory {

	public static WebDriver driver;

	@BeforeClass
	public void browserInitialize() throws IOException {
		driver = DriverFactory.driverInitialization();
		driver.manage().window().maximize();
		
		Properties prop=new Properties();
		FileInputStream file=new FileInputStream(System.getProperty("user.dir")+ "//src//main//java//utility//data.properties");
		prop.load(file);
		
		driver.get(prop.getProperty("url"));
		String expectedUrl = driver.getCurrentUrl();
		Assert.assertEquals(expectedUrl, "https://www.leafground.com/");
	}

	@AfterClass
	public void browserQuit() throws IOException {

		if (driver != null) {
			driver.quit();
		}
	}

	

}
