package StepDefinition;

import java.awt.Window;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.github.dockerjava.api.model.Driver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Login {
	public static void main(String[]args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver =  new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		
//		Launching the URL
		driver.navigate().to("https://app-uat.scdfwms.gov.sg/auth2");
		String currentUrl = driver.getCurrentUrl();
		System.out.println("Current URL is ___________"+currentUrl);
		
//		Get the Current URL Title
		String title = driver.getTitle();
		System.out.println("Current Web Page Title is __________"+title);
		
//		Login Module
		
		WebElement Email = driver.findElement(By.xpath("//input[@placeholder='Email']"));
		Email.sendKeys("shradha_ios@mailinator.com");
		
		WebElement Password = driver.findElement(By.xpath("//input[@type='password']"));
		Password.sendKeys("Scdf@12345");
		
		WebElement LoginBtn = driver.findElement(By.xpath("//button[contains(text(),'Login')]"));
		LoginBtn.click();
		
//		DashBoard Module
		String currentUrl2 = driver.getCurrentUrl();
		System.out.println("Current URL _______"+currentUrl2);
		
		@Nullable
		String title2 = driver.getTitle();
		System.out.println("Current Page Title _______"+title2);
		
//		WebElement TotalUsers = driver.findElement(By.xpath("(//div[@class='label'])[1]"));
//		String text = TotalUsers.getText();
//		System.out.println(text);
		Thread.sleep(1000);
		WebElement UserCount = driver.findElement(By.xpath("(//div[@class='cont'])[1]"));
		String text2 = UserCount.getText();
		System.out.println("  ______"+text2);
		
		WebElement ActiveUser = driver.findElement(By.xpath("(//div[@class='cont'])[2]"));
		String text = ActiveUser.getText();
		System.out.println(" _____"+text);
		
		
		WebElement TrainingDetails = driver.findElement(By.xpath("(//div[@class='cardUpWrap'])[1]"));
		String text3 = TrainingDetails.getText();
		System.out.println(" ________"+text3);
		
		WebElement AssessmentDetails = driver.findElement(By.xpath("(//div[@class='cardUpWrap'])[2]"));
		String text4 = AssessmentDetails.getText();
		System.out.println(" ________"+text4); 
		
//		Get Assessment Details from the Dashboard
		
//	WebElement AssessmentList = driver.findElement(By.xpath("(//div[@class='scrollTraining'])[2]"));
//		List<WebElement> Assessmentitems = AssessmentDetails.findElements(By.xpath(".//div"));
//	
//	for(WebElement List :Assessmentitems) {
//			System.out.println(List.getText());
//		}
		
		
		
		
//		Navigation Bar
		
		WebElement MenuBtn = driver.findElement(By.xpath("//button[@class='sidebar-toggle']"));
		MenuBtn.click();
		
		
//		USer Management module
//		WebElement UserManagement = driver.findElement(By.xpath("//a[contains(text(),'User Management')]"));
//		UserManagement.click();
		
//		Manage Teams
		
		WebElement ManageTeams = driver.findElement(By.xpath("//a[contains(text(),'Manage Teams')]"));
		ManageTeams.click();
		
		String title3 = driver.getTitle();
		System.out.println("Current page URL Title _________"+title3);
		
		WebElement TeamCount = driver.findElement(By.xpath("(//div[@class='title'])[2]"));
		String text5 = TeamCount.getText();
		System.out.println("Total Team count _________"+text5);
		
		
//		Over view of Teams LIst, without clicking View more options
		
		
		WebElement TeamCard = driver.findElement(By.xpath("(//div[@class='col-xl-4 col-lg-4 col-md-6'])"));
		List<WebElement> Team = driver.findElements(By.xpath("(//div[@class='col-xl-4 col-lg-4 col-md-6'])"));
//		List<WebElement> Cards= TeamCard.findElements(By.xpath(".//div"));
		for(WebElement Teams: Team) {	
			System.out.println(Teams.getText());
		}
		
		
//		JavascriptExecutor j= (JavascriptExecutor)driver;
//		j.executeScript("Window.scrollBy(0,500);");
//		Thread.sleep(1000);
//		WebElement ViewMoreBtn = driver.findElement(By.xpath("//button[contains(text(),'View More')]"));
//		ViewMoreBtn.click();

		
//		-------------------------------------------------------------------------------
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		JavascriptExecutor js = (JavascriptExecutor) driver;
//
//		while (true) {
//		    try {
//		        WebElement viewMoreBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(
//		                By.xpath("//button[contains(text(),'View More')]")
//		        ));
//
//		        // Scroll until button is visible
//		        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", viewMoreBtn);
//		        Thread.sleep(600);
//
//		        try {
//		            viewMoreBtn.click();
//		        } catch (ElementClickInterceptedException e) {
//		            // If normal click fails → Use JavaScript click
//		            js.executeScript("arguments[0].click();", viewMoreBtn);
//		        }
//
//		        Thread.sleep(1000); // wait for new cards to load
//
//		    } catch (Exception e) {
//		        break; // No more View More button → exit loop
//		    }
//		}
//
//		
//		WebElement TeamCard1 = driver.findElement(By.xpath("(//div[@class='col-xl-4 col-lg-4 col-md-6'])"));
//		List<WebElement> Team1 = driver.findElements(By.xpath("(//div[@class='col-xl-4 col-lg-4 col-md-6'])"));
////		List<WebElement> Cards= TeamCard.findElements(By.xpath(".//div"));
//		for(WebElement Teams1: Team1) {	
//			System.out.println(Teams1.getText());
//		}
//		---------------------------------------------------------------------------------
		
		
		//ignore
//		WebElement TeamCard = driver.findElement(By.xpath("(//div[@class='fade tab-pane active show'])"));
//		List<WebElement> Team = driver.findElements(By.xpath("(//div[@class='fade tab-pane active show'])"));
////		List<WebElement> Cards= TeamCard.findElements(By.xpath(".//div"));
//		for(WebElement Teams: Team) {	
//			System.out.println(Teams.getText());
//		}
		
		
		
//		Clicking the View more when it is enabled, then get all the cards values and prit the values 
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		while(true) {
//			try {
//				WebElement ViewMoreBtn = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[contains(text(),'View More')]")));
//			
////			view More btn Xpath	
////				WebElement ViewMoreBtn = driver.findElement(By.xpath("//button[contains(text(),'View More')]"));
//				
//				ViewMoreBtn.click();
////				Thread.sleep(1000);
//				
//		}catch(Exception e) {
//			break;
//		}
//		
//		}
//		
		

	//Trainigs Module 
		
		Thread.sleep(1000);
		WebElement TrainingsTab = driver.findElement(By.xpath("//button[contains(text(),'Trainings')]"));
		TrainingsTab.click();
		
		
		
//		Manage Trainings 
		WebElement ManageTrainingstab = driver.findElement(By.xpath("//a[contains(text(),'Manage Trainings')]"));
		ManageTrainingstab.click();
//		Create Trainings
		WebElement createTrainingBtn = driver.findElement(By.xpath("//button[contains(text(),'Create Training')]"));
		createTrainingBtn.click();
//		Training program
		WebElement Program = driver.findElement(By.xpath("//input[@placeholder='Enter training program']"));
		Program.sendKeys("SampleTest");
//		Training Name
		WebElement Name = driver.findElement(By.xpath("//input[@placeholder='Enter Training Name']"));
		Name.sendKeys("Test UAT Create training");
//		trainingDescription
		WebElement Desc = driver.findElement(By.xpath("//textarea[@name='trainingDescription']"));
		Desc.sendKeys("Testing Desc for UAT training");
		
		
		
//		
//		WebElement FromDate = driver.findElement(By.xpath("//input[@placeholder='DD/MM/YYYY']"));
		// Get today's date in DD/MM/YYYY format
		LocalDate today = LocalDate.now();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		String formattedDate = today.format(formatter);

		// Locate the date input and enter the value
		WebElement FromDate = driver.findElement(By.xpath("(//input[@placeholder='DD/MM/YYYY'])[1]"));
		FromDate.clear();
		FromDate.sendKeys(formattedDate);
		
		//Get To date 
		
		WebElement ToDate = driver.findElement(By.xpath("(//input[@placeholder='DD/MM/YYYY'])[2]"));
		ToDate.clear();
		ToDate.sendKeys(formattedDate);
		
//		----------------------------------------------------------------------------------------------
		//Time Format -  From Time
//		LocalTime currentTime = LocalTime.now();
//		String formattedTime = currentTime.format(DateTimeFormatter.ofPattern("HH:mm"));
//		WebElement FromTime = driver.findElement(By.xpath("(//input[@placeholder='HH:MM'])[1]"));
//		FromTime.clear();
//		FromTime.sendKeys(formattedTime);
//		
////		Time Format - to Time 
//		WebElement ToTime = driver.findElement(By.xpath("(//input[@placeholder='HH:MM'])[2]"));
//		ToTime.clear();
//		ToTime.sendKeys(formattedTime);
//		----------------------------------------------------------------------------------------------
//		import java.time.LocalTime;
//		import java.time.format.DateTimeFormatter;

		// Time format
		DateTimeFormatter formatter1 = DateTimeFormatter.ofPattern("HH:mm");

		// Get current time
		LocalTime currentTime = LocalTime.now();
		String startTime = currentTime.format(formatter1);

		// Set Start Time (From Time)
		WebElement FromTime = driver.findElement(By.xpath("(//input[@placeholder='HH:MM'])[1]"));
		FromTime.clear();
		FromTime.sendKeys(startTime);

		// Add 5 minutes to current time
		LocalTime endTimeValue = currentTime.plusMinutes(5);
		String endTime = endTimeValue.format(formatter1);

		// Set End Time (To Time)
		WebElement ToTime = driver.findElement(By.xpath("(//input[@placeholder='HH:MM'])[2]"));
		ToTime.clear();
		ToTime.sendKeys(endTime);

		// Optional: press TAB or ENTER to close picker
		ToTime.sendKeys(Keys.TAB);

		
//Team Station Selection 

		Thread.sleep(500);
//		WebElement Stn = driver.findElement(By.xpath("(//div[@class='css-19bb58m'])[1]"));
//		Stn.click();
//		Stn.click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		// Step 1: Open Dropdown
		WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(
		        By.xpath("//div[contains(@class,'css-13cymwt-control')]")
		));
		dropdown.click();

		// Step 2: Type to filter
		WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(
		        By.id("react-select-2-input")
		));
		input.sendKeys("S12");

		// Step 3: Select Option
		WebElement option = wait.until(ExpectedConditions.elementToBeClickable(
		        By.xpath("//div[contains(text(),'S12')]")
		));
		option.click();

		// Step 4: Press Enter
		input.sendKeys(Keys.ENTER);



		
		
		
		
		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));

		// 1. Open dropdown
		WebElement dropdown1 = wait1.until(ExpectedConditions.elementToBeClickable(
		        By.xpath("//div[contains(@class,'css-13cymwt-control')]")
		));
		dropdown1.click();

		// 2. Locate input and type
		WebElement input1 = wait1.until(ExpectedConditions.visibilityOfElementLocated(
		        By.id("react-select-3-input")
		));
		input1.sendKeys("UAT");

		// 3. Wait for the dropdown option to appear
		WebElement TeamName = wait1.until(ExpectedConditions.elementToBeClickable(
		        By.xpath("//div[contains(@class,'option') and contains(text(),'UAT team')]")
		));
		TeamName.click();

		// 4. Confirm selection
		input1.sendKeys(Keys.ENTER);


//		Create Training Button click
		WebElement createBtn = driver.findElement(By.xpath("//button[contains(text(),'Create New Training')]"));
		createBtn.click();
		
//  Success Screen
		WebElement Success = driver.findElement(By.xpath("//div[@class='modal-body']"));
		System.out.println(Success.getText());
		
		
		WebElement Closebtn = driver.findElement(By.xpath("//button[contains(text(),'Okay')]"));
		Closebtn.click();
//  =====================================================================================================

		
//		Navigate to the Live Training data module 
		System.out.println("\n\n\n\n\n");

		WebElement LiveData = driver.findElement(By.xpath("//a[contains(text(),'Live Training Data')]"));
		LiveData.click();
		
//		WebElement cards1 = driver.findElement(By.xpath("//div[@class='gridd20 row']"));
		WebElement cards1 = driver.findElement(By.xpath("//div[@class='col' ]"));
		List<WebElement> Card = driver.findElements(By.xpath("//div[@class='col' ]"));
		for(WebElement cards_data : Card) {
			System.out.println(cards_data.getText());
		}
		
		System.out.println("\n\n\n\n\n");

		
		
		WebElement TopList = driver.findElement(By.xpath("//div[@class='liveTrainingSide']"));
		List<WebElement> TopList_Data = driver.findElements(By.xpath("//div[@class='liveTrainingSide']"));
		for(WebElement Top_user_data : TopList_Data) {
			System.out.println(Top_user_data.getText());
		}
		
		Thread.sleep(1000);
		
		
//		--------------------------------------------------------------------------------------------------------------
//		Live Training View   &&   Live Training Map_view
		
		
		WebElement Live_View = driver.findElement(By.xpath("//a[contains(text(),'Live Training View')]"));
		Live_View.click();
		
		Thread.sleep(1000);
		
		
		WebElement Live_Map_View = driver.findElement(By.xpath("//a[contains(text(),'Live Training Map View')]"));
		Live_Map_View.click();
		
		
		
	//  =====================================================================================================

//		Live Training completed data
		
		System.out.println("\n\n\n\n\n");

		
		WebElement Completed_Data = driver.findElement(By.xpath("//a[contains(text(),'Completed Trainings')]"));
		Completed_Data.click();
		
		Thread.sleep(1500);
		
		List<WebElement> Headers_completed_data = driver.findElements(By.xpath("//div[@class='card-header d-flex align-items-center justify-content-between border-bottom-0']"));
		for(WebElement Completed_Details :Headers_completed_data ) {
			System.out.println(Completed_Details.getText());
		}
		
		
		System.out.println("\n\n\n\n\n");

		
		List<WebElement> Training_Time = driver.findElements(By.xpath("//div[@class='labelCount']"));
		for(WebElement TrainingDetails_Date_Time :Training_Time ) {
			System.out.println(TrainingDetails_Date_Time.getText());
		}
		
		System.out.println("\n\n\n\n\n");

		
		
		List<WebElement> Com_data = driver.findElements(By.xpath("//div[@class='col-xl-3 col-lg-4 col-md-6']"));
		
		for(WebElement CompletedTrainingData :Com_data) {
			System.out.println(CompletedTrainingData.getText());
		}
		
		
		System.out.println("\n\n\n\n\n");

//		=============================================================================================================
		
		
//		Completed Training Map View 
		
		WebElement Com_Map_view = driver.findElement(By.xpath("//a[contains(text(),'Completed Trainings Map View')]"));	
		Com_Map_view.click();
		
//		Map_View
		
		Thread.sleep(1500);
		List <WebElement >Headers_Com_Map_view = driver.findElements(By.xpath("//div[@class='card-header d-flex align-items-center justify-content-between border-bottom-0']"));
		for(WebElement Headers_Com_Map : Headers_Com_Map_view ) {
			System.out.println(Headers_Com_Map.getText());
		}
		
		System.out.println("\n\n\n");
		Thread.sleep(1500);

		List<WebElement> CompletedMap_Training_data = driver.findElements(By.xpath("//div[@class='labelCount']"));
		for(WebElement Completed_Training_Map_Date_Time :CompletedMap_Training_data ) {
			System.out.println(Completed_Training_Map_Date_Time.getText());
			
			System.out.println("\n\n\n");
		}
		
//		To get the map user data
		Thread.sleep(1500);

		List<WebElement> Map_user_data = driver.findElements(By.xpath("//div[@class='no-data-overlay']"));
		for(WebElement completed_Map_User_data : Map_user_data) {
			System.out.println(completed_Map_User_data.getText());
			System.out.println("\n\n\n");

		}
		
//		Navigate to Tile view
//		Thread.sleep(1500);
//		WebElement Tile_view_Map_module = driver.findElement(By.xpath("//a[contains(text(),'Tiles View')]"));
		
//		=============================================================================================================
		
		
		
		
		
		
		
		
		
	}

}
