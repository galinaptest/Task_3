import constants.PageAddress;
import io.restassured.RestAssured;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;

public class BaseTest {

    private DriverFactory factory = new DriverFactory();
    protected WebDriver driver;
    @BeforeEach
    public void setUp() {
        factory.initDriver();
        RestAssured.baseURI = PageAddress.URL;
        driver = factory.getDriver();
        driver.get(PageAddress.URL);
    }
    @AfterEach
    public void tearDown() {
        factory.getDriver().quit();
    }
}
