package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

//@RunWith(Cucumber.class)
@CucumberOptions(
        features ="src/test/resources/features/LoginPage.feature",
        glue = {"stepDefinitions",
                "hook",
                "pagesobject",
                "config"

        },
        //Khai báo packege chứa stepDefinitions
        plugin = {"pretty",
                "html:target/cucumber-reports/RunCucumberLoginTests.html",
                "json:target/cucumber-reports/RunCucumberLoginTests.json",
               // "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm",
                "Listener.CucumberListener"
               },
        monochrome = true,
        tags = ""
)
@Test
public class RunCucumberLoginTests extends AbstractTestNGCucumberTests {
    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }

}