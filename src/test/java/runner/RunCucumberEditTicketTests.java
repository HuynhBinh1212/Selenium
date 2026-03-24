package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

@CucumberOptions(
        features ="src/test/resources/features/EditTicket.feature",
        glue = {"stepDefinitions",
                "pageobject","hook"},
        //Khai báo packege chứa stepDefinitions
        plugin = {"pretty","Listener.CucumberListener"}
)
@Test
public class RunCucumberEditTicketTests extends AbstractTestNGCucumberTests {
    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }

}