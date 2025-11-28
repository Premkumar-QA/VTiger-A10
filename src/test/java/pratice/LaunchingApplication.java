package pratice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LaunchingApplication {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.facebook.com/login/");
		Thread.sleep(1000);
		WebElement emailTextFeild=driver.findElement(By.xpath("//input[@name='email']"));
		emailTextFeild.sendKeys("Prem@gmail.com");
		Thread.sleep(1000);
		driver.navigate().refresh();
		Thread.sleep(2000);
		emailTextFeild.sendKeys("Prem@gmail.com");
	}

}
