package xpaths;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathByContains {
public static void main(String[] args) {
	
	WebDriver driver = new ChromeDriver();
	driver .manage().window().maximize();
	//driver.get("https://www.flipkart.com/");
	driver.get("https://demowebshop.tricentis.com/");
	
	//driver.findElement(By.xpath("(//input[contains(@title,'Search ')])[1]")).sendKeys("mobiles");
	String text = driver.findElement(By.xpath(" //div[contains(text(),'Copyright')]")).getText();
	System.out.println(text);
}
}
