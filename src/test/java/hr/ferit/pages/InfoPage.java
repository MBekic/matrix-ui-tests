package hr.ferit.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InfoPage extends BasePage{
    private final By body = By.tagName("body");
    private final By h1 = By.tagName("h1");

    public InfoPage(WebDriver driver){
        super(driver);
        visible(body);
    }

    public String heading(){
        return visible(h1).getText().trim();
    }

    public boolean hasWorkingHoursAndLocation(){
        String text = visible(body).getText();
        return text.contains("RADNO VRIJEME") && text.contains("LOKACIJA");
    }
}
