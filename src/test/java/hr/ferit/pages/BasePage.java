package hr.ferit.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {
    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    protected WebElement visible(By locator){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement clickable(By locator){
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected void click(By locator){
        clickable(locator).click();
    }
    protected int count(By locator){
        return driver.findElements(locator).size();
    }

    protected boolean present(By locator){
        return driver.findElements(locator).size()>0;
    }
}
