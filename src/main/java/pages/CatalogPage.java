package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CatalogPage extends BasePage {

    @FindBy(id = "menu-catalog")
    private WebElement menuCatalog;

    @FindBy(xpath = "//li[@id='menu-catalog']//li[2]")
    private WebElement menuProducts;

    @FindBy(id = "input-price")
    private WebElement enterInputPrice;
    public String price = "$100.00";

    @FindBy(id = "button-filter")
    private WebElement filterButton;

    public CatalogPage(WebDriver driver) {
        super(driver);
    }

    public void menuCatalog() {
        click(menuCatalog);
    }

    public void menuProdutcs() {
        click(menuProducts);
    }

    public void typePrice(String text) {
        typeText(enterInputPrice, text);
    }

    public void filterButton() {
        click(filterButton);
    }
}
