package pageobject;

import org.openqa.selenium.By;
import static keywords.WebUI.*;

/**
 * @author binhht
 * create-date: 5/20/2025 5:10 PM
 * project-name: Selenium
 */
public class RequestWaitingPO {

    private By requestCode = By.xpath("(//td/label[@class='text-blue'][contains(text(),'Tạo mới')])[1]/ancestor::tr/td/div/a[1]");

    private By rejectTick = By.xpath("(//td/label[@class='text-danger'][contains(text(),'Từ chối')])[1]/ancestor::tr/td/div/a[1]");

    private By approvedTick = By.xpath("(//td/label[@class='text-success'][contains(text(),'Đã duyệt - KDNT')])[1]/ancestor::tr/td/div/a[1]");

    private By processingTick = By.xpath("(//td/label[@class='text-success'][contains(text(),'Đã xử lý - TNKDV')])[1]/ancestor::tr/td/div/a[1]");


    public DetailsTicketPO clickItemRequestCode(){
        clickElement(requestCode);
        witchToNewWindow();
        return new DetailsTicketPO();
    }

    public EditTicketPO clickItemRejectTick(){
        clickElement(rejectTick);
        witchToNewWindow();
        return new EditTicketPO();
    }

    public DetailsTicketPO clickItemApproveTick(){
        clickElement(approvedTick);
        witchToNewWindow();
        return new DetailsTicketPO();
    }

    public DetailsTicketPO clickItemProcessingTick(){
        clickElement(processingTick);
        witchToNewWindow();
        return new DetailsTicketPO();
    }


}
