package crm.vtiger.web.projecttasks;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import generic_utility.WebDriverUtility;
import object_repository.Homepage;
import object_repository.Loginpage;

/**
 * This class contains test cases for the Project Tasks module in the Vtiger CRM
 * application.
 */
public class ProjectTasksTest {

	// public static void main(String[] args) throws InterruptedException,
	// IOException {

	/**
	 * Test method to create a new project task.
	 * 
	 * @throws IOException          If an I/O error occurs.
	 * @throws InterruptedException If the thread is interrupted.
	 */
	@Test
	public void ProjectTasksTest() throws IOException, InterruptedException {

		// -------------------------------
		// Step 0: Load Configuration from Properties File
		// -------------------------------
		FileInputStream fis = new FileInputStream("./src/test/resources/commondata.properties");
		Properties pobj = new Properties();
		pobj.load(fis);

		// Retrieve test data values
		String Browser = pobj.getProperty("browser"); // Browser type
		String URL = pobj.getProperty("url"); // Application URL
		String USERNAME = pobj.getProperty("un"); // Username
		String PASSWORD = pobj.getProperty("pwd"); // Password

		// -------------------------------
		// Step 1: Browser Setup
		// -------------------------------
		String browser = "chrome"; // Hardcoded browser type for execution
		WebDriver driver;

		// Launch browser based on type
		if (browser.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (browser.equals("edge")) {
			driver = new EdgeDriver();
		} else if (browser.equals("firefox")) {
			driver = new FirefoxDriver();
		} else {
			driver = new ChromeDriver(); // Default browser
		}

		// Maximize window and set implicit wait for elements
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		// Navigate to the application URL
		driver.get("http://localhost:8888");

		// -------------------------------
		// Step 2: Login to Application
		// -------------------------------
		// driver.findElement(By.name("user_name")).sendKeys("admin"); // Enter username
		// driver.findElement(By.name("user_password")).sendKeys("manager"); // Enter
		// password
		// driver.findElement(By.id("submitButton")).click(); // Click login button
		//
		// POM
		Loginpage lp = new Loginpage(driver);
		WebElement USERNAME1 = lp.getUsername();
		WebElement PASSWORD1 = lp.getPassword();
		WebElement LOGIN = lp.getLoginbtn();

		USERNAME1.sendKeys("admin");
		PASSWORD1.sendKeys("manager");
		LOGIN.click();

		// -------------------------------
		// Step 3: Navigate to Project Tasks
		// -------------------------------
		// WebElement more = driver.findElement(By.linkText("More")); // Locate "More"
		// menu
		// Actions act = new Actions(driver);
		// act.moveToElement(more).build().perform(); // Hover over "More" menu

		// driver.findElement(By.linkText("Project Tasks")).click(); // Click "Project
		// Tasks" link
		// driver.findElement(By.xpath("//img[@alt='Create Project Task...']")).click();
		// // Click "Create Project Task" button

		Homepage hp = new Homepage(driver);
		WebElement projectTasks = hp.getProjectTasks();
		WebElement taskButton = hp.getTaskButton();
		WebElement More = hp.getMore();
		WebDriverUtility uTil = new WebDriverUtility(driver);
		uTil.hover(More);

		projectTasks.click();
		taskButton.click();
		//

		// -------------------------------
		// Step 4: Enter Project Task Details
		// -------------------------------
		driver.findElement(By.name("projecttaskname")).sendKeys("API Integration"); // Enter Task Name
		driver.findElement(By.name("projecttaskpriority")); // Locate Priority field
		driver.findElement(By.id("projecttasknumber")); // Locate Task Code field

		// Click on "Related To" lookup icon
		driver.findElement(By.cssSelector("img[src='themes/softed/images/select.gif']")).click();

		Thread.sleep(3000); // Wait for the popup window to load

		// -------------------------------
		// Step 5: Handle Window Popup for Related Organization
		// -------------------------------

		uTil.switchToWindowByUrl("module=Project");

		driver.findElement(By.partialLinkText("Vtiger")).click(); // Select organization from child window
		// driver.switchTo().window(parent); // Switch back to parent window

		Thread.sleep(5000); // Wait for selection to reflect in the form

		// -------------------------------
		// Step 6: Save Project Task
		// -------------------------------
		driver.findElement(By.cssSelector("input[title='Save [Alt+S]']")).click(); // Click Save

		// -------------------------------
		// Step 7: Verify Project Task Creation
		// -------------------------------
		String headerText = driver.findElement(By.className("dvHeaderText")).getText(); // Get header text
		if (headerText.contains("API Integration")) { // Verify if task was created
			System.out.println("SUCCESS: Project Tasks created!");
		} else {
			System.out.println("FAILURE: ProjectTasks not created!");
		}

		// -------------------------------
		// Step 8: Logout from Application
		// -------------------------------
		Actions action = new Actions(driver);
		WebElement profile = driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']")); // Locate
																											// profile
																											// icon
		action.moveToElement(profile).perform(); // Hover over profile icon
		driver.findElement(By.linkText("Sign Out")).click(); // Click Sign Out

		// -------------------------------
		// Step 9: Close Browser
		// -------------------------------
		Thread.sleep(2000);
		driver.quit(); // Close the browser and end session
	}
}