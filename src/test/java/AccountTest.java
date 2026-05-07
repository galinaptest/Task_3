import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import page.object.AccountPageObject;
import page.object.LoginPageObject;
import page.object.MainPageObject;
import requests.body.UserLoginRequest;
import requests.body.UserRegisterRequest;
import response.body.UserLoginResponse;

import java.util.stream.Stream;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AccountTest extends BaseTest{
    @ParameterizedTest
    @MethodSource("dataProvider")
    @DisplayName("Check account enter - Account button in header")
    public void enterAccountHeaderButtonSuccess(String email, String password, String name){
        postUserRegistration(email,password,name);
        MainPageObject objMainPage = new MainPageObject(driver);
        LoginPageObject objLoginPage = new LoginPageObject(driver);
        AccountPageObject objAccountPage = new AccountPageObject(driver);
        objMainPage.accountHeaderButtonClick();
        objLoginPage.formFillingLogIn(email,password);
        objMainPage.accountHeaderButtonClick();
        boolean actual = objAccountPage.signUpSuccessCheck();
        assertTrue(actual, "Пользователь не перешел в личный кабинет");
        Response response = postUserLogin(email,password);
        String token = response.as(UserLoginResponse.class).getAccessToken();
        deleteUser(token);
    }
    @ParameterizedTest
    @MethodSource("dataProvider")
    @DisplayName("Check transition from account to burger constructor - Link \"Constructor\"")
    public void transAccountBurgerConstructorLinkSuccess(String email, String password, String name){
        postUserRegistration(email,password,name);
        MainPageObject objMainPage = new MainPageObject(driver);
        LoginPageObject objLoginPage = new LoginPageObject(driver);
        AccountPageObject objAccountPage = new AccountPageObject(driver);
        objMainPage.accountHeaderButtonClick();
        objLoginPage.formFillingLogIn(email,password);
        objMainPage.accountHeaderButtonClick();
        objAccountPage.logoLinkClick();
        boolean actual = objMainPage.transitionToConstructorCheck();
        assertTrue(actual, "Пользователь не перешел в конструктор бургеров");
        Response response = postUserLogin(email,password);
        String token = response.as(UserLoginResponse.class).getAccessToken();
        deleteUser(token);
    }
    @ParameterizedTest
    @MethodSource("dataProvider")
    @DisplayName("Check transition from account to burger constructor - Logo \"Stellar Burgers\"")
    public void transAccountBurgerConstructorLogoSuccess(String email, String password, String name){
        postUserRegistration(email,password,name);
        MainPageObject objMainPage = new MainPageObject(driver);
        LoginPageObject objLoginPage = new LoginPageObject(driver);
        AccountPageObject objAccountPage = new AccountPageObject(driver);
        objMainPage.accountHeaderButtonClick();
        objLoginPage.formFillingLogIn(email,password);
        objMainPage.accountHeaderButtonClick();
        objAccountPage.constructorLinkClick();
        boolean actual = objMainPage.transitionToConstructorCheck();
        assertTrue(actual, "Пользователь не перешел в конструктор бургеров");
        Response response = postUserLogin(email,password);
        String token = response.as(UserLoginResponse.class).getAccessToken();
        deleteUser(token);
    }
    @ParameterizedTest
    @MethodSource("dataProvider")
    @DisplayName("Check log out from account")
    public void logOutAccountSuccess(String email, String password, String name){
        postUserRegistration(email,password,name);
        MainPageObject objMainPage = new MainPageObject(driver);
        LoginPageObject objLoginPage = new LoginPageObject(driver);
        AccountPageObject objAccountPage = new AccountPageObject(driver);
        objMainPage.accountHeaderButtonClick();
        objLoginPage.formFillingLogIn(email,password);
        objMainPage.accountHeaderButtonClick();
        objAccountPage.logOutButtonClick();
        boolean actual = objLoginPage.logInFormDisplayedCheck();
        assertTrue(actual, "Пользователь не вышел из профиля");
        Response response = postUserLogin(email,password);
        String token = response.as(UserLoginResponse.class).getAccessToken();
        deleteUser(token);
    }

    //шаги
    @Step("User registration by POST request to /register")
    public void postUserRegistration(String email,String password, String name) {
        UserRegisterRequest user = new UserRegisterRequest(email,password,name);
        given()
                .header("Content-Type", "application/json")
                .and()
                .body(user)
                .post("/api/auth/register");
    }
    @Step("Get accessToken from POST /login response")
    public Response postUserLogin(String email, String password) {
        UserLoginRequest user = new UserLoginRequest(email,password);
        Response response =  given()
                .header("Content-Type", "application/json")
                .and()
                .body(user)
                .post("/api/auth/login");
        return response;
    }
    @Step("Delete user by DELETE request to /user")
    public void deleteUser(String accessToken){
        given()
                .header("Content-Type", "application/json")
                .header("Authorization", accessToken)
                .delete("/api/auth/user");
    }
    //данные
    private static Stream<Arguments> dataProvider() {
        return Stream.of(
                Arguments.of("test_user3602@yandex.ru","qwerty","TestUser"));
    }
}
