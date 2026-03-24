package driver;


import helpers.CaptureHelpers;
import org.openqa.selenium.WebDriver;

public class DriverManager {

    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    private DriverManager() {
    }

    public static WebDriver getDriver() {
        return driver.get();
    }

    public static void setDriver(WebDriver driver) {
        DriverManager.driver.set(driver);
    }
    public static void close() {
        DriverManager.driver.get().close();
        CaptureHelpers.stopRecord();
      //  driver.remove();
    }
    public static void quit() {
        DriverManager.driver.get().quit();
        driver.remove();
    }
}
