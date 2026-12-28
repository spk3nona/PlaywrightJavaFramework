package tests;
import com.microsoft.playwright.*;
import com.microsoft.playwright.assertions.LocatorAssertions;
import com.microsoft.playwright.options.AriaRole;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
public class FrameworkBuildTest extends TestBase{
    // Invoke browser  > Invoke tab > type url
    //headless/ headed
    @Test(groups = {"framework"},description = "create Event - Book events")
    public void DemoTest() {
        String eventTitle  = "Playwright Framework Optimization";
        LoginPage loginPage = new LoginPage(page, base_url);
        loginPage.loginToApplication();
        DashboardPage dashboardPage = loginPage.loginToApplication();
        //DashboardPage dashboardPage = new DashboardPage(page); // no necessary to keep having many objects
        dashboardPage.waitForEventsToLoad();
        AdminEventsPage adminEventsPage = new AdminEventsPage(page);
        adminEventsPage.goTo();
        // Step 1 create event from admin page
        adminEventsPage.createEvents(
                eventTitle,
                "Learning Point",
                "Workshop",
                "Test City",
                "Test Venue",
                "2027-01-14T10:00",
                "0",
                "100"
        );


        //step 2 -Find newly created event in the event page
     EventsPage eventsPage = new EventsPage(page);
     eventsPage.goTo();
     Locator targetCard = eventsPage.findEventCard(eventTitle);
     int seatsNumBeforeBooking = eventsPage.getSeatsCount(targetCard);
     BookingFormPage bookingFormPage = eventsPage.proceedToBookingEvent(targetCard);
     BookingFormPage.fillAndConfirm("Nona Test",
                "itisbeatifulw2liv@gmail.com",
                "0000000000");

//        System.out.println(
//                eventCards.count());
        // Visibility of the card which we have added

//      assertThat(targetCard).isVisible(new LocatorAssertions.IsVisibleOptions().setTimeout(10000));
//     String seatsText = targetCard.getByText("seats").innerText();
//     System.out.println("Before every booking started: "+seatsText);
//        int seatNumBeforeBooking  = Integer.parseInt(seatsText.split(" ")[0]);


     //book tickets

         ;
        String bookingRef = page.locator(".booking-ref").innerText();
        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("View My Bookings")).click();

        // verify in booking history
        Locator bookingCards = page.locator("#booking-card"); // {locator1, locator2, ...}
        Locator targetBookingCards = bookingCards.filter(new Locator.FilterOptions().setHasText(bookingRef));
        assertThat(targetBookingCards).isVisible();
      //Seat count reduction check
        page.locator("#nav-events").click();
        page.waitForTimeout(1000);
        Locator eventCardsAfterBooking = page.getByTestId("event-card"); // {Loc1, Loc2...}
           // Visibility of the card which we have added
        Locator targetCardAfterBooking = eventCardsAfterBooking.filter(new Locator.FilterOptions().setHasText(eventTitle));
        //assertThat(targetCard).isVisible(new LocatorAssertions.IsVisibleOptions().setTimeout(10000));
        String seatsTextAfterBooking = targetCardAfterBooking.getByText("seats").innerText();
        System.out.println("After each booking done: "+seatsTextAfterBooking);
        // AfterBookings < BeforeBookings
        //498 seats available
        int seatNumAfterBooking  = Integer.parseInt(seatsTextAfterBooking.split(" ")[0]);

        Assert.assertTrue(seatsNumBeforeBooking > seatNumAfterBooking);
















    }
}
