package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Loginpage {
	
	public WebDriver driver;
    public WebDriverWait wait;
	
	public Loginpage(WebDriver driver, WebDriverWait wait)
	{
		this.driver = driver;
		this.wait = wait;
	}
	
	
	By username = By.id("customer_email");
	By password = By.id("customer_password");
	By signbutton = By.xpath("//*[@id=\"customer_login\"]/div[5]/input");
	
	public void EnterUserPassSign(String user,String pass) throws InterruptedException 
	{
		WebElement userfield = wait.until(ExpectedConditions.visibilityOfElementLocated(username));
		userfield.sendKeys(user);
		WebElement passfield = wait.until(ExpectedConditions.visibilityOfElementLocated(password));
		passfield.sendKeys(pass);
		Thread.sleep(3000);
		WebElement signButton = wait.until(ExpectedConditions.elementToBeClickable(signbutton));
		signButton.click();
		
		
	}
	
	

}
