package pageobject;

import helpers.CheckUtil;
import org.openqa.selenium.By;
import org.testng.Assert;

import static keywords.WebUI.*;

/**
 * @author binhht
 * create-date: 5/19/2025 4:01 PM
 * project-name: Selenium
 */
public class EditTicketPO {

    //quytrinhduyet_select
    private By quytrinhduyet_Select_ = By.xpath("//select[@id='quyTrinhDuyet']");

    //Ma chi nhanh
    private By branchCode_Select = By.xpath("//select[@id='selBranch']");

    //So dinh danh
    private By uniqueIdValue_Input = By.xpath("//input[@id='uniqueIdValue']");

    //Loai khach hang
    private By customerTypeSelect = By.xpath("//select[@id='customerType']");

    //Ma KH
    private By customerCodeInput = By.xpath("//input[@id='txtCustomerNo']");

    //Ten KH
    private By customerNameInput = By.xpath("//input[@id='customerName']");

    //Loai giao dich
    private By transactionType_Dropdown = By.xpath("//select[@id='dealfxType']");

    //Cap tien te
    private By currencyTypeDropdown = By.xpath("//select[@id='currencyType']");

    //So luong
    private By quantityInput = By.xpath("//input[@id='amount']");

    //SP Giao dich
    private By transactionProductDropdown = By.xpath("//select[@id='dealfxSpType']");

    //Tỷ giá P.KDNT
    private By internalExchangeRateInput = By.xpath("//input[@id='departmentRate']");

    //Tỷ giá khách hàng
    private By customerExchangeRateInput = By.xpath("//input[@id='customerRate']");

    //Ngày giao dịch
    private By transactionDateInput = By.xpath("//input[@id='tradDate']");

    //Ngày giá trị
    private By effectDateInput = By.xpath("//input[@id='effectDate']");

    //Mục đích mua/bán ngoại tệ
    private By buySellCurrencyDropdown = By.xpath("//input[@id='dropdownMenuLink']");

    //Hình thức thanh toán với khách hàng
    private By paymentMethodWithCustomerDropdown = By.xpath("//select[@id='payType']");

    //Loại người giới thiệu
    private By introducerTypeSelect = By.xpath("//select[@id='referPersonType']");

    //Mã người giới thiệu
    private By introducerCodeInput = By.xpath("//input[@id='referPersonCode']");

    //Ghi chú
    private By noteTextarea = By.xpath("//textarea[@id='note']");

    //Nut Gui duyet lại
    private By resendButton = By.xpath("//button[contains(text(),'Gửi duyệt lại')]");

    //Hiển thị toast
    private By toast = By.xpath("//div[@class='toast-message']");

    private By title_process_success = By.xpath("(//h2[contains(text(),'Xử lý thành công!')])[1]");

    private By btnConfirm = By.xpath("//button[normalize-space()='OK']");

    private By titleH1_ = By.xpath("//h1[contains(text(),'Phiếu giao dịch mua bán ngoại tệ')]");


    public void setBranchCodeSelect(String valueSelect){
        setSelectElementText(branchCode_Select, valueSelect);
    }

    public void setUniqueIdValueInput(String text){
        setText(uniqueIdValue_Input, text);
    }

    public void setCustomerTypeSelect(String valueSelect){
        setSelectElementText(customerTypeSelect, valueSelect);
    }

    public void setCustomerCodeInput(String text){
        setText(customerCodeInput, text);
    }

    public void setCustomerNameInput(String text){
        setText(customerNameInput, text);
    }

    public void setTransactionType_Dropdown(String valueSelect){
        setSelectElementText(transactionType_Dropdown, valueSelect);
    }

    public void setCurrencyTypeDropdown(String valueSelect){
        setSelectElementText(currencyTypeDropdown, valueSelect);
    }

    public void setQuantityInput(String text){
        setText(quantityInput, text);
    }
    public void setTransactionProductDropdown(String valueSelect){
        setSelectElementText(transactionProductDropdown, valueSelect);
    }

    public void setInternalExchangeRateInput(String text){
        setText(internalExchangeRateInput, text);
    }

    public void setCustomerExchangeRateInput(String text){
        setText(customerExchangeRateInput, text);
    }

    public void setTransactionDateInput(String text) {
        setText(transactionDateInput, text);
    }

    public void setEffectDateInput(String text){
        setText(effectDateInput, text);
    }

    public void setBuySellCurrencyDropdown(String text){
        setSelectElementAttribute(buySellCurrencyDropdown, text);
    }

    public void setPaymentMethodWithCustomerDropdown(String text){
        setSelectElementText(paymentMethodWithCustomerDropdown, text);
    }

    public void setIntroducerTypeSelect(String text){
        setSelectElementText(introducerTypeSelect, text);
    }

    public void setIntroducerCodeInput(String text){
        setText(introducerCodeInput, text);
    }

    public void setNoteTextarea(String text){
        setText(noteTextarea, text);
    }

    public void scrollResendButton(){
        scrollToElement(resendButton);
    }

    public void clickResendButton(){
        clickElement(resendButton);
        Assert.assertTrue(checkToastShow(toast));
    }

    public String getTextTitle_() {
        return getElementText(titleH1_);
    }

    public String getTextTitle() {
        return getElementText(title_process_success);
    }

    public void clickBtnConfirm(){
        clickElement(btnConfirm);
    }

}
