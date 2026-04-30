package practice.SampleTest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitingTest {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testingbyk.netlify.app/");
		driver.findElement(By.id("loadDataBtn")).click();
		
		WebElement submitBtn = driver.findElement(By.id("submitBtn"));
		WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(submitBtn));
		submitBtn.click();
		
		WebElement result = driver.findElement(By.id("result"));
		System.out.println(result.getText());
		
		driver.quit();

	}

}
