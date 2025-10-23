package testpkg;

import java.io.IOException;

import org.testng.annotations.Test;

import bsepkg.Reportclass;
import bsepkg.baseclass;
//import bsepkg.baseclass;
import pagepkg.cart_page;
//import pagepkg.login_page;
import pagepkg.product_page;

public class cart_test extends baseclass {
	@Test
	
	public void cart() throws InterruptedException, IOException
	{
		
		login_test ob=new login_test();
		ob.main();
		product_page pdt = new product_page(driver);
		cart_page car = new cart_page(driver);
		pdt.addproduct();
		car.carticonclick();
	

		
		
	}

}
