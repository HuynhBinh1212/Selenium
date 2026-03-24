package pageobject;

import org.openqa.selenium.By;

/**
 * @author binhht
 * create-date: 5/20/2025 6:00 PM
 * project-name: Selenium
 */
public class ForeignCurrencyTransactionListPO {
    //Title Danh sách giao dịch mua bán ngoại tệ
    private By pageTitle = By.xpath("//h1[contains(text(),'Danh sách giao dịch mua bán ngoại tệ')]");

    //Ma giao dich
    private By transactionCodeInput = By.xpath("//input[@id='dealfxCode']");

    //Mã số KH
    private By customerIdInput = By.xpath("//input[@id='customerNo']");

    //Tên KH
    private By customerNameInput = By.xpath("//input[@id='customerName']");

    //Loại giao dịch
    private By transactionTypeDropdown = By.xpath("//select[@id='dealfxType']");

    //Cap tien tệ
    private By currencPairsDropdown = By.xpath("//select[@id='currencyType']");

    //SP giao dịch
    private By productDropdown = By.xpath("//select[@id='dealfxSpType']");

    //Trạng thái
    private By statusDropdown = By.xpath("//select[@id='authStat']");

    //Tu ngay
    private By fromDateInput = By.xpath("//input[@id='tradDate']");

    //Den ngay
    private By toDateInput = By.xpath("//input[@id='searchTo']");

    //Ma dinh danh
    private By identifierInput = By.xpath("//input[@id='uniqueIdValue']");

    //Loc dư liệu
    private By filterDataDropdown = By.xpath("//select[@id='searchAll']");

    //Btn Search
    private By SearchBtn = By.xpath("//button[contains(text(),'Tìm kiếm')]");



}
