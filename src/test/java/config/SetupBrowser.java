package config;

import constants.ConstantGlobal;
import driver.DriverManager;
import helpers.CaptureHelpers;
import io.cucumber.java.Before;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.support.ThreadGuard;
import org.testng.annotations.AfterMethod;

import java.time.Duration;


/**
 * @author binhht
 * create-date: 5/13/2025 2:37 PM
 * project-name: Selenium
 */
public class SetupBrowser {

    public WebDriver createDriver() {
        WebDriver driver = setupBrowser(ConstantGlobal.BROWSER);
        DriverManager.setDriver(driver);

        return driver;
    }

    //Viết hàm trung gian để lựa chọn Browser cần chạy với giá trị tham số "browser" bên trên truyền vào
    public WebDriver setupBrowser(String browserName) {
        WebDriver driver;
        switch (browserName.trim().toLowerCase()) {
            case "chrome":
                driver = initChromeDriver();
                break;
            case "firefox":
                driver = initFirefoxDriver();
                break;
            case "edge":
                driver = initEdgeDriver();
                break;
            default:
                System.out.println("Browser: " + browserName + " is invalid, Launching Chrome as browser of choice...");
                driver = initChromeDriver();
        }
        return driver;
    }

    // Viết các hàm khởi chạy cho từng Browser đó
    private WebDriver initChromeDriver() {
        WebDriver driver;
        System.out.println("Launching Chrome browser...");
        //WebDriverManager.chromedriver().setup();
        System.setProperty("webdriver.chrome.driver", "D:\\Binhht\\chromedriver.exe");
        ChromeOptions chromeOptions = new ChromeOptions();
        chromeOptions.addArguments("--disable-dev-shm-usage");
        chromeOptions.addArguments("--remote-allow-origins=*");
        chromeOptions.addArguments("--headless");
        // driver.manage().window().maximize();

       // ChromeDriver chromeDriver = new ChromeDriver(chromeOptions);
         driver = new ChromeDriver(chromeOptions);
        System.out.println("The thread ID for ChromeDriver is " + Thread.currentThread().getId());
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        //chromeDriver.manage().window().maximize();
        CaptureHelpers.startRecord("recoding");
        return driver;
    }

    private WebDriver initEdgeDriver() {
        WebDriver driver;
        System.out.println("Launching Edge browser...");
        WebDriverManager.edgedriver().setup();
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        return driver;
    }

    private WebDriver initFirefoxDriver() {
        WebDriver driver;
        System.out.println("Launching Firefox browser...");
        WebDriverManager.firefoxdriver().setup();

        FirefoxOptions options = new FirefoxOptions();
        if (ConstantGlobal.HEADLESS == true) {
            options.addArguments("--headless");
            options.addArguments("window-size=1800,900");
        }

        driver = new FirefoxDriver(options);
        driver.manage().window().maximize();
        return driver;
    }


    public void closeDriver() {
        if (DriverManager.getDriver() != null) {
            DriverManager.quit();
        }
    }
    public static WebDriver initDriver() {
        System.setProperty("webdriver.chrome.driver", "D:\\Binhht\\chromedriver.exe");
        // driver.manage().window().maximize();

        ChromeOptions chromeOptions = new ChromeOptions();
        chromeOptions.addArguments("--disable-dev-shm-usage");
        chromeOptions.addArguments("--ignore-ssl-errors=yes");
        chromeOptions.addArguments("--ignore-certificate-errors");
        ChromeDriver chromeDriver = new ChromeDriver(chromeOptions);

        System.out.println("The thread ID for ChromeDriver is " + Thread.currentThread().getId());
        chromeDriver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(40));
        chromeDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        DriverManager.setDriver(ThreadGuard.protect(chromeDriver));
        return chromeDriver;
    }
}
