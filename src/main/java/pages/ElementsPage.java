package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ElementsPage {

	public WebDriver driver;

	public ElementsPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	
		
	//Select the Element module in the dashboard
	@FindBy(xpath="//span[text()='Element']/..")
	private WebElement eleBtn;
	public void clickElement() {
		eleBtn.click();
	}
	
	
	//Select the text option
	@FindBy(xpath="//span[text()='Text Box']/..")
	private WebElement textBtn;
	public void clickTextBtn() {
		textBtn.click();
	}
	
	
	//Type Your Name
	@FindBy(css="input[placeholder='Babu Manickam']")
	private WebElement name;
	public void userName(String value) {
		name.sendKeys(value);
	}
	
	
	//Type city name
	@FindBy(xpath="//input[@value='Chennai']")
	private WebElement cityname;
	public void city(String value) {
		cityname.sendKeys(value);
	}
	
	
	//Verify if text box is disabled
	@FindBy(css="[placeholder='Disabled']")
	private WebElement textBox;
	public void verifyTextBox() {
		textBox.isEnabled();
		
	}
	
	
	//Clear the typed text.
	@FindBy(xpath="//input[@value='Can you clear me, please?']")
	private WebElement clearText;
	public void clearTextValue() {
		clearText.clear();
		
	}
	
	//Retrieve the typed text.
	@FindBy(xpath="//input[@value='My learning is superb so far.']")
	private WebElement retrieveText;
	public String printTxt() {
		String value=retrieveText.getAttribute("value");
		return value;
		
	}
	
	

	

	
	
	
	
	
	

}
