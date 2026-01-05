package crm.vtiger.web.contacts;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Listeners;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

/**
 * This class contains test cases for the Contacts module in the Vtiger CRM
 * application.
 */
public class ContactsTest {

	@Parameters({ "bro", "un", "pwd" })
	@Test
	/**
	 * Test method to create a new contact.
	 * 
	 * @param browser  The browser to execute the test on (e.g., "chrome",
	 *                 "firefox").
	 * @param username The username to login to the application.
	 * @param password The password to login to the application.
	 * @throws IOException          If an I/O error occurs.
	 * @throws InterruptedException If the thread is interrupted.
	 */
	public void CreateContactsTest(String browser, String username, String password)
			throws IOException, InterruptedException {

		WebDriver driver;

		if (browser.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (browser.equals("edge")) {
			driver = new EdgeDriver();
		} else if (browser.equals("firefox")) {
			driver = new FirefoxDriver();
		} else {
			driver = new ChromeDriver(); // Default browser
		}

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		driver.get("http://localhost:8888");

		// -------------------------------
		// Step 2: Login to Application
		// -------------------------------
		// driver.get(URL);

		// Enter username
		driver.findElement(By.name("user_name")).sendKeys(username);

		// Enter password
		driver.findElement(By.name("user_password")).sendKeys(password);

		// Click Login button
		driver.findElement(By.id("submitButton")).click();

		// -------------------------------
		// Step 3: Navigate to Contacts Module
		// -------------------------------
		driver.findElement(By.linkText("Contacts")).click();

		// Click on Create Contact button
		driver.findElement(By.cssSelector("img[alt='Create Contact...']")).click();

		// -------------------------------
		// Step 4: Fill the Contact Creation Form
		// -------------------------------
		driver.findElement(By.name("firstname")).sendKeys("Rohan"); // Enter First Name
		driver.findElement(By.name("lastname")).sendKeys("Patel"); // Enter Last Name

		driver.findElement(By.name("account_name")).sendKeys("Infosys"); // Enter Organization
		driver.findElement(By.name("leadsource")).sendKeys("Referral"); // Enter Lead Source
		driver.findElement(By.name("department")).sendKeys("HR"); // Enter Department

		driver.findElement(By.id("email")).sendKeys("rohan.patel@xyz.com"); // Enter Email
		driver.findElement(By.id("mobile")).sendKeys("9876501234"); // Enter Mobile No.
		driver.findElement(By.id("phone")).sendKeys("80654321"); // Enter Phone No.

		// Assign contact to User
		driver.findElement(By.xpath("//input[@value='U']")).click();
		driver.findElement(By.name("assigned_user_id")).sendKeys("Admin");

		// -------------------------------
		// Step 5: Save the Contact
		// -------------------------------
		driver.findElement(By.xpath("//input[@value='  Save  ']")).click();

		// -------------------------------
		// Step 6: Verification After Save
		// -------------------------------
		// Fetch Last Name from Contact Info Page
		String actLastName = driver.findElement(By.id("dtlview_Last Name")).getText();

		// Validate creation
		if (actLastName.equals("Patel")) {
			System.out.println("SUCCESS: Contact 'Rohan Patel' created!");
		} else {
			System.out.println("FAILURE: Contact not created!");
		}

		// -------------------------------
		// Step 7: Logout from Application
		// -------------------------------
		Actions action = new Actions(driver);

		// Hover on profile icon
		WebElement profile = driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"));
		action.moveToElement(profile).perform();

		// Click Sign Out
		driver.findElement(By.linkText("Sign Out")).click();

		// -------------------------------
		// Step 8: Close Browser
		// -------------------------------
		Thread.sleep(2000); // Only for demo wait
		driver.quit();
	}
}
