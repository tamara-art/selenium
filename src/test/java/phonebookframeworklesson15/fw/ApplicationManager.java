package phonebookframeworklesson15.fw;

import com.google.common.io.Files;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

public class ApplicationManager {

    protected WebDriver wd;

    MenuHelper menuHelper;
    LoginPageHelper loginPageHelper;
    AddContactsPageHelper addContactsPageHelper;
    ContactsPageHelper contactsPageHelperl;

    public MenuHelper getMenuHelper() {
        return menuHelper;
    }

    public LoginPageHelper getLoginPageHelper() {
        return loginPageHelper;
    }

    public AddContactsPageHelper getAddContactsPageHelper() {
        return addContactsPageHelper;
    }

    public ContactsPageHelper getContactsPageHelperl() {
        return contactsPageHelperl;
    }

    public void initApp() {
        wd = new ChromeDriver();

        loginPageHelper = new LoginPageHelper(wd);
        addContactsPageHelper = new AddContactsPageHelper(wd);
        contactsPageHelperl = new ContactsPageHelper(wd);
        menuHelper = new MenuHelper(wd);

        wd.manage().window().maximize();
        wd.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

        goToLoginPage();
    }

    public void stopApp() throws InterruptedException {
        TimeUnit.SECONDS.sleep(1);
        wd.quit();
    }

    public void goToLoginPage() {
        wd.navigate().to("https://contacts-app.tobbymarshall815.vercel.app/login");
    }

    protected void goToContactsPage() {
    }

    public void goToAddContactsPage() {
    }

    public String takeScreenShot() {
        File tmpScreenshotFile = ((TakesScreenshot)wd).getScreenshotAs(OutputType.FILE);
        String pathName = "screenshots/" + System.currentTimeMillis() + ".png";
        File screenshotFile = new File(pathName);
        try {
            Files.copy(tmpScreenshotFile, screenshotFile);
        }catch (IOException e){
            e.printStackTrace();
        }
        return pathName;
    }
}
