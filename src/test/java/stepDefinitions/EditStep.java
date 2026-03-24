package stepDefinitions;

import Listener.TestContext;
import helpers.ExcelHelpers;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pageobject.*;

/**
 * @author binhht
 * create-date: 5/27/2025 10:55 AM
 * project-name: Selenium
 */
public class EditStep {
    private MenuPO menuPO;
    private RequestWaitingPO requestWaitingPO;
    private DetailsTicketPO detailsTicketPO;
    private EditTicketPO editTicketPO;

    public EditStep(TestContext testContext) {

        menuPO = testContext.getMenuPO();
        requestWaitingPO = testContext.getRequestWaitingPO();
        detailsTicketPO = testContext.getDetailTicketPO();
        editTicketPO = testContext.getEditTicketPO();
    }

    @And("User click first ticket in list ticket")
    public void userClickFirstTicketInListTicket() {
        editTicketPO = requestWaitingPO.clickItemRejectTick();
    }

    @When("User edit valid infor field")
    public void userEditValidInforField() {
        ExcelHelpers.setExcelFile("src/test/Data_AMS.xlsx", "create");
        editTicketPO.setBranchCodeSelect(ExcelHelpers.getCellData("branchCode",3));
        editTicketPO.setTransactionType_Dropdown(ExcelHelpers.getCellData("transactionType",3));
        editTicketPO.setInternalExchangeRateInput(ExcelHelpers.getCellData("internalExchangeRate",3));
        editTicketPO.setCustomerExchangeRateInput(ExcelHelpers.getCellData("customerExchangeRate",3));
        editTicketPO.setEffectDateInput(ExcelHelpers.getCellData("effectDate",3));
        editTicketPO.setBuySellCurrencyDropdown(ExcelHelpers.getCellData("buySellCurrency",3));

    }

    @And("User click button resend ticket")
    public void userClickButtonResendTicket() {
        editTicketPO.scrollResendButton();
        editTicketPO.clickResendButton();

    }


    @Then("User should be edit successfully")
    public void userShouldBeEditSuccessfully() {
        Assert.assertEquals(editTicketPO.getTextTitle(),"Xử lý thành công!");
        editTicketPO.clickBtnConfirm();
    }
}
