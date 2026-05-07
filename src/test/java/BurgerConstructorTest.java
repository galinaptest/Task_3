import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import page.object.MainPageObject;

import static org.junit.jupiter.api.Assertions.assertTrue;


public class BurgerConstructorTest extends BaseTest{
    @Test
    @DisplayName("Check menu switches")
    public void switchMenuSuccess(){
        MainPageObject objMainPage = new MainPageObject(driver);
        boolean actualSauce = objMainPage.switchSauceMenuSuccess();
        assertTrue(actualSauce, "Переключение в меню соусов не работает");
        boolean actualIngr = objMainPage.switchIngredientMenuSuccess();
        assertTrue(actualIngr, "Переключение в меню начинок не работает");
        boolean actualBuns = objMainPage.switchBunsMenuSuccess();
        assertTrue(actualBuns, "Переключение в меню булочек не работает");
    }
}
