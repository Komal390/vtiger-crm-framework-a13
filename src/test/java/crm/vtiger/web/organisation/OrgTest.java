package crm.vtiger.web.organisation;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

/**
 * This class contains test cases for the Organization module in the Vtiger CRM
 * application.
 */
public class OrgTest {

	@Parameters({ "bro", "un", "pwd" })
	@Test

	/**
	 * Test method to create a new organization.
	 * 
	 * @param browser  The browser to execute the test on (e.g., "chrome",
	 *                 "firefox").
	 * @param username The username to login to the application.
	 * @param password The password to login to the application.
	 * @throws IOException          If an I/O error occurs.
	 * @throws InterruptedException If the thread is interrupted.
	 */
	public void CreateOrganisationTest(String browser, String username, String password)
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
		driver.findElement(By.name("user_name")).sendKeys(username); // Enter username
		driver.findElement(By.name("user_password")).sendKeys(password); // Enter password
		driver.findElement(By.id("submitButton")).click(); // Click login button

		// -------------------------------
		// Step 3: Navigate to Organizations Module
		// -------------------------------
		driver.findElement(By.linkText("Organizations")).click(); // Click Organizations link

		// Click "Create Organization" button
		driver.findElement(By.cssSelector("img[src='themes/softed/images/btnL3Add.gif']")).click();

		Thread.sleep(3000); // Wait for form to load

		// -------------------------------
		// Step 4: Enter Organization Details
		// -------------------------------
		driver.findElement(By.name("accountname")).sendKeys("Alpha Corp25"); // Organization name
		driver.findElement(By.id("phone")).sendKeys("9876543210"); // Phone number
		driver.findElement(By.name("website")).sendKeys("www.alpha.com"); // Website
		//
		// // Select Industry from dropdown
		// WebElement industryDropdown = driver.findElement(By.name("industry"));
		// Select industry = new Select(industryDropdown);
		// industry.selectByVisibleText("Construction");
		//
		// // Select Type from dropdown
		// WebElement typeDropdown = driver.findElement(By.name("accounttype"));
		// Select type = new Select(typeDropdown);
		// type.selectByVisibleText("Customer");
		//
		// // -------------------------------
		// // Step 5: Save the Organization
		// // -------------------------------
		// driver.findElement(By.cssSelector("input[title='Save [Alt+S]']")).click();
		//
		// // -------------------------------
		// // Step 6: Verify Organization Creation
		// // -------------------------------
		// String headerText =
		// driver.findElement(By.className("dvHeaderText")).getText(); // Fetch header
		// text
		//
		// if (headerText.contains("Alpha Corp25")) { // Check if organization name
		// exists in header
		// System.out.println("SUCCESS: Organization created!");
		// } else {
		// System.out.println("FAILURE: Organization not created!");
		// }
		//
		// // -------------------------------
		// // Step 7: Logout
		// // -------------------------------
		// Actions act = new Actions(driver);
		// WebElement profile =
		// driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"));
		// act.moveToElement(profile).build().perform(); // Hover over profile icon
		// driver.findElement(By.linkText("Sign Out")).click(); // Click Sign Out
		//
		// // -------------------------------
		// // Step 8: Close Browser
		// // -------------------------------
		// Thread.sleep(3000); // Wait before closing
		// driver.quit(); // Close browser and end session
	}
}
