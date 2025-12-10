package stepdefinition;

import static org.junit.Assert.assertTrue;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;

public class LoginSteps {
	
	WebDriver driver;
	LoginPage loginPage;
	
	
	@Given ("user is on the Swag Labs login page")
	public void on_login_page()
	{
			driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://www.saucedemo.com/");
	        loginPage = new LoginPage(driver);
	    

	}
    @When ("user enters valid username and password")
    public void enter_valid_username_and_password()
    {
    	loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
    

    }
    @And ("clicks the login button")
    public void clicks_the_login_button()
    {
    	  loginPage.clickLogin();

    }
    @Then ("user should be redirected to the products page")
    public void user_should_be_redirected_to_products_page()
    {
    	 assertTrue(loginPage.isOnProductsPage());
   
    
    }

    @Then("an error message should be displayed")
    public void displayed() {
        assertTrue(loginPage.isErrorDisplayed());
        driver.quit();
    }

    @When("user enters invalid username or password")
    public void userinvalid() {
        loginPage.enterUsername("invalid_user");
        loginPage.enterPassword("wrong_password");
    }


    

}
