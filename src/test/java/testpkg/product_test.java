package testpkg;

import java.io.IOException;

import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import bsepkg.baseclass;
import pagepkg.product_page;

import pagepkg.login_page;



public class product_test extends baseclass {
	
	@Test
	public void additemcart() throws InterruptedException, IOException 
	{
		

		login_test ob =  new login_test();
		ob.main();
		product_page pdt = new product_page(driver);
		 pdt.sortPro("Price (low to high)");

		pdt.addproduct();
		
		
		
		
		}

	}
