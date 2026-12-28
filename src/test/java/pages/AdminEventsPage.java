package pages;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
public class AdminEventsPage {
    Page page;
    String EVENT_TITLE_INPUT = "#event-title-input";
    String  DESCRIPTION_TEXTAREA= "#admin-event-form textarea";
    String  CATEGORY_LABEL= "Category";
    String CITY_LABEL = "#city";
    String VENUE_LABEL = "#venue";
    String DATE_TIME_LABEL = "Event Date & Time";
    String TOTAL_SEATS_LABEL = "Total Seats";
    String PRICE_LABEL = "Price ($)";
    String ADD_EVENT_BTN= "#add-event-btn";
    private static final String SUCCESS_TOAST = "Event created!";
    public AdminEventsPage(Page page){
        this.page = page;
    }
    public void goTo(){
        page.navigate("https://eventhub.rahulshettyacademy.com/admin/events");
    }
    public void createEvents(String title, String description, String category, String city, String venue, String dateTime, String price, String totalSeats){
        page.locator(EVENT_TITLE_INPUT).fill(title, new Locator.FillOptions().setTimeout(10000));
        // page.getByPlaceholder("Describe the event…").fill("This even will have numbers of interview to select valuable talent to perform technical show.");
        page.locator(DESCRIPTION_TEXTAREA).fill(description);
        page.getByLabel(CATEGORY_LABEL).selectOption(category);
        //page.getByLabel("City").selectOption("Test City");
        page.locator(CITY_LABEL).fill(city);
        //page.getByLabel("Venue").selectOption("Test Venue");
        page.locator(VENUE_LABEL).fill(venue);
        page.getByLabel(DATE_TIME_LABEL).fill(dateTime);
        //page.waitForTimeout(3000);
        page.getByLabel(TOTAL_SEATS_LABEL).fill(totalSeats);
        page.getByLabel(PRICE_LABEL).fill(price);
        page.locator(ADD_EVENT_BTN).click(new Locator.ClickOptions().setTimeout(12000));
        //event created
        assertThat(page.getByText(SUCCESS_TOAST)).isVisible();
    }

}
