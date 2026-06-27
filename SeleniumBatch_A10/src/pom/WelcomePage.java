package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class WelcomePage {

	// Declaration
	@FindBy(linkText = "Register")
	private WebElement regLink;

	@FindBy(linkText = "Log in")
	private WebElement loginLink;

	@FindBy(id = "small-searchterms")
	private WebElement textField;

	@FindBy(xpath = "//input[@value='Search']")
	private WebElement searchBtn;

	// Initialization
	public WelcomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	// calling getter methods
	public WebElement getRegLink() {
		return regLink;
	}

	public WebElement getLoginLink() {
		return loginLink;
	}

	public WebElement getTextField() {
		return textField;
	}

	public WebElement getSearchBtn() {
		return searchBtn;
	}

}
