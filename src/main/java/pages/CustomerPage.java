package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import utils.CustomRandomStringGenerator;

public class CustomerPage extends BasePage {

    @FindBy(id = "menu-customer")
    private WebElement menuCustomer;

    @FindBy(xpath = "//li[@id='menu-customer']//li[1]")
    private WebElement customersMenu;

    @FindBy(xpath = "//div[@id='content']//i[@class='fa-solid fa-plus']")
    private WebElement addCustomer;

    @FindBy(id = "input-firstname")
    private WebElement firstName;

    @FindBy(id = "input-lastname")
    private WebElement lastName;

    @FindBy(id = "input-telephone")
    private WebElement telephoneNumber;
    String Number = CustomRandomStringGenerator.randomNumeric(8);
    public String randomTelephoneNumber = "08" + Number;

    @FindBy(id = "input-email")
    private WebElement email;
    String prefix = CustomRandomStringGenerator.randomAlphaNumeric(9);
    String domain = CustomRandomStringGenerator.randomAlphabetic(6);
    public String randomEmailAddress = prefix + "@" + domain + ".com";

    @FindBy(name = "password")
    private WebElement password;

    @FindBy(id = "input-confirm")
    private WebElement confirmPassword;

    @FindBy(css = "[type='submit']")
    private WebElement submitButton;

    @FindBy(id = "button-filter")
    private WebElement filterButton;

    public CustomerPage(WebDriver driver) {
        super(driver);
    }

    public void menuCustomer() {
        click(menuCustomer);
    }

    public void customersMenuShown() {
        click(customersMenu);
    }

    public void addCustomer() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("menu-customer")));
        click(addCustomer);
    }

    public void typeFirstName(String text) {
        typeText(firstName, text);
    }

    public void typeLastName(String text) {
        typeText(lastName, text);
    }

    public void typeTelephoneNumber(String randomTelephoneNumber) {
        typeText(telephoneNumber, randomTelephoneNumber);
    }

    public void typeEmail(String randomEmailAddress) {
        typeText(email, randomEmailAddress);
    }

    public void typePassword(String text) {
        typeText(password, text);
    }

    public void typeConfirmPassword(String text) {
        typeText(confirmPassword, text);
    }

    public void submitButton() {
        click(submitButton);
    }

    public void filterButton() {
        click(filterButton);
    }

}
