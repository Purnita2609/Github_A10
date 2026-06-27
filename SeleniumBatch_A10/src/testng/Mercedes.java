package testng;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Mercedes {
@Test
public void launch() {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	driver.get("https://www.mercedes-benz.co.in/?srsltid=AfmBOorbKfy4sFKhENGm-lT5MQ-VahAKEkmUpeWM-OurFckTXrYjYKHS");
	Reporter.log("Mercedes is launched",true);
}
}
