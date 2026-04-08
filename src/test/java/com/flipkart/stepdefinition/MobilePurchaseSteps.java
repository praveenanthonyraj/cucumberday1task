package com.flipkart.stepdefinition;

import java.time.Duration;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;

public class MobilePurchaseSteps {
	static WebDriver driver;
	@Given("user launches flipkart application")
	public void user_launches_flipkart_application() {
		//WebDriverManager.edgedriver().setup();
		System.setProperty("Webdriver.edge.driver","C:\\PraveenWorkSpace\\PraveenWorkSpace\\cucumberday1\\target\\msedgedriver.exe");
		driver = new EdgeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}

	@Given("user login into flipkart")
	public void user_login_into_flipkart() {
		 WebElement element = driver.findElement(By.xpath("//span[text()='✕']"));
		    element.click();
	    
	}

	@When("User search the mobile")
	public void user_search_the_mobile() {
		WebElement search = driver.findElement(By.xpath("(//input[@placeholder='Search for Products, Brands and More'])[1]"));
        search.sendKeys("realme mobile");
        search.sendKeys(Keys.ENTER);     
	}

	@When("User choose the mobile and doing payments")
	public void user_choose_the_mobile_and_doing_payments() {
		driver.findElement(By.xpath("(//div[@class='RG5Slk'])[1]")).click();
	   
	}

	@Then("user receive order confrimation message")
	public void user_receive_order_confrimation_message() {
		System.out.println("window");
	}
	@When("User search the mobile by using one dim list")
	public void user_search_the_mobile_by_using_one_dim_list(DataTable dataTable) {
		List<String> mobileList = dataTable.asList(String.class);
		WebElement search = driver.findElement(By.xpath("(//input[@placeholder='Search for Products, Brands and More'])[1]"));
        search.sendKeys(mobileList.get(0));
        search.sendKeys(Keys.ENTER);    
	   
	}
	@When("User search the mobile by using one dim map")
	public void user_search_the_mobile_by_using_one_dim_map(DataTable dataTable) {
		Map<String, String> Map = dataTable.asMap(String.class, String.class);
		String mobile = Map.get("phone2");
		WebElement search = driver.findElement(By.xpath("(//input[@placeholder='Search for Products, Brands and More'])[1]"));
        search.sendKeys(mobile);
        search.sendKeys(Keys.ENTER);    
	    
	}
	@When("User search the mobile {string}")
	public void user_search_the_mobile(String name) {
		WebElement search = driver.findElement(By.xpath("(//input[@placeholder='Search for Products, Brands and More'])[1]"));
        search.sendKeys(name);
        search.sendKeys(Keys.ENTER); 
	   
	}



}
