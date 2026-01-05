package object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Homepage {

	public Homepage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(linkText = "More")
	private WebElement more;

	@FindBy(linkText = "Project Tasks")
	private WebElement projectTasks;

	@FindBy(xpath = "//img[@alt='Create Project Task...']")
	private WebElement taskButton;
	
	@FindBy(xpath="//img[@src='themes/softed/images/user.PNG']")
	private WebElement profileIcon;	
	

	@FindBy(linkText="Sign Out")
	private WebElement signOut;

	public WebElement getMore() {
		return more;
	}

	public WebElement getProjectTasks() {
		return projectTasks;
	}

	public WebElement getTaskButton() {
		return taskButton;
	}
	
	public WebElement getProfileIcon() {
		return profileIcon;
	}
	
	public WebElement getSignOut() {
		return signOut;
	}


}
