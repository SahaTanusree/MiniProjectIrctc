package com.tanusree.selenium;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MiniProjectIntrim {	
	public static void HandleAlert(WebDriver driver) {
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
		try {
			
			Alert myAlert=wait.until(ExpectedConditions.alertIsPresent());
			myAlert.accept();
			System.out.println("Alert Handled.....");
		}catch(Exception e) {
			try {
				WebElement ok=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@class=\"btn btn-primary\" and @type=\"submit\"]")));  
				ok.click();
				System.out.println("Popup Handled.....");
			}catch(Exception E) {
				System.out.println("No alert Appeared !!");
			}			
		}
	}
	public static void From(WebDriver driver) {
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
		try {
			WebElement from=wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#origin input.ui-autocomplete-input")));
			from.clear();
			from.click();
			from.sendKeys("Hyd");
			wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[contains(.,'HYDERABAD DECAN - HYB')]"))).click();
			System.out.println("From: HYDERABAD DECAN - HYB");
		}catch(Exception e) {
			System.out.println("HYDERABAD DECAN - HYB is not present in the From Section....");
		}
	}
	public static void To(WebDriver driver) {
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
		try {
			WebElement to=wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#destination input.ui-autocomplete-input")));
			to.clear();
			to.click();
			to.sendKeys("pune");
			wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[contains(.,'PUNE JN - PUNE')]"))).click();
			System.out.println("To: PUNE JN - PUNE");
		}catch(Exception e) {
			System.out.println("PUNE JN - PUNE is not present in the To Section.....");
		}
	}
	public static void SelectDayAfterFourDays(WebDriver driver) {
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
		try {
			LocalDate date = LocalDate.now().plusDays(4);
	        String dateStr = date.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
	        WebElement dateInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p-calendar[@id='jDate']//input")));
	        dateInput.click();
	        Actions action=new Actions(driver);
	        action.contextClick().perform();
	        dateInput.sendKeys(Keys.chord(Keys.CONTROL, "a"));
	        dateInput.sendKeys(dateStr);
	        dateInput.sendKeys(Keys.TAB);
	        System.out.println("DD-MM-YYYY: " + dateStr);
			
		}catch(Exception e) {
			System.out.println("Date Selected Failed!!!");
		}
		
	}
	public static void SelectSleeperClass(WebDriver driver) {
		JavascriptExecutor js=(JavascriptExecutor)driver;
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
		try {
			WebElement menu=wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#journeyClass .ui-dropdown-trigger")));
			try {
				menu.click();
			}catch(Exception e) {
				js.executeScript("arguments[0].click();", menu);
			}
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.ui-dropdown-panel")));
	        WebElement sleeperOption = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[contains(@class,'ui-dropdown-item')]//span[contains(translate(.,'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'),'SLEEPER')]")));
	        js.executeScript("arguments[0].scrollIntoView(true);", sleeperOption);
	        try {
	        	sleeperOption.click(); 	
	        }catch(Exception e) {
				js.executeScript("arguments[0].click();", sleeperOption);
			}
			System.out.println("All Classes: Sleeper(SL)");
		}catch(Exception e) {
			System.out.println("Sleeper class is not found !!!");
		}
	}
	public static void checkboxPersonWithDisabilityConcession(WebDriver driver) {
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
		try {
			
			try {
				WebElement pwdc= wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("concessionBooking")));
				pwdc.click();
			}catch(Exception e) {
				WebElement checkBox=wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("label[for='concessionBooking']")));
				checkBox.click();
				
			}
			 WebElement popupOkBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[@class=\"ui-button-text ui-clickable\"]")));
			 popupOkBtn.click();
			 System.out.println("Check Box Selected");
			 System.out.println("PopUp Handled");
			
		}catch(Exception e) {
			System.out.println("Check Box Not Selected....");
		}
		
	}
	public static void searchTrains(WebDriver driver) {
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@class=\"search_btn train_Search\"]"))).click();
			System.out.println("Search Trains Clicked");
		}catch(Exception e) {
			System.out.println("Button Not Found");
		}
		
		
	}
	public static void SearchTrainList(WebDriver driver) {
		WebDriverWait waitTrain=new WebDriverWait(driver,Duration.ofSeconds(10));
		try {
			List<WebElement> trains = waitTrain.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//div[@class='col-sm-5 col-xs-11 train-heading']")));
			System.out.println("Train Name   Train Number");
			for(WebElement train:trains) {
				System.out.println(train.getText());
			}
		    System.out.println("Total Number of train:"+trains.size());
			
		}catch(Exception e) {
			 System.out.println("No trains Found");
		}
		
	}
	public static void ScreenShot(WebDriver driver) throws IOException {
		try {
			TakesScreenshot ts = (TakesScreenshot) driver;
	        File src = ts.getScreenshotAs(OutputType.FILE);
	        File dest = new File("C:\\Users\\2461316\\eclipse-workspace\\SeleniumPractice1\\screenshot.png");
	        FileHandler.copy(src, dest);
	        System.out.println("Screenshot captured!");	        
		}catch(Exception e) {
			System.out.println("Screenshot not capturerd");
		}
		
	}

	public static void main(String[] args) throws Exception{
		// Multi Browser automation (Chrome and Edge)
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter which browser do you want to Automate(Chrome/Edge):");
		String browser= sc.nextLine();
		WebDriver driver;
		if(browser.equalsIgnoreCase("Chrome")) {
			driver=new ChromeDriver();
		}else if(browser.equalsIgnoreCase("Edge")) {
			driver=new EdgeDriver();
		}else {
			throw new RuntimeException("Browser not Supported");
		}
		driver.get(" https://www.irctc.co.in ");
		driver.manage().window().maximize();
		HandleAlert(driver) ;
		From(driver);
		To(driver);
		SelectDayAfterFourDays( driver);
		SelectSleeperClass(driver);
		checkboxPersonWithDisabilityConcession(driver);
		searchTrains(driver);
		SearchTrainList(driver);
		ScreenShot(driver);
		driver.quit();
	}

}
