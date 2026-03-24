package pageobject;

import org.openqa.selenium.By;

import static keywords.WebUI.*;

/**
 * @author binhht
 * create-date: 5/19/2025 4:01 PM
 * project-name: Selenium
 */
public class DetailsTicketPO {

    private By btnApprove = By.xpath("//button[contains(text(),'Duyệt')]");

    private By Text_swal = By.xpath("(//h2[contains(text(),'Việc duyệt sau ngày lập có thể ảnh hưởng đến ngày hạch toán và tỷ giá áp dụng.')])");

    private By btn_swal_approve = By.xpath("//button[@class='swal2-confirm swal2-styled'][contains(.,'Duyệt')]");

    private By btn_swal_Reject = By.xpath("//button[@class='swal2-cancel swal2-styled'][contains(.,'Từ chối')]");

    private By btnReject = By.xpath("//button[contains(text(),'Từ chối')]");

    private By title_swal_reject = By.xpath("(//h2[contains(text(),'Nhập lý do từ chối')])");

    private By input_swal_reject = By.xpath("//input[@class='swal2-input']");

    private By btn_Accept = By.xpath("//button[contains(text(),'Xác nhận')]");

    private By btnCancel = By.xpath("//button[contains(text(),'Hủy phiếu')]");

    private By title_process_success = By.xpath("(//h2[contains(text(),'Xử lý thành công!')])[1]");

    private By btnConfirm = By.xpath("//button[normalize-space()='OK']");

    public void scrollButtonApprove(){
        scrollToElement(btnApprove);

    }
    public void clickApproveButton(){
        clickElement(btnApprove);
    }

    public String getTextSwalApprove(){
       return getElementText(Text_swal);
    }


    public void clickRejectButton(){
        moveToElement(btnApprove);
        System.out.println(getElementText(btnReject));
        clickElement(btnReject);
    }

    public String getTitleSwalReject(){
        return getElementText(title_swal_reject);
    }

    public void setInputSwalReject(String text){
        setText(input_swal_reject,text);
    }
    public void clickBtnAccept(){
        clickElement(btn_Accept);
    }

    public void clickCancelButton(){
        clickElement(btnCancel);
    }

    public String getTextTitle() {
        return getElementText(title_process_success);
    }

    public void clickBtnApproveConfirm(){
        if(!getTextTitle().equals("Xử lý thành công!")) {
            clickApproveButton();
        }
        clickElement(btnConfirm);
    }

}
