package stepDefinitions;

import Listener.TestContext;
import helpers.CheckUtil;
import helpers.ExcelHelpers;
import helpers.PropertiesHelpers;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Step;
import org.testng.Assert;
import pageobject.LoginPO;
import pageobject.MenuPO;
import pageobject.RequestWaitingPO;

import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

import static keywords.WebUI.*;

/**
 * @author binhht
 * create-date: 5/23/2025 10:56 AM
 * project-name: Selenium
 */
public class CommonStep {

    private LoginPO loginPO;
    private MenuPO menuPO;
    private RequestWaitingPO requestWaitingPO;

    public CommonStep(TestContext testContext) {
        loginPO = testContext.getLogin();
        menuPO = testContext.getMenuPO();
        requestWaitingPO = testContext.getRequestWaitingPO();
    }

    @Given("User go on the BVBank login page")
    @Step("Given user go on the BVBank login page")
    public void userGoOnTheBVBankLoginPage() throws InterruptedException {
        openURL(PropertiesHelpers.getValue("URL"));
       /* List<Map< String, String >> items = dataTable.asMaps();
        for (Map < String, String > item: items) {
            String username = item.get("username");
            String password = item.get("password");
            loginPO.clickUsername();
            loginPO.setInputUsername(username);
            loginPO.clickPassword();
            loginPO.setInputPassword(password);

        }*/
    }

    @When("User enter valid {string} into username field and {string} into password field")
    public void userEnterValidIntoUsernameField(String arg0, String arg1) {
        loginPO.clickUsername();
        loginPO.setInputUsername(arg0);
        loginPO.clickPassword();
        loginPO.setInputPassword(arg1);
        //menuPO = loginPO.clickBtnSubmit();
    }
    @When("User enter valid {string} into username field")
    public void userEnterValidIntoUsernameField(String username) {
        //loginPO.clickUsername();
        loginPO.setInputUsername(username);
    }
    @And("User enter valid {string} into password field")
    public void userEnterValidIntoPasswordField(String password) {
       // loginPO.clickPassword();
        loginPO.setInputPassword(password);
    }

    @And("User click the Login button")
    @Step("And user click the Login button")
    public void userClickTheLoginButton() {
        menuPO = loginPO.clickBtnSubmit();
    }

    @Then("User should be logged in successfully to the BVBank portal")
    @Step("Then User should be logged in successfully to the BVBank portal")
    public void userShouldBeLoggedInSuccessfullyToTheBVBankPortal() {
        Assert.assertEquals(menuPO.getTitleH1(),"Tỷ giá mua bán giữa ĐVKD - Hội sở");
    }

    @Given("User click menu processing in menu page")
    @Step("Given User click menu processing in menu page")
    public void userClickMenuProcessingInMenuPage() {
        requestWaitingPO = menuPO.clickMenuProcessing();
    }


    @Given("User go on the BVBank login page and insert username invalid")
    @Step("Given User go on the BVBank login page and insert username invalid")
    public void userGoOnTheBVBankLoginPageAndInsertUsernameInvalid(DataTable dataTable) {
        List<Map< String, String >> items = dataTable.asMaps();

        for (Map < String, String > item: items) {
            String password = item.get("password");
            //loginPO.clickUsername();
           // if(CheckUtil.isNullOrEmpty(username)){
            loginPO.setInputUsername("");
           // }
            loginPO.clickPassword();
            loginPO.setInputPassword(password);

        }
    }


    @When("User enter valid into field username and password")
    @Step("When user enter valid into field username and password")
    public void userEnterValidIntoFieldUsernameAndPassword(DataTable dataTable) {
        TestContext.setNextScenarioScopedId();
        TestContext.addDataTable(TestContext.getNextScenarioScopedId(),dataTable);
        List<Map< String, String >> items = dataTable.asMaps();
        for (Map < String, String > item: items) {
            String username = item.get("username");
            String password = item.get("password");

            //loginPO.clickUsername();
             if(!CheckUtil.isNullOrEmpty(username)){
                loginPO.setInputUsername(username);
             }
            //loginPO.clickPassword();
            if(!CheckUtil.isNullOrEmpty(password)) {
                loginPO.setInputPassword(password);
            }

        }

    }

    @When("User go on the BVBank login page and insert username empty")
    @Step("When User go on the BVBank login page and insert username empty")
    public void userGoOnTheBVBankLoginPageAndInsertUsernameEmpty(DataTable dataTable) {
        TestContext.setNextScenarioScopedId();
        TestContext.addDataTable(TestContext.getNextScenarioScopedId(),dataTable);
        List<Map< String, String >> items = dataTable.asMaps();
        for (Map < String, String > item: items) {
            String username = item.get("");
            String password = item.get("password");
            //loginPO.clickUsername();
            // if(CheckUtil.isNullOrEmpty(username)){
            loginPO.setInputUsername(username);
            // }
            loginPO.setInputPassword(password);
            loginPO.clickPassword();
        }
    }

    @When("User go on the BVBank login page and insert password empty")
    @Step("When User go on the BVBank login page and insert password empty")
    public void userGoOnTheBVBankLoginPageAndInsertPasswordEmpty(DataTable dataTable) {
        TestContext.setNextScenarioScopedId();
        TestContext.addDataTable(TestContext.getNextScenarioScopedId(),dataTable);
        List<Map< String, String >> items = dataTable.asMaps();
        for (Map < String, String > item: items) {
            String username = item.get("username");
            String password = item.get("");
            //loginPO.clickUsername();
            if(!CheckUtil.isNullOrEmpty(username)){
                loginPO.setInputUsername(username);
            }
            //loginPO.clickPassword();
                loginPO.setInputPassword(password);
        }
    }

}
