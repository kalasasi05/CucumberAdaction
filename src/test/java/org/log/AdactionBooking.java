package org.log;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import cucumber.api.java.en.And;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;

public class AdactionBooking {
	
	WebDriver driver;
	
	@Given("is on Adactin login page")
	public void is_on_Adactin_login_page() {
		
		WebDriverManager.chromedriver().setup();
		driver= new ChromeDriver();
		driver.get("https://adactinhotelapp.com/");
		driver.manage().window().maximize();
		
		
		
		
	   
	}

	@When("User enters username and password")
	public void user_enters_username_and_password() {
		
		driver.findElement(By.name("username")).sendKeys("Kalasasi14");
		driver.findElement(By.id("password")).sendKeys("Kalasasi@142356");
		
	    
	}

	@Then("ser clicks login button")
	public void ser_clicks_login_button() {
		
		driver.findElement(By.id("login")).click();
	    
	}

	@And("User should navigate to search hotel page")
	public void user_should_navigate_to_search_hotel_page() {
		
		
		
		WebElement Location = driver.findElement(By.name("location"));
		Select select = new Select(Location);
		select.selectByVisibleText("Brisbane");
		
		WebElement hotels = driver.findElement(By.name("hotels"));
		Select SelectHotel = new Select(hotels);
		
		List<WebElement> Hoteloptions = SelectHotel.getOptions();
		int Hotelsize = Hoteloptions.size();
		System.out.println("Hotel Count : " + Hotelsize);
		
		SelectHotel.selectByIndex(3);
		
		WebElement firstSelectedOption = SelectHotel.getFirstSelectedOption();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		System.out.println("Selected Hotel Name is :" + firstSelectedOption.getText());
		
		for (int i = 0; i < Hoteloptions.size(); i++) {
			WebElement webElement = Hoteloptions.get(i);
			String text = webElement.getText();
			
			
			System.out.println("Hotel List: " );
			
			System.out.println(text);
			
			
			
		}
		
		WebElement Roomtype = driver.findElement(By.name("room_type"));
		Select selectroomtype  = new Select(Roomtype);
		
		selectroomtype.selectByVisibleText("Double");
		
		WebElement roomnos = driver.findElement(By.name("room_nos"));
		
		Select selectroomno = new Select(roomnos);
		
		selectroomno.selectByVisibleText("2 - Two");
		
		driver.findElement(By.name("datepick_in")).clear();
		driver.findElement(By.name("datepick_in")).sendKeys("14/04/2026");
		
		
		driver.findElement(By.name("datepick_out")).clear();
		driver.findElement(By.name("datepick_out")).sendKeys("20/04/2026");
		
		WebElement adultcount = driver.findElement(By.name("adult_room"));
		
		Select selectadult = new Select(adultcount);
		
		selectadult.selectByVisibleText("2 - Two");
		
		
		
		WebElement childroom = driver.findElement(By.name("child_room"));
		
		Select selectchild = new Select(childroom);
		
		selectchild.selectByVisibleText("2 - Two");
		
		
		
		
	    
	}


}
