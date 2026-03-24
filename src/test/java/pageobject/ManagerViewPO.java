package pageobject;

import org.openqa.selenium.By;

/**
 * @author binhht
 * create-date: 5/19/2025 5:48 PM
 * project-name: Selenium
 */
public class ManagerViewPO {

    //btn_themcaptygiamoi
    private By addNewRatePairButton = By.xpath("//button[contains(.,'Thêm cặp tỷ giá mới')]");

    //btn_Hủy
    private By cancelButton = By.xpath("//button[contains(text(),'Hủy')]");

    //btn_Cập nhật
    private By updateButton = By.xpath("//button[contains(text(),'Cập nhật')]");
}
