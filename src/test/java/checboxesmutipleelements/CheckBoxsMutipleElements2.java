package checboxesmutipleelements;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class CheckBoxsMutipleElements2 {

	public static ChromeDriver driver;

	public static boolean isElementPresent(By by) {

		int size = driver.findElements(by).size();
		if (size == 0) {
			return false;
		} else {
			return true;
		}

	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.get("http://www.tizag.com/htmlT/htmlcheckboxes.php");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement block = driver.findElement(By.xpath("/html/body/table[3]/tbody/tr[1]/td[2]/table/tbody/tr/td/div[4]"));
		List<WebElement> checkboxes = block.findElements(By.name("sports"));	
		System.out.println("Total checkboxes: " + checkboxes.size());
		for(WebElement checkbox : checkboxes) {
			checkbox.click();
		}

	}

}
