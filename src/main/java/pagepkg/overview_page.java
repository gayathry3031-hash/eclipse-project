package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class overview_page {
	WebDriver driver;
	
	@FindBy(id="finish")
	WebElement fin;
	
	@FindBy(id="back-to-products")
	WebElement btp;
	
	public overview_page(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	public void clicking()
	{
		fin.click();
		btp.click();
	}

}
