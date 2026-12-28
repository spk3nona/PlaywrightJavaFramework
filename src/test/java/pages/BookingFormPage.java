package pages;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
public class BookingFormPage {
     static Page page;
    private static final String FULL_NAME_LABEL = "Full Name";
    private static final String CUSTOMER_EMAIL_ID = "#customer-email";
    private static final String PHONE_PLACEHOLDER = "+91 98765 43210";
public BookingFormPage(Page page)
{
    this.page =page;
}
  public static void fillAndConfirm(String fullName, String email, String phone)
{
    page.getByLabel(FULL_NAME_LABEL).fill(fullName);
    //page.getByPlaceholder("you@email.com").fill("itisbeatifulw2liv@gmail.com");
    page.locator(CUSTOMER_EMAIL_ID).fill(email, new Locator.FillOptions().setTimeout(10000));
    //page.locator("#phone").fill("0000000000");
    page.getByPlaceholder(PHONE_PLACEHOLDER).fill(phone);
    //page.locator("#confirm-booking").click();
    page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Confirm Booking")).click();
    assertThat(page.getByText("Your tickets are reserved.")).isVisible();
}
}

