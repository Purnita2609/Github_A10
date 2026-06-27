package xpaths;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathByAxis {
public static void main(String[] args) {
	
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("file:///C:/Users/singh/OneDrive/Desktop/MovieTable.html");
	
	WebElement c1 = driver.findElement(By.xpath("//td[text()='Dhurandhar']/following-sibling::td[2]"));
	System.out.println("Collection of Dhurandhar is: "+c1.getText());
}
}
