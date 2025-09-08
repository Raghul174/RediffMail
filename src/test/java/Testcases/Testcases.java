package Testcases;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Driver.Driver;
import Pages.Login;
import Pages.NewUser;

//TestNG-for test execution
public class Testcases {
	 	WebDriver driver; // Declared WebDriver instance
	    WebDriverWait wait; // Declared WebDriverWait instance
	    Login login; // Declared Login page object
	    NewUser newuser; // Declared NewUser page object
	    public static String countryselected; // Stores selected country
	    static Properties prop = new Properties(); // initializing properties object

	    @BeforeClass
	   // Runs once before any of the test methods in the class.
	   // Ideal for setting up things like browser initialization, loading configuration files, or creating test data.
	    public void setup() throws IOException {
	        // Loads properties file from specified path to read the properties file
	        FileInputStream fis = new FileInputStream(".//src//main//resources//config.properties");
	        prop.load(fis); // Loads properties into 'prop' object

	        // Initializes WebDriver by calling method from Driver class
	        Driver setup = new Driver();
	        //calling setup() method to initialize the driver
	        driver = setup.setup(prop.getProperty("browser")); // Gets browser type from properties
	        driver.get(prop.getProperty("baseUrl")); // Opens the base URL in the browser 
	        driver.manage().window().maximize(); // Maximizes browser window
	        login = new Login(driver); // Initializes Login page object
	        newuser = new NewUser(driver); // Initializes NewUser page object
	        //wait = new WebDriverWait(driver, Duration.ofSeconds(30)); 
	    }

	    @Test
	    // Marks a method as a test case.
	    //This is where you write the actual steps to test a feature or functionality.
	    public void testCase1() throws InterruptedException, IOException {

	        login.clickNewUserLink(); // Clicks on the "New User" link in login page
	        newuser.setName(prop.getProperty("name")); // Sets name from properties
	        newuser.setMail(prop.getProperty("mailid")); // Sets email from properties
	        newuser.setAvailability(); // clicks on check avaialbility button
	        newuser.setRadio(); // Selects a radio button
	        newuser.setPassword(prop.getProperty("password")); // Sets password from properties
	        newuser.setCheckbox(); // Selects a checkbox
	        newuser.setDate(prop.getProperty("date")); // Sets date from properties
	        newuser.setMonth(prop.getProperty("month")); // Sets month from properties
	        newuser.setYear(prop.getProperty("year")); // Sets year from properties
	        newuser.displayCountries(); // Displays list of countries 
	        String con = newuser.validateCountry(prop.getProperty("country")); // Validates selected country
	        Assert.assertEquals(con, prop.getProperty("country")); // Asserts that selected country matches expected
	    }

	    @AfterClass
	    //Runs once after all the test methods in the class have run.
	    //Used for cleanup tasks like closing the browser or releasing resources.
	    public void tearDown() {
	        driver.quit(); // Closes browser 
	    }
}
