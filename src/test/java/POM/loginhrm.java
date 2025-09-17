package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class loginhrm {

	

	

	public static WebDriver driver;

	public  void loginhr() throws InterruptedException {
		
		
	   driver = new  ChromeDriver();
	   driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		Thread.sleep(4000);
		
	}
	    


			
			

			
	       
	   
	    	
	 
	 
	    
	    

}
