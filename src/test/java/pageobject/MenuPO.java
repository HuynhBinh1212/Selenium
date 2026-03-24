package pageobject;

import org.openqa.selenium.By;

import static keywords.WebUI.*;

/**
 * @author binhht
 * create-date: 5/16/2025 2:32 PM
 * project-name: Selenium
 */
public class MenuPO {

    private By Title_H1 = By.xpath("//h1[contains(text(),'Tỷ giá mua bán giữa ĐVKD - Hội sở')]");

    private By Menu_Create = By.xpath("//span[contains(text(),'Tạo mới')]");

    private By Menu_MyRequest = By.xpath("//span[contains(text(),'Yêu cầu của tôi')]");

    private By Menu_Processing = By.xpath("//span[contains(text(),'Chờ xử lý')]");

    private By Menu_ApproveInfo = By.xpath("//span[contains(text(),'Thông tin duyệt')]");

    private By Menu_ActionHis = By.xpath("//span[contains(text(),'Lịch sử thao tác')]");

    private By Menu_Search = By.xpath("//span[contains(text(),'Tìm kiếm')]");


    public String getTitleH1(){
        return getElementText(Title_H1);
    }

    public CreateTicketPO clickMenuCreate(){
         clickElement(Menu_Create);
         return new CreateTicketPO();
    }
    public void clickMenuMyRequest(){
        clickElement(Menu_MyRequest);
    }

    public RequestWaitingPO clickMenuProcessing(){
        clickElement(Menu_Processing);
        return new RequestWaitingPO();
    }
    public void clickMenuApproveInfo(){
        clickElement(Menu_ApproveInfo);
    }
    public void clickMenuActionHis(){
        clickElement(Menu_ActionHis);
    }
    public void clickMenuSearch(){
        clickElement(Menu_Search);
    }

}
