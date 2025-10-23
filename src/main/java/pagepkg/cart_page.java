package pagepkg;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class cart_page {
	
	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"shopping_cart_container\"]/a")
	WebElement carticon;

	
	@FindBy(id="checkout")
	WebElement checkout;
	
	
	public cart_page(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver=driver;
		PageFactory.initElements(driver, this);
				
	}
	public void carticonclick()
	{
		
        carticon.click();
		checkout.click();
	}
	
	
	
	

}
