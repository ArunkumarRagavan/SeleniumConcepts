package pages;


import java.util.List;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FramePage {

	
	public WebDriver driver;

	public FramePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	//click browser module
	@FindBy(xpath="//span[text()='Browser']/..")
	private WebElement browserBtn;
	
	
	//click alert btn
	@FindBy(xpath="//span[text()='Frame']/..")
	private WebElement alertBtn;
	
	
	//Click Me (Inside frame)
	@FindBy(id="Click")
	private WebElement clickmeBtn;
	
	
	//How many frames in this page?
	@FindBy(tagName="iframe")
	private List<WebElement> countFrame;
	
	//Click Me (Inside Nested frame)
	@FindBy(id="Click")
	private WebElement clickmenestedBtn;
	
	
	public String frame1() throws InterruptedException {
		browserBtn.click();
		alertBtn.click();
		driver.switchTo().frame(0);
		clickmeBtn.click();
		Thread.sleep(1000);
		String name=clickmeBtn.getText();
		Thread.sleep(1000);
		driver.switchTo().defaultContent();
		return name;
	}
	
	
	public int frame2() {
		int count=countFrame.size();
		return count;
	}
	
	public String frame3() {
		driver.switchTo().frame(2).switchTo().frame(0);
		clickmenestedBtn.click();
		String name2=clickmenestedBtn.getText();
		driver.switchTo().defaultContent();
		return name2;
		
	}
	
	
	
}
