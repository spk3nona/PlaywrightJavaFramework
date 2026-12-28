package pages;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.assertions.LocatorAssertions;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
public class EventsPage {
    Page page;
    public EventsPage(Page page){
        this.page = page;
    }
    public void goTo()
    {
        page.locator("#nav-events").click();
    }
    public Locator waitForEventsToLoad() {
        Locator eventCards = page.getByTestId("event-card"); // {Loc1, Loc2...}
        assertThat(eventCards.first()).isVisible();
        return eventCards;
    }
    public Locator findEventCard(String titleCard){
        Locator eventCards =  waitForEventsToLoad();
        Locator targetCard = eventCards.filter(new Locator.FilterOptions().setHasText(titleCard));
        assertThat(targetCard).isVisible(new LocatorAssertions.IsVisibleOptions().setTimeout(50000));
        //assertThat(targetCard).isVisible();
        return targetCard;
    }
    public int getSeatsCount(Locator targetCard){
       // assertThat(targetCard).isVisible(new LocatorAssertions.IsVisibleOptions().setTimeout(10000));
        // Locator targetCard = findEventCard(titleCard);
        String seatsText = targetCard.getByText("seats").innerText();
        System.out.println("Before every booking started: "+seatsText);
        return Integer.parseInt(seatsText.split(" ")[0]);
    }
    public BookingFormPage proceedToBookingEvent(Locator targetCard){
        //Locator targetCard = findEventCard(titleCard);
        targetCard.getByTestId("book-now-btn").click();
        return new BookingFormPage(page);
    }
}
