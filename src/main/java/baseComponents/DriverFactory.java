package baseComponents;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverFactory {
	
	public static WebDriver driver;
	
	
	public static WebDriver driverInitialization() throws IOException {
		
		Properties prop=new Properties();
		
		FileInputStream file=new FileInputStream(System.getProperty("user.dir")+ "//src//main//java//utility//data.properties");
		prop.load(file);
		
		
		String browser=prop.getProperty("browser");

        if (browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
            
        } else if (browser.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
            
        } else if (browser.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
            
        } else {
            throw new IllegalArgumentException("Browser not found: " + browser);
        }
        
       
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        
        return driver;
        
	}
	
	

}
