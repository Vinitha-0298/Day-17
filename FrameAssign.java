package demo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameAssign {
	 
	public static void main(String[] args) throws InterruptedException  {
		WebDriver driver =  new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.tutorialspoint.com/selenium/practice/frames.php");
		driver.switchTo().frame(0);
		WebElement frame0 = driver.findElement(By.linkText("Selenium Tutorial"));
		frame0.click();
		Thread.sleep(3000);
		System.out.println(frame0.getText());
		driver.quit();

	}  

}
