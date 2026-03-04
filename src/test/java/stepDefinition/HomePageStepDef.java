package stepDefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.Homepage;

public class HomePageStepDef {

    private Homepage homePage=
    	this.homePage = new Homepage(Hook.getDriver());
    
@Given("user calls BestBuy homepage")
public void user_calls_BestBuy_homepage() {
    // Write code here that turns the phrase above into concrete actions
    throw new io.cucumber.java.PendingException();
}

@When("user search for a product")
public void user_search_for_a_product() {
    // Write code here that turns the phrase above into concrete actions
	homePage.searchProduct("Books");
    throw new io.cucumber.java.PendingException();
}

@Then("user is redirected to PLP page")
public void user_is_redirected_to_plp_page() {
    // Write code here that turns the phrase above into concrete actions
    throw new io.cucumber.java.PendingException();
}
}
