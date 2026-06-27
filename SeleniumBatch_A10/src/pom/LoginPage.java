package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	@FindBy (id = "Email")
	private WebElement emailTf;
	
	@FindBy (id="Password")
	private WebElement pwdTf;
	
	@FindBy (xpath = "//input[@value='Log in']")
	private WebElement loginBtn;
	
	public LoginPage(WebDriver driver) {
		PageFactory.initElements( driver,this);
		
		
	}

	public WebElement getEmailTf() {
		return emailTf;
	}

	public WebElement getPwdTf() {
		return pwdTf;
	}

	public WebElement getLoginBtn() {
		return loginBtn;
	}
}
