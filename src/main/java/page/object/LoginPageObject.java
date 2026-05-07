package page.object;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.time.Duration;

public class LoginPageObject {
    private WebDriver driver;

    private By signUpButton = By.className("Auth_link__1fOlj");
    private By loginFormName = By.xpath("//div[@class ='Auth_login__3hAey']/h2[text()='Вход']");
    private By emailField = By.xpath("//div[@class='input pr-6 pl-6 input_type_text input_size_default']/label[text()='Email']");
    private By passwordField = By.xpath("//div[@class='input pr-6 pl-6 input_type_password input_size_default']/label[text()='Пароль']");
    private By emailFieldActive = By.xpath("//div[@class='input pr-6 pl-6 input_type_text input_size_default input_status_active']/input[@class='text input__textfield text_type_main-default']");
    private By passwordFieldActive = By.xpath("//div[@class='input pr-6 pl-6 input_type_password input_size_default input_status_active']/input[@class='text input__textfield text_type_main-default']");
    private By logInButton = By.xpath("//form[@class ='Auth_form__3qKeq mb-20']/button[text()='Войти']");
    private By passwordRecoverLink =  By.linkText("Восстановить пароль");

    public LoginPageObject(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Click sign in button")
    public void signInButtonClick(){
        WebElement element = driver.findElement(signUpButton);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        element.click();
    }

    @Step ("Check presence of log in form")
    public boolean logInFormDisplayedCheck(){
        return driver.findElement(loginFormName).isDisplayed();
    }

    @Step ("Filling of log in form and log in")
    public void formFillingLogIn(String email, String password){
        driver.findElement(emailField).click();
        driver.findElement(emailFieldActive).sendKeys(email);
        driver.findElement(passwordField).click();
        driver.findElement(passwordFieldActive).sendKeys(password);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.findElement(logInButton).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
    }
    @Step("Click password recover link")
    public void passwordRecoverLinkClick(){
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",driver.findElement(passwordRecoverLink));
        driver.findElement(passwordRecoverLink).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
    }
}
