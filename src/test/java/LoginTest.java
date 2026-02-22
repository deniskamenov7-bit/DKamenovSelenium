import base.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {


    @Test
    public void loginTest() {
        webApp.loginPage().goToLoginPage();
        webApp.loginPage().typeTextInUsernameInputField("admin");
        webApp.loginPage().typeTextInPasswordInputField("parola123!");
        webApp.loginPage().clickOnLoginButton();
        Assert.assertEquals(webApp.dashboardPage().usernameVerifyName(), "   John Doe");
        //CustomerPageTestStartsHere
        webApp.customerPage().menuCustomer();
        webApp.customerPage().customersMenuShown();
        webApp.customerPage().addCustomer();
        webApp.customerPage().typeFirstName("Denis");
        webApp.customerPage().typeLastName("Kamenov");
        webApp.customerPage().typeTelephoneNumber(0 + webApp.customerPage().randomTelephoneNumber);
        webApp.customerPage().typeEmail(webApp.customerPage().randomEmailAddress);
        webApp.customerPage().typePassword("parola123!");
        webApp.customerPage().typeConfirmPassword("parola123!");
        webApp.customerPage().submitButton();
        webApp.customerPage().customersMenuShown();
        webApp.customerPage().typeEmail(webApp.customerPage().randomEmailAddress);
        webApp.customerPage().filterButton();
        Assert.assertEquals(webApp.customerPage().getText(By.xpath("//td[.='" + webApp.customerPage().randomEmailAddress + "']")), webApp.customerPage().randomEmailAddress);
        //CatalogPageTestStartsHere
        webApp.catalogPage().menuCatalog();
        webApp.catalogPage().menuProdutcs();
        webApp.catalogPage().typePrice("100");
        webApp.catalogPage().filterButton();
        Assert.assertEquals(webApp.catalogPage().getText(By.xpath("//tr[3]/td[5][@class='text-end']")), webApp.catalogPage().price);
    }

}