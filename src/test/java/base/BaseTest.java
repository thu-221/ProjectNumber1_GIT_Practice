package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
	
	public WebDriver driver;
	public WebDriverWait wait;
	
@BeforeMethod
	public void setup()
	{
		driver = new ChromeDriver();
		wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://sauce-demo.myshopify.com/account/login");
		
	}

@AfterMethod
	public void tearDown()
	{
		driver.quit();
	}

}
