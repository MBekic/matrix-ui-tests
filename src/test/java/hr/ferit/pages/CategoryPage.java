package hr.ferit.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;
import java.util.regex.Pattern;

public class CategoryPage extends BasePage{
    private final By body = By.tagName("body");
    private final By productTitles = By.cssSelector("h3");
    private final By addToCartButtons = By.xpath("//*[normalize-space()='DODAJ U KOŠARICU']");
    private final By priceLines = By.xpath("//*[contains(normalize-space(), 'CIJENA:')]");

    private static final Pattern PRICE_PATTERN = Pattern.compile(".*CIJENA:\\s*\\d+(?:[\\.,]\\d{1,2})?\\s*EUR.*", Pattern.CASE_INSENSITIVE);

    public CategoryPage(WebDriver driver){
        super(driver);
        visible(body);
    }

    public int productCount(){
        return count(productTitles);
    }

    public int addToCartButtonCount(){
        return count(addToCartButtons);
    }

    public boolean allPricesHaveExpectedFormat(){
        List<WebElement> prices = driver.findElements(priceLines);
        if (prices.isEmpty())
            return false;

        for (WebElement el : prices){
            String raw = el.getText();
            if (raw == null)
                return false;

            String normalized = raw
                    .replace("\u00A0", " ")
                    .replaceAll("\\s+", " ")
                    .trim();

            if (!PRICE_PATTERN.matcher(normalized).matches()){
                return false;
            }
        }
        return true;
    }
}