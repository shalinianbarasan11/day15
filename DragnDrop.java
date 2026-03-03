/* Dragndrop the images from "Photo Manager" to "Trash" also include a logic in ur script to ensure that the dropped item 
 added to the trash*/
package seleniumpractice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DragnDrop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      WebDriver driver = new ChromeDriver();
      driver.manage().window().maximize();
      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
      driver.get("https://www.globalsqa.com/demo-site/draganddrop/");
      WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
      wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.className("demo-frame")));
      List<WebElement> src = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//ul[@id=\"gallery\"]/li/img")));
      WebElement desti = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id=\"trash\"]")));
     Actions act = new Actions(driver);
     for (WebElement img : src) {
         act.dragAndDrop(img, desti).perform();
     }

     if(driver.findElements(By.id("trash")).size() > 0) {
         System.out.println("Image draged");
     
     } else {
         System.out.println("image failed");
     }
      
	}

}
