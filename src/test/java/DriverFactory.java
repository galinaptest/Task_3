
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;


public class DriverFactory {
    private WebDriver driver;

    public void initDriver() {
        if ("yandex".equals(System.getProperty("browser"))) {
            initYandex();
        } else {
            setupChrome();
        }
         }
    public void setupChrome() {
        driver = new ChromeDriver();
    }

    private void initYandex() {
        System.setProperty("webdriver.chrome.driver", "C:/Users/galus/Downloads/yandexdriver-26.3.0.2120-win64/yandexdriver.exe");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless");
        options.addArguments("--disable-notifications");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--disable-web-security");
        driver = new ChromeDriver(options);
    }

    public WebDriver getDriver() {
        return driver;
    }
}