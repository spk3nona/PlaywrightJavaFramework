package tests;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.WaitUntilState;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.nio.file.Paths;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class UIValidationsContinuedTest {
    Playwright playwright;
    Browser browser;
    Page page;
    BrowserContext context;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        page = browser.newPage();
        page.navigate("https://rahulshettyacademy.com/AutomationPractice/", new Page.NavigateOptions().setWaitUntil(WaitUntilState.DOMCONTENTLOADED));

            }
            @Test(groups = {"smoke"})
    public void popupValidations() {
                assertThat(page.getByPlaceholder("Hide/Show Example")).isVisible();
                page.locator("#hide-textbox").click();
                assertThat(page.getByPlaceholder("Hide/Show Example")).isHidden();
                page.onDialog(dialog -> dialog.accept());
                page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Alert")).click();
                page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Mouse Hover")).hover();
                page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Top")).click();
                FrameLocator framePage = page.frameLocator("#courses-iframe");
                framePage.getByRole(AriaRole.LINK, new FrameLocator.GetByRoleOptions().setName("Learning paths")).click();
                //  page.setDefaultTimeout(3000);
                String textCheck = framePage.locator(".inner-box h1").textContent();
                System.out.println(textCheck);
            }
               @Test
    public void screenShotTest()
               {
                   page.setDefaultTimeout(50000);
                   page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("pagescreenshot.png")));
                  Locator displayedEditBox = page.getByPlaceholder("Hide/Show Example");
                  displayedEditBox.screenshot(new Locator.ScreenshotOptions().setPath(Paths.get("editboxses.png")));
                  page.locator("#hide-textbox").click();
                  page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("pagePostscreenshot.png")));




            }
}


