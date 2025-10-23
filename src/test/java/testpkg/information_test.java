package testpkg;

import java.io.IOException;

import org.testng.annotations.Test;


import bsepkg.baseclass;
import pagepkg.cart_page;
import pagepkg.information;
import pagepkg.product_page;

public class information_test  extends baseclass{
	@Test
	public void inf() throws InterruptedException, IOException {
		
	
	login_test ob=new login_test();
	ob.main();
	product_page pdt = new product_page(driver);
	cart_page car = new cart_page(driver);
	pdt.addproduct();
	car.carticonclick();
	
	information info = new information(driver);
	info.inform("abc", "abc", "632");
	
	info.contin();
	

}}
