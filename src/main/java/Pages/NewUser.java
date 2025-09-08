package Pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

//POM- for clean separation of UI interactions
public class NewUser {
	 // Declares the NewUser class, representing the new user registration page.

    WebDriver driver;// WebDriver instance to interact with the browser. 
    WebDriverWait wait; // WebDriverWait instance for implementing explicit waits.
    
    // Locators for various elements on the page
    By name = By.xpath("//input[contains(@name,'name')]");// Locator for the name input field. 
    By mail = By.xpath("//input[contains(@id,'login')]");// Locator for the email input field. 
    By availability = By.xpath("//*[contains(@value,'availability')]");// Locator for the availability check button. 
    By radio = By.xpath("//*[contains(@id,'radio')]"); // Locator for the radio button.
    By password = By.id("newpasswd"); // Locator for the password input field.
    By checkbox = By.className("nomargin"); // Locator for the checkbox.
    By date = By.className("day"); // Locator for the day dropdown.
    By month = By.xpath("//*[@class='middle month']"); // Locator for the month dropdown.
    By year = By.xpath("//*[@class='year']");// Locator for the year dropdown. 
    By country = By.id("country"); // Locator for the country dropdown.
    
 // Constructor that receives WebDriver instance from the Testcases class.
    public NewUser(WebDriver driver) { 
        this.driver = driver; // Assigns the passed WebDriver to the class-level variable.
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));// Initializes WebDriverWait with a 30-second timeout. 
    }

    public void setName(String namefield) { 
        // Method to set the name field.
        driver.findElement(name).sendKeys(namefield); // Finds the name input and enters the provided value.
    }

    public void setMail(String mailid) { 
        // Method to set the email field.
        driver.findElement(mail).sendKeys(mailid); // Finds the email input and enters the provided value.
        
    }

    public void setAvailability() { 
        // Method to click the availability check button.
        wait.until(ExpectedConditions.elementToBeClickable(availability));// Waits until the element is clickable.
        driver.findElement(availability).click();// Clicks the availability button.    
    }

    public void setRadio() { 
        // Method to select the radio button.
    	// Waits until the radio button is clickable.
        wait.until(ExpectedConditions.elementToBeClickable(radio)); 
        driver.findElement(radio).click(); // Clicks the radio button.
        
    }

    public void setPassword(String pwd) { 
        // Method to set the password field.
    	// Finds the password input and enters the provided value.
        driver.findElement(password).sendKeys(pwd); 
    }

    public void setCheckbox() { 
        // Method to click the checkbox.
        driver.findElement(checkbox).click(); // Clicks the checkbox.
        
    }

    public void setDate(String dayfield) { 
        // Method to select a day from the dropdown.
        WebElement dates = driver.findElement(date); // Finds the day dropdown element. 
        Select s = new Select(dates); // Creates a Select object for the dropdown.
        s.selectByValue(dayfield);  // Selects the day by value.
       
    }

    public void setMonth(String monthfield) { 
        // Method to select a month from the dropdown.
        WebElement months = driver.findElement(month); // Finds the month dropdown element.
        Select s1 = new Select(months); // Creates a Select object for the dropdown.
        s1.selectByValue(monthfield);// Selects the month by value.  
    }

    public void setYear(String yearfield) { 
        // Method to select a year from the dropdown.
        WebElement years = driver.findElement(year); // Finds the year dropdown element.
        Select s2 = new Select(years);  // Creates a Select object for the dropdown.
        s2.selectByValue(yearfield); // Selects the year by value.
        
    }

    public void displayCountries() { 
        // Method to display all countries in the dropdown.
        driver.findElement(country).click(); // Clicks the country dropdown to activate it.       
        WebElement countryname = driver.findElement(country);// Finds the country dropdown element.        
        Select s4 = new Select(countryname); // Creates a Select object for the dropdown.       
        List<WebElement> countrylist = s4.getOptions();// Retrieves all options (countries) from the dropdown.        
        System.out.println("Printing countries name:"); // Prints header for country list.       
        driver.findElement(country).sendKeys(Keys.ESCAPE); // Sends ESCAPE key to close the dropdown. 
     // Loops through each country option.
        for (WebElement val : countrylist) { 
            System.out.println(val.getText()); 
        }
     // Prints the total number of countries.
        System.out.println("Total number of Countries in the field: " + countrylist.size()); 
        
    }

    public String validateCountry(String countryfield) { 
        // Method to select and validate the selected country.
        WebElement countryname = driver.findElement(country); // Finds the country dropdown element.      
        Select s = new Select(countryname);// Creates a Select object for the dropdown.        
        s.selectByVisibleText(countryfield); // Selects the country by visible text.
        String countryselected = s.getFirstSelectedOption().getText(); // Gets the currently selected country.       
        System.out.println("Name of country selected: " + countryselected); 

     // Checks if the selected country matches the expected one.
        if (countryselected.equals(countryfield)) { 
            System.out.println("Selected country is " + countryfield);// Prints confirmation message.   
        } else { 
            // If not matched
            System.out.println("Selected country is not " + countryfield);  // Prints mismatch message.  
        }
        return countryselected;  // Returns the selected country name.  
    }
	
}
