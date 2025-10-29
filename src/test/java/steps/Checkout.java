package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Checkout {
    WebDriver driver;
    WebDriverWait wait;


    @Given("Customer is on the checkout page")
    public void customer_is_on_the_checkout_page() {
        // Initialize the browser here
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://askomdch.com/");
    }
    @When("Customer selects {string}")
    public void customer_selects(String string) {
        // Write code here that turns the phrase above into concrete actions
        System.out.println("tsting ");
    }
    @Then("{string} is selected")
    public void is_selected(String string) {
        // Write code here that turns the phrase above into concrete actions
        System.out.println("tsting ");
    }
    @Then("test mode warning message {string} is displayed")
    public void test_mode_warning_message_is_displayed(String string) {
        // Write code here that turns the phrase above into concrete actions
        System.out.println("tsting ");
    }

}
