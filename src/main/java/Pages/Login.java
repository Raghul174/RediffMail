package Pages;

import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

//POM- for clean separation of UI interactions
public class Login {
	 // Declares the Login class, representing the login page in the Page Object Model.
    WebDriver driver; // Declares a WebDriver variable to interact with the browser.
    WebDriverWait wait; // Declares a WebDriverWait variable for explicit waits.
    
    // Defines a locator using XPath to find the "new Rediffmail ID" link on the page.
    By newUserLink = By.xpath("//*[contains(text(),'new Rediffmail ID')]"); 
    
    // Constructor for the Login class, receives WebDriver instance from the test class.
    public Login(WebDriver driver) { 
        this.driver = driver;  // Assigns the passed WebDriver to the class-level driver variable.
    }

    public void clickNewUserLink() { 
        // Method to click on the link.
        driver.findElement(newUserLink).click();// Uses the locator to find the element and perform a click action. 
    }
}
