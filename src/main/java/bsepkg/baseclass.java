 package bsepkg;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;






public class baseclass {
	
	public static WebDriver driver;
	public String url ="https://www.saucedemo.com/";
	 public static ExtentSparkReporter reporter;
	    public static ExtentReports extent;
	    public static ExtentTest test;
	 
	
	@BeforeTest
	public void browser_launch()  
	{
		extent=Reportclass.repo();
		driver = new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
	}
	@AfterTest
	public void end()
	{
		extent.flush();
	}

}
