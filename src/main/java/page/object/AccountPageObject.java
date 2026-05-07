package page.object;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AccountPageObject {
    private WebDriver driver;

    public AccountPageObject(WebDriver driver) {
        this.driver = driver;
    }
    private By profileLink = By.linkText("Профиль");
    private By constructorLink = By.xpath("//a[@class ='AppHeader_header__link__3D_hX']/p[text()='Конструктор']");
    private By logoLink = By.xpath("//div[@class = 'AppHeader_header__logo__2D0X2']/a");
    private By logOutButton = By.xpath("//button[text() = 'Выход']");

    public boolean signUpSuccessCheck(){
        return driver.findElement(profileLink).isDisplayed();
    }
    public void constructorLinkClick(){
        driver.findElement(constructorLink).click();
    }
    public void logoLinkClick(){
        driver.findElement(logoLink).click();
    }

    @Step("Check success log out from account page")
    public void logOutButtonClick(){
        driver.findElement(logOutButton).click();
    }
}
