package base;

import org.openqa.selenium.WebDriver;
import pages.CatalogPage;
import pages.CustomerPage;
import pages.DashboardPage;
import pages.LoginPage;

public class WebApp {

    private WebDriver driver;

    private LoginPage loginPage;
    private DashboardPage dashboardPage;
    private CustomerPage customerPage;
    private CatalogPage catalogPage;


    public WebApp(WebDriver driver) {
        this.driver = driver;
    }

    public LoginPage loginPage() {
        if (loginPage == null) {
            loginPage = new LoginPage(driver);
        }
        return loginPage;
    }

    public DashboardPage dashboardPage() {
        if (dashboardPage == null) {
            dashboardPage = new DashboardPage(driver);
        }
        return dashboardPage;
    }

    public CustomerPage customerPage() {
        if (customerPage == null) {
            customerPage = new CustomerPage(driver);
        }
        return customerPage;
    }

    public CatalogPage catalogPage() {
        if (catalogPage == null) {
            catalogPage = new CatalogPage(driver);
        }
        return catalogPage;
    }
}
