package object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProjectTasks {
	 public ProjectTasks(WebDriver driver){
		 PageFactory.initElements(driver, this);
	 
	    }

		 @FindBy(name = "projecttaskname")
		 private WebElement taskname;
		 
		 
		 @FindBy(name = "projecttaskpriority")
		private  WebElement taskpriority;
		 
		 
		 @FindBy(id = "projecttasknumber")
		private  WebElement tasknumber;
		 
		 @FindBy(css = "img[src='themes/softed/images/select.gif'")
			private  WebElement plusbutton  ;

}
