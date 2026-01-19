package hr.ferit.core;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverFactory {
    private DriverFactory(){}

    public static WebDriver createDriver(String browser){
        if(browser == null) browser = "chrome";

        switch(browser.toLowerCase()){
            case "firefox" -> {
                WebDriverManager.firefoxdriver().setup();
                return new FirefoxDriver();
            }
            case "chrome" -> {
                WebDriverManager.chromedriver().setup();
                ChromeOptions options = new ChromeOptions();
                return new ChromeDriver(options);
            }
            default -> throw new IllegalArgumentException("UNSUPPORTED BROWSER: " + browser);
        }

    }
}
