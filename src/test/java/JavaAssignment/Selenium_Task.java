package JavaAssignment;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Selenium_Task {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/");

		WebElement element = driver.findElement(By.xpath("//a[text()='nopCommerce']"));
		Actions act = new Actions(driver);
		act.scrollToElement(element).perform();

		driver.findElement(By.xpath("//a[text()='Facebook']")).click();
		driver.findElement(By.xpath("//a[text()='YouTube']")).click();
		driver.findElement(By.xpath("//a[text()='Twitter']")).click();
		driver.findElement(By.xpath("//a[text()='Google+']")).click();

		Set<String> values = driver.getWindowHandles();
		Thread.sleep(2000);
		for (String value : values) {
			driver.switchTo().window(value);
			if (driver.getTitle().contains("YouTube")) {
				Thread.sleep(1000);
				driver.close();
				break;
			}
		}
		Set<String> values1 = driver.getWindowHandles();
		for (String value : values1) {
			driver.switchTo().window(value);
			if (driver.getTitle().contains("Google")) {
				driver.findElement(By.name("q")).sendKeys("Mobile", Keys.ENTER);
				Thread.sleep(2000);
				driver.close();
				break;
			}
		}
		for (String value : values1) {
			driver.switchTo().window(value);
			if (driver.getTitle().contains("X")) {
				driver.findElement(By.xpath("//span[text()='Create account']")).click();
				Thread.sleep(2000);
				driver.close();
				break;
			}
		}
		Set<String> values2 = driver.getWindowHandles();
		for (String value : values2) {
			driver.switchTo().window(value);
			if (driver.getTitle().contains("Facebook")) {

				WebElement email = driver.findElement(By.xpath("(//input[@name='email'])[2]"));
				email.click();
				email.sendKeys("raj@gmail.com");
				WebElement pass = driver.findElement(By.xpath("(//input[@name='pass'])[2]"));
				pass.click();
				pass.sendKeys("Raj@123");
				driver.close();
				break;

			}
		}
	}
}