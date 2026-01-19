package hr.ferit.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {
    private static final String URL = "https://mbekic.github.io/Matrix/";

    private final By body = By.tagName("body");
    private final By navHome = By.linkText("POČETNA STRANICA");
    private final By navCart = By.linkText("KOŠARICA");
    private final By navAccount = By.linkText("KORISNIČKI RAČUN");
    private final By navInfo = By.linkText("INFORMACIJE");
    private final By navContact = By.linkText("KONTAKT");
    private final By categorySkateboard = By.linkText("SKATEBOARD");
    private final By categoryPennyboard = By.linkText("PENNYBOARD");

    public HomePage(WebDriver driver){
        super(driver);
    }

    public HomePage open(){
        driver.navigate().to(URL);
        visible(body);
        return this;
    }

    public boolean headerLinksArePresent(){
        return present(navHome) && present(navCart) && present(navAccount) && present(navInfo) && present(navContact);
    }

    public CartPage openCart(){
        click(navCart);
        return new CartPage(driver);
    }

    public AccountPage openAccount(){
        click(navAccount);
        return new AccountPage(driver);
    }

    public InfoPage openInfo(){
        click(navInfo);
        return new InfoPage(driver);
    }

    public ContactPage openContact(){
        click(navContact);
        return new ContactPage(driver);
    }

    public CategoryPage openSkateboard(){
        click(categorySkateboard);
        return new CategoryPage(driver);
    }

    public CategoryPage openPennyboard(){
        click(categoryPennyboard);
        return new CategoryPage(driver);
    }
}
