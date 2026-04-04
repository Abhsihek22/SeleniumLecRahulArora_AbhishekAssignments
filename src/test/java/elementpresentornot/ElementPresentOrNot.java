package elementpresentornot;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ElementPresentOrNot {

	public static ChromeDriver driver;

	public static boolean isElementPresent(By by) {

		int size = driver.findElements(by).size();
		if (size == 0) {
			return true;
		} else {
			return false;
		}

	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.get("https://www.wikipedia.org/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		System.out.println(isElementPresent(By.xpath("//*[@id=\"js-link-box-en\"]/strong")));
		System.out.println(isElementPresent(By.xpath("//*[@id=\"js-link-box-ru\"]/strong")));
		System.out.println(isElementPresent(By.id("wikipedia25-cta-button2")));

	}

}
