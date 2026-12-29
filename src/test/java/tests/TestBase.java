package tests;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.annotations.BeforeMethod;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class TestBase {
    Browser browser;
    Playwright playwright;
    Page page;
    String base_url;
    @BeforeMethod(alwaysRun = true)
    public void setup () throws IOException {
        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream("src/main/resources/config.properties");
        prop.load(fis);
        //mvn test -Psmoke -Dbrower=chrome
        String browserName = System.getProperty("browser") != null ? System.getProperty("browser") : prop.getProperty("browser");
        String envName = System.getProperty("env") != null ? System.getProperty("env") : prop.getProperty("env");
        //String browserName = prop.getProperty("browser");
        playwright = Playwright.create();
        if("firefox". equals(browserName)){
            browser = playwright.firefox().launch();
        }
        else if("safari".equals(browserName)){
            browser = playwright.webkit().launch();
        } else {
            browser = playwright.chromium().launch();
          //  browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setChannel("chrome").setHeadless(false));
        }
        page  = browser.newPage();
        page.setDefaultTimeout(30000);
        base_url = prop.getProperty(envName+ "." +
                "base_url");

     //   PlaywrightAssertions.setDefaultAssertionTimeout(7000);
    }
}
