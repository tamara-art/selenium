package phonebookframeworklesson15.tests;


import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import phonebookframeworklesson15.model.User;

public class RegistrationTests extends TestBase {

    User newValidUser = new User(generateUserEmail(), "ZZxcv_1!");

    @BeforeMethod
    public void SetUp() {
        app.initApp();
    }

    @Test
    public void testRegistrationPositive() {
        app.getLoginPageHelper().registerUser(newValidUser);
        Assert.assertTrue(app.getMenuHelper().isUserSignedIn(), "Registered user is signed in");
    }

    public String generateUserEmail() {
        return "mail" + System.currentTimeMillis() + "@mail.com";
    }
}
