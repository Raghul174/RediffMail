package Driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Driver {
	 public static WebDriver driver; // Declares a static WebDriver variable accessible across instances.

	    public WebDriver setup(String browser) { // Method to set up and return WebDriver based on the browser name.
	        
	        if (browser.equalsIgnoreCase("chrome")) { // Checks if the browser name is 'chrome'.
	            driver = new ChromeDriver(); // Initializes ChromeDriver if condition is true.
	        } else { // If browser is not 'chrome', assume it's Edge.
	        	// Sets system property for EdgeDriver executable path.
	            System.setProperty("webdriver.edge.driver", "C:\\Users\\2425590\\Downloads\\edgedriver_win64\\msedgedriver.exe"); 
	            driver = new EdgeDriver(); // Initializes EdgeDriver.
	        }
	        
	        return driver; // Returns the initialized WebDriver instance.
	    }
}
