package Listener;

import config.SetupBrowser;
import driver.DriverManager;
import helpers.CaptureHelpers;
import io.cucumber.datatable.DataTable;
import keywords.WebUI;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ThreadGuard;
import pageobject.*;

import java.util.*;

/**
 * @author binhht
 * create-date: 5/13/2025 4:15 PM
 * project-name: Selenium
 */

public class TestContext {

    private  WebDriver driver;
    private LoginPO loginPO;
    private WebUI webUI;
    private MenuPO menuPO;
    private CreateTicketPO createTicketPO;
    private RequestWaitingPO requestWaitingPO;
    private DetailsTicketPO detailTicketPO;
    private EditTicketPO editTicketPO;
    private static final Map<Integer, DataTable> allDataTables = new HashMap<>();
    private static int idCounter = 0;

    public TestContext() {
        ThreadGuard.protect(new SetupBrowser().createDriver());
    }

    public LoginPO getLogin() {
        if (loginPO == null) {
            loginPO = new LoginPO();
        }
        return loginPO;
    }

    public MenuPO getMenuPO() {
        if (menuPO == null) {
            menuPO = new MenuPO();
        }
        return menuPO;
    }

    public CreateTicketPO getCreateTicketPO() {
        if (createTicketPO == null) {
            createTicketPO = new CreateTicketPO();
        }
        return createTicketPO;
    }

    public DetailsTicketPO getDetailTicketPO() {
        if (detailTicketPO == null) {
            detailTicketPO = new DetailsTicketPO();
        }
        return detailTicketPO;
    }

    public RequestWaitingPO getRequestWaitingPO(){
        if(requestWaitingPO == null) {
            requestWaitingPO = new RequestWaitingPO();
        }
        return requestWaitingPO;
    }
    public EditTicketPO getEditTicketPO(){
        if(editTicketPO == null) {
            editTicketPO = new EditTicketPO();
        }
        return editTicketPO;
    }
    public WebUI webUI(){
        if(webUI == null) {
            webUI = new WebUI();
        }
        return webUI;
    }

    public static void addDataTable(Integer integerValue,DataTable dataTable) {
       allDataTables.put(integerValue,dataTable);
    }

    public static Map<Integer,DataTable> getAllDataTables() {
        return allDataTables;
    }
    public static void setNextScenarioScopedId() {
        idCounter++;
    }
    public static int getNextScenarioScopedId() {
        return idCounter;
    }
    public WebDriver getDriver() {
        return DriverManager.getDriver();
    }
}

