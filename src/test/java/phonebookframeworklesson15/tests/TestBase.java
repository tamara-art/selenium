package phonebookframeworklesson15.tests;


import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import phonebookframeworklesson15.fw.ApplicationManager;

public class TestBase {

    protected static ApplicationManager app = new ApplicationManager();

    @BeforeMethod
    public void setUp() throws InterruptedException {
        app.initApp();
    }

    @AfterMethod (alwaysRun = true)
    public void tearDown(ITestResult result) throws InterruptedException {
        if (!result.isSuccess()) app.takeScreenShot();
        app.stopApp();
    }

}
