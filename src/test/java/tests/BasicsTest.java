package tests;

import com.microsoft.playwright.*;
import com.microsoft.playwright.assertions.LocatorAssertions;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.options.AriaRole;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
public class BasicsTest {
    // Invoke browser  > Invoke tab > type url
    //headless/ headed
    Browser browser;
    Playwright playwright;
    Page page;
    @BeforeMethod
    public void setup () {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setChannel("chrome").setHeadless(false));
       page  = browser.newPage();
       page.setDefaultTimeout(8000);
        page.navigate("https://eventhub.rahulshettyacademy.com/login");
        PlaywrightAssertions.setDefaultAssertionTimeout(7000);
    }
    @Test( description = "create Event - Book events")
    public void DemoTest() {
         System.out.println(page.title());
         assertThat(page).hasTitle("EventHub — Discover & Book Events");
         //page.getByLabel("email").fill("rahulshetty1@yahoo.com");
        page.getByPlaceholder("you@email.com").fill("itisbeatifulw2liv@gmail.com" +
                "");
        page.getByLabel("Password").fill("Testng1@");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign In")).click();
        assertThat(page.getByRole(AriaRole.LINK,
                new Page.GetByRoleOptions().setName("Browse Events →"))).isVisible();
        page.navigate("https://eventhub.rahulshettyacademy.com/admin/events");
        page.locator("#event-title-input").fill("Inteview1", new Locator.FillOptions().setTimeout(10000));
       // page.getByPlaceholder("Describe the event…").fill("This even will have numbers of interview to select valuable talent to perform technical show.");
        page.locator("#admin-event-form textarea").fill("Nona testing meeting");
        page.getByLabel("Category").selectOption("Concert");
        //page.getByLabel("City").selectOption("Test City");
       page.locator("#city").fill("Test City");
        //page.getByLabel("Venue").selectOption("Test Venue");
        page.locator("#venue").fill("Test Venue");
        page.getByLabel("Event Date & Time").fill("2027-01-28T08:27");
        //page.waitForTimeout(3000);

        page.getByLabel("Total Seats").fill("500");
        page.getByLabel("Price ($)").fill("50");
        page.locator("#add-event-btn").click(new Locator.ClickOptions().setTimeout(12000));

        //event created
        assertThat(page.getByText("Event created!")).isVisible();


        //step 2 -Find newly created event in the event page
        page.locator("#nav-events").click();
        Locator eventCards = page.getByTestId("event-card"); // {Loc1, Loc2...}
        System.out.println(eventCards.count());
        // Visibility of the card which we have added
     Locator targetCard = eventCards.filter(new Locator.FilterOptions().setHasText("Inteview1"));
      assertThat(targetCard).isVisible(new LocatorAssertions.IsVisibleOptions().setTimeout(10000));
     String seatsText = targetCard.getByText("seats").innerText();
     System.out.println(seatsText);
        int seatNumBeforeBooking  = Integer.parseInt(seatsText.split(" ")[0]);
     targetCard.getByTestId("book-now-btn").click();

     //book tickets
        page.getByLabel("Full Name").fill("Nona Test");
        //page.getByPlaceholder("you@email.com").fill("itisbeatifulw2liv@gmail.com");
        page.locator("#customer-email").fill("itisbeatifulw2liv@gmail.com", new Locator.FillOptions().setTimeout(10000));
        //page.locator("#phone").fill("0000000000");
        page.getByPlaceholder("+91 98765 43210").fill("0000000000");
        //page.locator("#confirm-booking").click();
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Confirm Booking")).click();
          assertThat(page.getByText("Your tickets are reserved.")).isVisible();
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
        Locator targetCardAfterBooking = eventCardsAfterBooking.filter(new Locator.FilterOptions().setHasText("Inteview1"));
        assertThat(targetCard).isVisible(new LocatorAssertions.IsVisibleOptions().setTimeout(10000));
        String seatsTextAfterBooking = targetCardAfterBooking.getByText("seats").innerText();
        System.out.println(seatsTextAfterBooking);
        // AfterBookings < BeforeBookings
        //498 seats available
        int seatNumAfterBooking  = Integer.parseInt(seatsTextAfterBooking.split(" ")[0]);

        Assert.assertTrue(seatNumBeforeBooking > seatNumAfterBooking);
















    }
}
