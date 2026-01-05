package generic_utility;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;

public class WebDriverUtilityKomal {

	private WebDriver driver;
	
	private Actions actions;
	
	public WebDriverUtilityKomal() throws IOException {
		
		FileUtility fUtil = new FileUtility();
        String BROWSER =  fUtil.getDataFromPropertiesFile("browser");
		String URL =      fUtil.getDataFromPropertiesFile("url");
		
		driver = getWebDriver(BROWSER, URL);
		actions = new Actions(driver);
    }
	
	public void saveScreenShot(WebDriver driver, WebElement element, String fileName) throws IOException {
		File source1 = element.getScreenshotAs(OutputType.FILE);
		File destination1 = new File("./errorshots/" + fileName + ".png");
		FileHandler.copy(source1, destination1);
	}
	
	public WebDriver getWebDriver(String browser, String url) {
		// Launch appropriate browser based on value
		WebDriver driver;
		if (browser.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (browser.equals("edge")) {
			driver = new EdgeDriver();
		} else if (browser.equals("firefox")) {
			driver = new FirefoxDriver();
		} else {
			driver = new ChromeDriver(); // default
		}

		// Maximize window + wait setup
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get(url);
		
		return driver;
	}
	
	public void doubleClickOn(WebElement element) {
		actions.doubleClick(element).build().perform();
	}
	
	public void hoverOn(WebElement element) {
		actions.moveToElement(element).build().perform();
	}
	
	public void rightClickOn(WebElement element) {
		actions.moveToElement(element).build().perform();
		actions.contextClick().build().perform();
	}

	public WebDriver getDriver() {
		return driver;
	}

	public Actions getActions() {
		return actions;
	}
}
