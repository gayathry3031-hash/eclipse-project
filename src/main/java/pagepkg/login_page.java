package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class login_page {

	WebDriver driver;
	
	@FindBy(id="user-name")
	WebElement user;
	
	@FindBy(id="password")
	WebElement pass;
	
	@FindBy(id="login-button")
	WebElement login;
	
	
	public login_page(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		// TODO Auto-generated constructor stub
	}

	public void input(String name, String passwordd )
	{
		user.sendKeys(name);
		pass.sendKeys(passwordd);
		
	}
	
	public void loginclick()
	{
		login.click();
	}

	

}
