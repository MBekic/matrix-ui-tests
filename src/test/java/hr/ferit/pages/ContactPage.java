package hr.ferit.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ContactPage extends BasePage{
    private final By body = By.tagName("body");
    private final By h1 = By.tagName("h1");
    private final By mailLink = By.linkText("POŠALJI MAIL!");

    public ContactPage(WebDriver driver){
        super(driver);
        visible(body);
    }

    public String heading(){
        return visible(h1).getText().trim();
    }

    public String mailHref(){
        return visible(mailLink).getAttribute("href");
    }
}
