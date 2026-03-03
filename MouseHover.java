package seleniumpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHover {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 WebDriver driver = new ChromeDriver();
	      driver.manage().window().maximize();
	      driver.get("https://www.globalsqa.com/");
	      WebElement hover = driver.findElement(By.linkText("FREE EBOOKS"));
	      Actions act = new Actions(driver);
	      act.moveToElement(hover).perform();
	      driver.findElement(By.linkText("Free Machine Learning Ebooks")).click();
	      
		
	}

}
