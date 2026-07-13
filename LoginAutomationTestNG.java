package javacode;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginAutomationTestNG {
	
	WebDriver driver;
	@BeforeMethod
	public void setup() {
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		
	}
@DataProvider
public Object[][] loginData() {
	Object a[][]=new Object[3][2];
	a[0][0]="abc@gmail.com";
	a[0][1]="abc123";
	
	a[1][0]="def@gmail.com";
	a[1][1]="def123";
	
	a[2][0]="abc@gmail.com";
	a[2][1]="abc123";
	
	return a;
	
}
@Test(dataProvider="loginData")
public void test(String username,String password) throws InterruptedException {
	driver.findElement(By.name("email")).clear();
	Thread.sleep(3000);
	driver.findElement(By.name("email")).sendKeys(username);
	Thread.sleep(3000);
	driver.findElement(By.name("pass")).clear();
	Thread.sleep(3000);
	driver.findElement(By.name("pass")).sendKeys(password);
}
@AfterMethod
public void teardown() throws InterruptedException {
	Thread.sleep(3000);
	driver.close();
}
}
