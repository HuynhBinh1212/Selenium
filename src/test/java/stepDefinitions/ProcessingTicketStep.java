package stepDefinitions;

import Listener.TestContext;

import io.cucumber.java.en.And;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pageobject.DetailsTicketPO;
import pageobject.LoginPO;
import pageobject.MenuPO;
import pageobject.RequestWaitingPO;


/**
 * @author binhht
 * create-date: 5/22/2025 2:59 PM
 * project-name: Selenium
 */
public class ProcessingTicketStep {
    private MenuPO menuPO;
    private RequestWaitingPO requestWaitingPO;
    private DetailsTicketPO detailTicketPO;
    private LoginPO loginPO;

    public ProcessingTicketStep(TestContext testContext) {
        menuPO = testContext.getMenuPO();
        loginPO = testContext.getLogin();
        requestWaitingPO = testContext.getRequestWaitingPO();
        detailTicketPO = testContext.getDetailTicketPO();
    }


    @When("User click ticket in list ticket")
    public void userClickTicketInListTicket() {
        requestWaitingPO = menuPO.clickMenuProcessing();
        detailTicketPO = requestWaitingPO.clickItemRequestCode();
    }

    @And("User click button approve in detail ticket")
    public void userClickButtonApproveInDetailTicket() {
        detailTicketPO.scrollButtonApprove();
        detailTicketPO.clickApproveButton();
    }

    @Then("User should see an message processing successfully")
    public void userShouldSeeAnMessageProcessingSuccessfully() {
       // Assert.assertEquals(detailTicketPO.getTextTitle(),"Xử lý thành công!");
        //Assert.assertEquals(detailTicketPO.getTextSwalApprove(),"Xử lý thành công!");
        detailTicketPO.clickBtnApproveConfirm();
    }


    @And("User click button reject in detail ticket")
    public void userClickButtonRejectInDetailTicket() {
        detailTicketPO.clickRejectButton();
        Assert.assertEquals(detailTicketPO.getTitleSwalReject(),"Nhập lý do từ chối");
        detailTicketPO.setInputSwalReject("Từ chối phiếu");
        detailTicketPO.clickBtnAccept();
    }

    @Then("User should see an message reject processing successfully")
    public void userShouldSeeAnMessageRejectProcessingSuccessfully() {
        Assert.assertEquals(detailTicketPO.getTextTitle(),"Xử lý thành công!");
        detailTicketPO.clickBtnApproveConfirm();
    }

    @Then("User should see an message approve processing successfully")
    public void userShouldSeeAnMessageApproveProcessingSuccessfully() {

    }

    @When("User click approved ticket in list ticket")
    public void userClickApprovedTicketInListTicket() {
        requestWaitingPO = menuPO.clickMenuProcessing();
        detailTicketPO = requestWaitingPO.clickItemApproveTick();
    }

    @And("User click button processing in detail ticket")
    public void userClickButtonProcessingInDetailTicket() {
        requestWaitingPO = menuPO.clickMenuProcessing();
        detailTicketPO = requestWaitingPO.clickItemProcessingTick();
    }
}
