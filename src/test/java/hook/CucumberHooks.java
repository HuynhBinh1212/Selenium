package hook;

import Listener.TestContext;
import com.microsoft.playwright.*;
import driver.DriverManager;
import helpers.*;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.*;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * @author binhht
 * create-date: 5/16/2025 9:56 AM
 * project-name: Selenium
 */
public class CucumberHooks {

    private static SimpleDateFormat dateFormat = new SimpleDateFormat("ddMMyyyy_HHmmss");
    public static int count;
    public static Playwright playwright;
    public static Browser browser;
    public static BrowserContext context;
    public static Page page;

    @BeforeAll
    public static void beforeAll() {
        System.out.println("================ beforeAll ================");
        PropertiesHelpers.loadAllFiles();
        //Khởi chạy Report

        ExcelHelpers.setExcelFile("src/test/resources/export/Report.xlsx","Testcase");

    }

    @AfterAll
    public static void afterAll() {
        System.out.println("================ afterAll ================");
        Map<Integer,DataTable> mapData = TestContext.getAllDataTables();

        for (Map.Entry<Integer,DataTable> entry : mapData.entrySet()) {
            DataTable dataTableKey = entry.getValue();
            Integer integerValue = entry.getKey();

            // In ra thông tin
            // .toString() của DataTable sẽ hiển thị nội dung của nó

            System.out.println("  -> Key (DataTable): " + integerValue);
            System.out.println("  -> Value (Integer): " + dataTableKey.toString().replace("\n", " "));
            StringJoiner js = new StringJoiner(",","","");
            for(Map<String,String>item : dataTableKey.asMaps()) {
                String username = item.get("username");
                String password = item.get("password");
                if(CheckUtil.isNullOrEmpty(username)) {
                    js.add("null");
                } else {
                    js.add(username);
                }
                if(CheckUtil.isNullOrEmpty(password)) {
                    js.add("null");
                } else {
                    js.add(password);
                }

            }
            //
            System.out.println(js.toString());
            System.out.println(integerValue);
            ExcelHelpers.setCellData(js.toString(), integerValue,"Ghi chú");
        }
    }

    @Before
    public void beforeScenario(Scenario scenario) throws Exception {
        System.out.println("================ beforeScenario ================");
        //Record video
      //  CaptureHelpers.startRecord("recoding");
    }

    @After
    public static void afterScenario(Scenario scenario) throws Exception {
        System.out.println("================ afterScenario ================");
        //validate if scenario has failed then Screenshot
        count++;

        System.out.println(TestContext.getNextScenarioScopedId());
        if (scenario.isFailed()) {
            String[] myArray = scenario.getUri().getPath().split("[/]");
            for (String s : myArray) {
                if(s.contains(".")){
                    String path = CaptureHelpers.captureScreenshots(s.split("[.]")[0]+ "_"+ count);
                    System.out.println(path);
                    ExcelHelpers.setCellImage(path, count, "Giá trị nhập vào");
                }
            }
        }
        if (scenario.isFailed()) {
            // Optionally attach screenshot on failure
            // byte[] screenshot = page.screenshot();
            // scenario.attach(screenshot, "image/png", "screenshot");
        }
        DriverManager.close();

        // CaptureHelpers.AviToMp4Converter();

    }

    @BeforeStep
    public static void beforeStep(Scenario scenario) {
        System.out.println("================ beforeStep ================");
        //Ghi file log4j

        //Ghi log step vào report
        System.out.println(scenario.getName());
    }

    @AfterStep
    public static void afterStep(Scenario scenario) {
        System.out.println("================ afterStep ================");
        //validate if scenario has failed then Screenshot
        if (scenario.isFailed()) {
          //  CaptureHelpers.takeScreenshot(scenario.getName());
        }
    }


}
