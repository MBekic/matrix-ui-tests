package hr.ferit.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AccountPage extends BasePage{
    private final By body = By.tagName("body");
    private final By h1 = By.tagName("h1");
    private final By requestLink = By.linkText("POŠALJI UPIT!");

    public AccountPage(WebDriver driver){
        super(driver);
        visible(body);
    }

    public String heading(){
        return visible(h1).getText().trim();
    }

    public String requestHref(){
        return visible(requestLink).getAttribute("href");
    }
}
