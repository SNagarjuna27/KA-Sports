package BaseClassses;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;

public class Base_Class {
	    public WebDriver driver;
	    public WebDriverWait wait;
	    public JavascriptExecutor jse;
	    
	    @BeforeMethod
	    public void setUpBrowserAndNavigateToSignup() {
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        jse = (JavascriptExecutor) driver;
	        driver.manage().deleteAllCookies();
	        driver.get("http://10.10.10.51:5173/KA-sports");
	        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	    }
	    public void Select_Taluka_Level() {
	    	driver.findElement(By.xpath("//span[normalize-space()='TALUKA LEVEL REGISTRATION']")).click();
	    }
	    public void Select_District_Level() {
	    	driver.findElement(By.xpath("//span[normalize-space()='DISTRICT LEVEL REGISTRATION']")).click();
	    }
	    public void Select_Division_Level() {
	    	driver.findElement(By.xpath("(//span[contains(text(),'DIVISION LEVEL REGISTRATION')])[1]")).click();
	    }
	    public void Select_State_Level() {
	    	driver.findElement(By.xpath("(//span[contains(text(),'STATE LEVEL REGISTRATION')])[1]")).click();
	    }
	    public void Select_No() {
	    	driver.findElement(By.xpath("//button[normalize-space()='No']")).click();
	    }
	    public void Enter_Candidate_Details() throws InterruptedException {
	    	Thread.sleep(1000);
	    	driver.findElement(By.xpath("//input[@placeholder='Candidates Full Name']")).sendKeys("S Mahesh");
	    	driver.findElement(By.xpath("//input[@name='personal.dateOfBirth']")).sendKeys("27052003");
	    	driver.findElement(By.xpath("//input[@placeholder=\"Father's Name\"]")).sendKeys("Ram");
	    	driver.findElement(By.xpath("//input[@placeholder=\"Mother's Name\"]")).sendKeys("Sri");
	    	Thread.sleep(500);
	    	jse.executeScript("window.scrollBy(0,500);");
	    	Thread.sleep(500);
	    	driver.findElement(By.xpath("//input[@value='MALE']")).click();
	    	driver.findElement(By.xpath("//input[@value='FEMALE']")).click();
	    }
	    public void Upload_Image() throws InterruptedException, AWTException {
	    	
	    	try {
				
				WebElement fileInput = driver.findElement(By.xpath("//span[@class='input-group-text']"));
				fileInput.click();
				Thread.sleep(500);
				WebElement fileInput1 = driver.findElement(By.xpath("//button[normalize-space()='Choose file']"));
				fileInput1.click();
				
				Robot robot = new Robot();
				Thread.sleep(1000);
				String filepath = "C:\\Users\\DELL\\Photo (1).jpg";				
				java.awt.Toolkit.getDefaultToolkit().getSystemClipboard().setContents(new java.awt.datatransfer.StringSelection(filepath), null);
			
				robot.keyPress(KeyEvent.VK_CONTROL);
				robot.keyPress(KeyEvent.VK_V);
				robot.keyRelease(KeyEvent.VK_V);
				robot.keyRelease(KeyEvent.VK_CONTROL);
				robot.keyPress(KeyEvent.VK_ENTER);
				robot.keyRelease(KeyEvent.VK_ENTER);
				
				
			} finally {
			}
	    }
	    public void Contact_info() {
	    	driver.findElement(By.xpath("//input[contains(@name,'personal.mobile')]")).sendKeys("9000000006");
	    	driver.findElement(By.xpath("//input[@placeholder='Confirm Mobile Number']")).sendKeys("9000000006");
	    }
	    public void Identification_Details() throws InterruptedException {
	    	driver.findElement(By.xpath("//select[@id='identityType']")).sendKeys("Aadhaar");
	    	Thread.sleep(500);
	    	jse.executeScript("window.scrollBy(0,500);");
	    	Thread.sleep(500);
	    	driver.findElement(By.xpath("//input[@name='personal.identityProofDto']")).sendKeys("C:\\Users\\DELL\\Downloads\\Photo (1).jpg");
	    	driver.findElement(By.xpath("//input[@placeholder='Identification Number']")).sendKeys("900000000119");
	    	driver.findElement(By.xpath("//input[@placeholder='Confirm Identification Number']")).sendKeys("900000000119");
	    }
	    public void Address() throws InterruptedException {
	    	driver.findElement(By.xpath("//input[@placeholder='Address Line 1']")).sendKeys("add 1");
	    	driver.findElement(By.xpath("//input[@placeholder='Address Line 2']")).sendKeys("add 2");
	    	driver.findElement(By.xpath("//select[@name='address.pdistrict']")).sendKeys("Ballari");
	    	Thread.sleep(500);
	    	driver.findElement(By.xpath("//select[@name='address.ptaluka']")).sendKeys("Ballari");
	    	Thread.sleep(500);
	    	jse.executeScript("window.scrollBy(0,500);");
	    	Thread.sleep(500);
	    	driver.findElement(By.xpath("//input[contains(@placeholder,'Pincode')]")).sendKeys("123456");
	    	Thread.sleep(500);
	    	driver.findElement(By.xpath("//input[@id='addressProofDto']")).sendKeys("C:\\Users\\DELL\\Downloads\\Photo (1).jpg");
	    }
	    public void Click_Submit() {
	    	driver.findElement(By.xpath("//button[normalize-space()='SAVE & NEXT']")).click();
	    }
	    public void Select_Taluka_Sport() throws InterruptedException {
	    	Thread.sleep(4000);
	    	jse.executeScript("window.scrollBy(0,2000);");
	    	Thread.sleep(1000);
	    	
	    	driver.findElement(By.xpath("//input[@name='yogaTraditional']")).click();
	    	
	    	
//	    	driver.findElement(By.xpath("")).click();
//	    	driver.findElement(By.xpath("")).click();
//	    	driver.findElement(By.xpath("")).click();
//	    	driver.findElement(By.xpath("")).click();
	    }
	    public void Select_District_Sport() throws InterruptedException {
	    	Thread.sleep(4000);
	    	jse.executeScript("window.scrollBy(0,2000);");
	    	Thread.sleep(1000);
	    	
	    	driver.findElement(By.xpath("//input[@name='SwimmingRelay']")).click();
	    	
	    	
//	    	driver.findElement(By.xpath("")).click();
//	    	driver.findElement(By.xpath("")).click();
//	    	driver.findElement(By.xpath("")).click();
//	    	driver.findElement(By.xpath("")).click();
	    }
	    public void Select_Division_Sport() throws InterruptedException {
	    	Thread.sleep(4000);
	    	jse.executeScript("window.scrollBy(0,2000);");
	    	Thread.sleep(1000);
	    	
	    	driver.findElement(By.xpath("//input[@value='Pair']")).click();
	    	
	    	
//	    	driver.findElement(By.xpath("")).click();
//	    	driver.findElement(By.xpath("")).click();
//	    	driver.findElement(By.xpath("")).click();
//	    	driver.findElement(By.xpath("")).click();
	    }
	    public void Select_State_Sport() throws InterruptedException {
	    	Thread.sleep(4000);
	    	jse.executeScript("window.scrollBy(0,2000);");
	    	Thread.sleep(1000);
	    	
	    	driver.findElement(By.xpath("")).click();
	    	
	    	
//	    	driver.findElement(By.xpath("")).click();
//	    	driver.findElement(By.xpath("")).click();
//	    	driver.findElement(By.xpath("")).click();
//	    	driver.findElement(By.xpath("")).click();
	    }
	    public void Fill_Bank_Details() throws InterruptedException {
	    	Thread.sleep(3000);
	    	driver.findElement(By.xpath("//input[@placeholder=\"Candidate's Name as per Bank\"]")).sendKeys("Saikam Reddy");
	    	driver.findElement(By.xpath("//input[@placeholder='Bank Name']")).sendKeys("State Bank Of India");
	    	driver.findElement(By.xpath("//input[@placeholder='Branch Name']")).sendKeys("NRT SBI Branch");
	    	jse.executeScript("window.scrollBy(0,500);");
	    	driver.findElement(By.xpath("//input[@placeholder='Account Number']")).sendKeys("1234567890");
	    	driver.findElement(By.xpath("//input[@placeholder='IFSC Code']")).sendKeys("SBIN0001999");
	    }
	    public void Enter_Password() throws InterruptedException {
	    	Thread.sleep(5000);
	    	jse.executeScript("window.scrollBy(0,2000);");
	    	Thread.sleep(500);
	    	driver.findElement(By.xpath("//input[@placeholder='Enter Password']")).sendKeys("Pass@123");
	    	driver.findElement(By.xpath("//input[@placeholder='Confirm Password']")).sendKeys("Pass@123");
	    	driver.findElement(By.xpath("//input[@id='declaration']")).click();

	    }
	    public void Sumbit() {
	    	driver.findElement(By.xpath("//button[contains(text(),'SUBMIT APPLICATION FORM / ಅರ್ಜಿ ನಮೂನೆಯನ್ನು ಸಲ್ಲಿಸಿ')]")).click();
	    }

	
}
