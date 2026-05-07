package page.object;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPageObject {
    private WebDriver driver;

    private By accountHeaderButton = By.xpath("//div/header/nav/a/p[text()='Личный Кабинет']");
    private By createOrderButton = By.xpath("//div[@class='BurgerConstructor_basket__container__2fUl3 mt-10']/button[text()='Оформить заказ']");
    private By logInButton = By.xpath("//div[@class='BurgerConstructor_basket__container__2fUl3 mt-10']/button[text()='Войти в аккаунт']");
    private By createBurgerHeader = By.xpath("//h1[text()='Соберите бургер']");
    private By bunMenuButton= By.xpath("//div[@class='tab_tab__1SPyG  pt-4 pr-10 pb-4 pl-10 noselect'][1]");
    private By bunMenuButtonActive= By.xpath("//div[@class='tab_tab__1SPyG tab_tab_type_current__2BEPc pt-4 pr-10 pb-4 pl-10 noselect']/span[text()='Булки']");
    private By sauceMenuButton= By.xpath("//div[@class='tab_tab__1SPyG  pt-4 pr-10 pb-4 pl-10 noselect'][1]");
    private By sauceMenuButtonActive= By.xpath("//div[@class='tab_tab__1SPyG tab_tab_type_current__2BEPc pt-4 pr-10 pb-4 pl-10 noselect']/span[text()='Соусы']");
   private By ingredientMenuButton = By.xpath("//div[@class='tab_tab__1SPyG  pt-4 pr-10 pb-4 pl-10 noselect'][2]");
    private By ingredientMenuButtonActive= By.xpath("//div[@class='tab_tab__1SPyG tab_tab_type_current__2BEPc pt-4 pr-10 pb-4 pl-10 noselect']/span[text()='Начинки']");
    private By bunHeader = By.xpath("//h2[text()='Булки']");
    private By sauceHeader = By.xpath("//h2[text()='Соусы']");
    private By ingredientHeader = By.xpath("//h2[text()='Начинки']");

    public MainPageObject(WebDriver driver){
        this.driver = driver;
    }
@Step("Click account button in header")
    public void accountHeaderButtonClick(){
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.presenceOfElementLocated(accountHeaderButton));
        driver.findElement(accountHeaderButton).click();
    }
    @Step("Check log in success")
    public boolean logInSuccessCheck(){
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        return driver.findElement(createOrderButton).isDisplayed();
    }
    @Step("Click log in button at main page")
    public void logInMainPageButtonClick(){
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.presenceOfElementLocated(logInButton));
        driver.findElement(logInButton).click();
    }
    @Step("Check transition to burger constructor success")
    public boolean transitionToConstructorCheck(){
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        return driver.findElement(createBurgerHeader).isDisplayed();
    }
    @Step("Check success switch for sauce menu")
    public boolean switchSauceMenuSuccess(){
        driver.findElement(sauceMenuButton).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
      return   driver.findElement(sauceMenuButtonActive).isDisplayed() && driver.findElement(sauceHeader).isDisplayed();
    }
    @Step("Check success switch for ingredient menu")
    public boolean switchIngredientMenuSuccess(){
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
        driver.findElement(ingredientMenuButton).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
        return   driver.findElement(ingredientMenuButtonActive).isDisplayed() && driver.findElement(ingredientHeader).isDisplayed();
    }
    @Step("Check success switch for buns menu")
    public boolean switchBunsMenuSuccess(){
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
        driver.findElement(bunMenuButton).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
        return driver.findElement(bunMenuButtonActive).isDisplayed() && driver.findElement(bunHeader).isDisplayed();
    }


}
