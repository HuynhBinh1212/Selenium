package runner;

import io.cucumber.junit.Cucumber;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.junit.runner.RunWith;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

@RunWith(Cucumber.class)
@CucumberOptions(
        features ="src/test/resources/features/KDNT_ProcessTicket.feature",
        glue = {"stepDefinitions",
                "pageobject"},
        //Khai báo packege chứa stepDefinitions
        plugin = {"pretty","Listener.CucumberListener"}
)
@Test
public class RunCucumberKDNTProcessTicketTests extends AbstractTestNGCucumberTests {
    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }

}