package BrowserSetup;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import config.configReader;
import io.github.bonigarcia.wdm.WebDriverManager;

public class browserSetup {
    private WebDriver driver;
    private configReader reader;

    public browserSetup() {
        reader = new configReader();
    }

    public WebDriver initializeDriver() {
        String browser = reader.getProperty("browser");
        String environment = reader.getProperty("environment");

        if (browser == null) {
            throw new RuntimeException("Browser property not specified in config file");
        }

        switch (browser.toLowerCase()) {
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                driver = new FirefoxDriver();
                break;
            case "edge":
                WebDriverManager.edgedriver().setup();
                driver = new EdgeDriver();
                break;
            default:
                WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver();
        }

        configureDriver();
        navigateToUrl(environment);
        
        return driver;
    }

    private void configureDriver() {
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(
                Duration.ofSeconds(Long.parseLong(reader.getProperty("implicit.wait")))
        );
        driver.manage().timeouts().pageLoadTimeout(
                Duration.ofSeconds(Long.parseLong(reader.getProperty("page.load.timeout")))
        );
    }

    private void navigateToUrl(String environment) {
        String url = reader.getProperty(environment + ".url");
        if (url == null) {
            throw new RuntimeException("URL for environment '" + environment + "' not specified in config file");
        }
        driver.get(url);
    }

    public WebDriver getDriver() {
        return driver;
    }

}
