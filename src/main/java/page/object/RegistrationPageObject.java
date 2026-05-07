package page.object;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

public class RegistrationPageObject {
    private WebDriver driver;

    private By nameField = By.xpath("//div[@class='input pr-6 pl-6 input_type_text input_size_default']/label[text()='Имя']");
    private By emailField = By.xpath("//div[@class='input pr-6 pl-6 input_type_text input_size_default']/label[text()='Email']");
    private By passwordField = By.xpath("//div[@class='input pr-6 pl-6 input_type_password input_size_default']/label[text()='Пароль']");
    private By fieldActive = By.xpath("//div[@class='input pr-6 pl-6 input_type_text input_size_default input_status_active']/input[@class='text input__textfield text_type_main-default']");
    private By passwordFieldActive = By.xpath("//div[@class='input pr-6 pl-6 input_type_password input_size_default input_status_active']/input[@class='text input__textfield text_type_main-default']");
    private By wrongPasswordError = By.xpath("//div/p[text()='Некорректный пароль']");
    private By signUpButton = By.xpath("//form[@class ='Auth_form__3qKeq mb-20']/button[text()='Зарегистрироваться']");
    private By logInPageLink =  By.linkText("Войти");

    public RegistrationPageObject(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Filling registration form with correct data and sign in")
    public void formFillingSignIn(String name, String email, String password){
        driver.findElement(nameField).click();
        driver.findElement(fieldActive).sendKeys(name);
        driver.findElement(emailField).click();
        driver.findElement(fieldActive).sendKeys(email);
        driver.findElement(passwordField).click();
        driver.findElement(passwordFieldActive).sendKeys(password);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.findElement(signUpButton).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
    }

    @Step("Filling registration form with wrong password and check error presence")
    public boolean formFillingWrongPasswordError(String name, String email, String password){
        driver.findElement(nameField).click();
        driver.findElement(fieldActive).sendKeys(name);
        driver.findElement(emailField).click();
        driver.findElement(fieldActive).sendKeys(email);
        driver.findElement(passwordField).click();
        driver.findElement(passwordFieldActive).sendKeys(password);
        driver.findElement(signUpButton).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        return driver.findElement(wrongPasswordError).isDisplayed();
    }
    @Step("Click log in page link at registration page")
    public void logInLinkClickRegPage(){
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",driver.findElement(logInPageLink));
        driver.findElement(logInPageLink).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
    }
}
