package hr.ferit.tests;

import hr.ferit.core.BaseTest;
import hr.ferit.pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class MatrixStoreTests extends BaseTest{

    @Test
    public void homePage_hasHeaderNavigation() {
        HomePage home = new HomePage(driver).open();
        Assert.assertTrue(home.headerLinksArePresent(), "Header should contain all main navigation links.");
    }

    @Test
    public void cartPage_isHeadingCorrect() {
        HomePage home = new HomePage(driver).open();
        CartPage cart = home.openCart();
        Assert.assertEquals(cart.heading(), "KOŠARICA", "Cart page heading should be 'KOŠARICA'.");
    }

    @Test
    public void accountPage_headingAndRequestLink() {
        HomePage home = new HomePage(driver).open();
        AccountPage account = home.openAccount();
        Assert.assertEquals(account.heading(), "KORISNIČKI RAČUN", "Account page heading should be 'KORISNIČKI RAČUN'.");
        Assert.assertTrue(account.requestHref().startsWith("mailto:"), "Request link should be a mailto link.");
    }

    @Test
    public void infoPage_containsWorkingHoursAndLocation() {
        HomePage home = new HomePage(driver).open();
        InfoPage info = home.openInfo();
        Assert.assertEquals(info.heading(), "INFORMACIJE", "Info page heading should be 'INFORMACIJE'.");
        Assert.assertTrue(info.hasWorkingHoursAndLocation(), "Info page should contain working hours and location.");
    }

    @Test
    public void contactPage_hasMailtoLink() {
        HomePage home = new HomePage(driver).open();
        ContactPage contact = home.openContact();
        Assert.assertEquals(contact.heading(), "KONTAKT", "Contact page heading should be 'KONTAKT'.");
        Assert.assertTrue(contact.mailHref().startsWith("mailto:"), "Contact link should be mailto.");
        Assert.assertTrue(contact.mailHref().contains("matrixstore123@gmail.com"), "Mailto should contain the store email.");
    }

    @Test
    public void category_skateboard_hasProductsPricesAndButtons() {
        CategoryPage cat = new HomePage(driver).open().openSkateboard();
        Assert.assertTrue(cat.productCount() >= 5, "Skateboard category should have at least 5 products.");
        Assert.assertEquals(cat.productCount(), cat.addToCartButtonCount(), "Each product should have an add-to-cart button.");
        Assert.assertTrue(cat.allPricesHaveExpectedFormat(), "All prices should have expected format.");
    }

    @Test
    public void category_pennyboard_hasProductsPricesAndButtons() {
        CategoryPage cat = new HomePage(driver).open().openPennyboard();
        Assert.assertTrue(cat.productCount() >= 5, "Pennyboard category should have at least 5 products.");
        Assert.assertEquals(cat.productCount(), cat.addToCartButtonCount(), "Each product should have an add-to-cart button.");
        Assert.assertTrue(cat.allPricesHaveExpectedFormat(), "All prices should have expected format.");
    }

}

