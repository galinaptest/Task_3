package page.object;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

public class PasswordRecoverPageObject {
    private WebDriver driver;

    public PasswordRecoverPageObject(WebDriver driver) {
        this.driver = driver;
    }

    private By logInPageLink =  By.linkText("Войти");

    @Step("Click log in page link at password recovery page")
    public void logInLinkClickPasRecPage(){
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",driver.findElement(logInPageLink));
        driver.findElement(logInPageLink).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
    }
}
