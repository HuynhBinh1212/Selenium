package stepDefinitions;

import Listener.TestContext;
import helpers.ExcelHelpers;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pageobject.CreateTicketPO;
import pageobject.MenuPO;

/**
 * @author binhht
 * create-date: 5/21/2025 10:49 AM
 * project-name: Selenium
 */
public class NewTicketStep {
    private MenuPO menuPO;
    private CreateTicketPO createTicketPO;

    public NewTicketStep(TestContext testContext) {
        menuPO = testContext.getMenuPO();
        createTicketPO = testContext.getCreateTicketPO();
    }

    @Given("User click menu create in menu page")
    public void userClickMenuCreateInMenuPage() {
        createTicketPO =  menuPO.clickMenuCreate();
    }

    @When("User enter valid infor field")
    public void userEnterValidInforField() {
        ExcelHelpers.setExcelFile("src/test/Data_AMS.xlsx", "create");
        createTicketPO.setUniqueIdValueInput(ExcelHelpers.getCellData("uniqueIdValue",1));
        createTicketPO.setCustomerTypeSelect(ExcelHelpers.getCellData("customerType",1));
        createTicketPO.setCustomerCodeInput(ExcelHelpers.getCellData("customerCode",1));
        createTicketPO.setCustomerNameInput(ExcelHelpers.getCellData("customerName",1));
        createTicketPO.setTransactionType_Dropdown(ExcelHelpers.getCellData("transactionType",1));
        createTicketPO.setCurrencyTypeDropdown(ExcelHelpers.getCellData("currencyType",1));
        createTicketPO.setQuantityInput(ExcelHelpers.getCellData("quantity",1));
        createTicketPO.setTransactionProductDropdown(ExcelHelpers.getCellData("transactionProduct",1));
        createTicketPO.setInternalExchangeRateInput(ExcelHelpers.getCellData("internalExchangeRate",1));
        createTicketPO.setCustomerExchangeRateInput(ExcelHelpers.getCellData("customerExchangeRate",1));
       // createTicketPO.setTransactionDateInput(ExcelHelpers.getCellData("transactionDate",1));
        //createTicketPO.setEffectDateInput(ExcelHelpers.getCellData("effectDate",1));
        createTicketPO.setBuySellCurrencyDropdown(ExcelHelpers.getCellData("buySellCurrency",1));
        createTicketPO.setPaymentMethodWithCustomerDropdown(ExcelHelpers.getCellData("paymentMethodWithCustomer",1));
        createTicketPO.setIntroducerCodeInput(ExcelHelpers.getCellData("introducerCode",1));
        createTicketPO.setNoteTextarea(ExcelHelpers.getCellData("note",1));

    }

    @And("User click the Create button")
    public void userClickTheCreateButton() {
        createTicketPO.clickCreateNewButton();
    }

    @Then("User should be create successfully")
    public void userShouldBeCreateSuccessfully() {
        Assert.assertEquals(createTicketPO.getTextTitle_(),"Phiếu giao dịch mua bán ngoại tệ");
    }

}
