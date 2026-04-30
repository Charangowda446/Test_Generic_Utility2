package practice.SampleTest;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazonTest {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.amazon.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id='nav-flyout-iss-anchor']/div[2]/div/div[3]/span[1]/span")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("shoes");
		List<WebElement> Allele = driver.findElements(By.xpath("//div[@class='s-suggestion-container']"));
		
		for (WebElement ele : Allele) {
			System.out.println(ele.getText());
		}
		
		for (WebElement ele1 : Allele) {
			if (ele1.getText().contains("for women dressy casual")) {
				ele1.click();
			}
		}
			
		Thread.sleep(2000);
		driver.quit();
	}
}


		
		