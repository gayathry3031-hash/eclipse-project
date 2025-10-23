package testpkg;

import java.io.IOException;

import org.testng.annotations.Test;

import bsepkg.Reportclass;
import bsepkg.baseclass;
import pagepkg.cart_page;
import pagepkg.information;
import pagepkg.logout_page;
import pagepkg.overview_page;
import pagepkg.product_page;

public class logout_test extends baseclass {
	@Test
	public void logoutt() throws InterruptedException, IOException {
	
	
	login_test ob=new login_test();
	ob.main();
	product_page pdt = new product_page(driver);
	cart_page car = new cart_page(driver);
	pdt.addproduct();
	 pdt.sortPro("Price (low to high)");
Thread.sleep(4000);
	car.carticonclick();
	
	information info = new information(driver);
	info.inform("abc", "abc", "632");
	
	info.contin();
	
	overview_page ov = new overview_page(driver);
	ov.clicking();
	
	logout_page end = new logout_page(driver);
	end.out();
	Thread.sleep(3000);
	end.loggg();
	
	
}}
