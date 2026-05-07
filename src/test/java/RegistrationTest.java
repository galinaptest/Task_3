import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import page.object.LoginPageObject;
import page.object.MainPageObject;
import page.object.RegistrationPageObject;
import requests.body.UserLoginRequest;
import response.body.UserLoginResponse;

import java.util.stream.Stream;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class RegistrationTest extends BaseTest{
    @ParameterizedTest
    @MethodSource("dataProvider")
    @DisplayName("New user registration success check")
    public void registrationAccountHeaderButtonSuccess(String email, String password, String name){
       MainPageObject objMainPage = new MainPageObject(driver);
        LoginPageObject objLoginPage = new LoginPageObject(driver);
        RegistrationPageObject objRegistrationPage = new RegistrationPageObject(driver);
        objMainPage.accountHeaderButtonClick();
        objLoginPage.signInButtonClick();
        objRegistrationPage.formFillingSignIn(name, email, password);
        boolean actual = objLoginPage.logInFormDisplayedCheck();
        assertTrue(actual, "Пользователь не зарегистрирован");
        Response response = postUserLogin(email,password);
        String token = response.as(UserLoginResponse.class).getAccessToken();
        deleteUser(token);
    }
    @ParameterizedTest
    @MethodSource("dataProviderWrongPassword")
    @DisplayName("New user registration error check when password is smaller than minimal constraint")
    public void registrationWrongPasswordError(String email, String password, String name){
        MainPageObject objMainPage = new MainPageObject(driver);
        LoginPageObject objLoginPage = new LoginPageObject(driver);
        RegistrationPageObject objRegistrationPage = new RegistrationPageObject(driver);
        objMainPage.accountHeaderButtonClick();
        objLoginPage.signInButtonClick();
        boolean actual = objRegistrationPage.formFillingWrongPasswordError(name, email, password);
        assertTrue(actual, "Нет проверки на минимальную длину пароля");
        Response response = postUserLogin(email,password);
        if(response.getStatusCode()==200){
            deleteUser(response.as(UserLoginResponse.class).getAccessToken());
        }
    }
    //шаги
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
    private static Stream<Arguments> dataProviderWrongPassword() {
        return Stream.of(
                Arguments.of("test_user3602@yandex.ru","qwe","TestUser"));
    }
}
