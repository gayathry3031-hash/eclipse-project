package testpkg;
import java.io.IOException;



import org.testng.annotations.Test;

import bsepkg.Reportclass;
import pagepkg.login_page;
import bsepkg.baseclass;
import utilitiespkg.utilities;

public class login_test extends baseclass{
	
@Test
	public  void main() throws InterruptedException, IOException
	{
		
		test=extent.createTest("login_test");
		
		login_page ob = new login_page(driver);
	
		String xl="C:\\AUTOMATION\\dataswag.xlsx";
		String sheet = "Sheet1";
		int rowcount = utilities.getrowcount(xl,sheet);
		System.out.println(rowcount);
		
		for(int i=0; i<=rowcount; i++)
		{
			int cellcount = utilities.getcellcount(xl, sheet,i);
			System.out.println("cellcount:" +cellcount);
			for (int j=0; j < cellcount;j+=2)
			{
				String userNamee = utilities.getcellvalue(xl, sheet, i,j);
				System.out.println("username: "+userNamee);
				
				String paswrd= utilities.getcellvalue(xl, sheet, i, j+1);
				System.out.println("password : "+paswrd);

				ob.input(userNamee,paswrd);
				ob.loginclick();
			
				Thread.sleep(2000);
				if(driver.getCurrentUrl().equals("https://www.saucedemo.com/inventory.html"))
				{
					System.out.println("Logged in successfully");
					
					test.pass("pass");

					
				}
				else
				{
					
					String path= Reportclass.screenmethod(driver, "login success" +userNamee);
					test.addScreenCaptureFromPath(path);
					Thread.sleep(3000);
					
					driver.get("https://www.saucedemo.com/");
					test.fail("fail");
					
					
				}
				
				
			}
	}

	}}
