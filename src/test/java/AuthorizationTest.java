import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import page.object.LoginPageObject;
import page.object.MainPageObject;
import page.object.PasswordRecoverPageObject;
import page.object.RegistrationPageObject;
import requests.body.UserLoginRequest;
import requests.body.UserRegisterRequest;
import response.body.UserLoginResponse;

import java.util.stream.Stream;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AuthorizationTest extends BaseTest{
    @ParameterizedTest
    @MethodSource("dataProvider")
    @DisplayName("Check success authorization - Account button in header")
    public void authAccountHeaderButtonSuccess(String email, String password, String name){
        postUserRegistration(email,password,name);
        MainPageObject objMainPage = new MainPageObject(driver);
        LoginPageObject objLoginPage = new LoginPageObject(driver);
        objMainPage.accountHeaderButtonClick();
        objLoginPage.formFillingLogIn(email,password);
        boolean actual = objMainPage.logInSuccessCheck();
        assertTrue(actual, "Пользователь не авторизован");
        Response response = postUserLogin(email,password);
        String token = response.as(UserLoginResponse.class).getAccessToken();
        deleteUser(token);
    }
    @ParameterizedTest
    @MethodSource("dataProvider")
    @DisplayName("Check success authorization - Log in button on the main page")
    public void authLogInButtonMainPageSuccess(String email, String password, String name){
        postUserRegistration(email,password,name);
        MainPageObject objMainPage = new MainPageObject(driver);
        LoginPageObject objLoginPage = new LoginPageObject(driver);
        objMainPage.logInMainPageButtonClick();
        objLoginPage.formFillingLogIn(email,password);
        boolean actual = objMainPage.logInSuccessCheck();
        assertTrue(actual, "Пользователь не авторизован");
        Response response = postUserLogin(email,password);
        String token = response.as(UserLoginResponse.class).getAccessToken();
        deleteUser(token);
    }
    @ParameterizedTest
    @MethodSource("dataProvider")
    @DisplayName("Check success authorization - Log in button on registration page")
    public void authLogInButtonRegPageSuccess(String email, String password, String name){
        postUserRegistration(email,password,name);
        MainPageObject objMainPage = new MainPageObject(driver);
        RegistrationPageObject objRegistrationPage = new RegistrationPageObject(driver);
        LoginPageObject objLoginPage = new LoginPageObject(driver);
        objMainPage.logInMainPageButtonClick();
        objLoginPage.signInButtonClick();
        objRegistrationPage.logInLinkClickRegPage();
        objLoginPage.formFillingLogIn(email,password);
        boolean actual = objMainPage.logInSuccessCheck();
        assertTrue(actual, "Пользователь не авторизован");
        Response response = postUserLogin(email,password);
        String token = response.as(UserLoginResponse.class).getAccessToken();
        deleteUser(token);
    }
    @ParameterizedTest
    @MethodSource("dataProvider")
    @DisplayName("Check success authorization - Log in button on password recover page")
    public void authLogInButtonPasRecPageSuccess(String email, String password, String name){
        postUserRegistration(email,password,name);
        MainPageObject objMainPage = new MainPageObject(driver);
        PasswordRecoverPageObject objPasswordRecoverPage = new PasswordRecoverPageObject(driver);
        LoginPageObject objLoginPage = new LoginPageObject(driver);
        objMainPage.logInMainPageButtonClick();
        objLoginPage.passwordRecoverLinkClick();
        objPasswordRecoverPage.logInLinkClickPasRecPage();
        objLoginPage.formFillingLogIn(email,password);
        boolean actual = objMainPage.logInSuccessCheck();
        assertTrue(actual, "Пользователь не авторизован");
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
