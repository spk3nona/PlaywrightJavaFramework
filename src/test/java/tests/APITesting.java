package tests;

import com.jayway.jsonpath.JsonPath;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.RequestOptions;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.List;

public class APITesting {
   @Test
    public void e2eApiTest() {
      //login
       HashMap<Object, Object> loginPayload = new HashMap<>();
       loginPayload.put("email", "itisbeatifulw2liv@gmail.com");
       loginPayload.put("password", "Testng1@");

       Playwright playwright = Playwright.create();
       APIRequestContext apiRequest = playwright.request().newContext();
       APIResponse loginResponse = apiRequest.post("https://api.eventhub.rahulshettyacademy.com/api/auth/login",
               RequestOptions.create().setData(loginPayload));
       Assert.assertTrue(loginResponse.ok());
       System.out.println(loginResponse.text());
      String token = JsonPath.read(loginResponse.text(), "$.token");
      System.out.println("Login success "+token);
      //create event
      String eventTitle = "Playwright API Testing1";
      HashMap<Object, Object> creatEventPayload = new HashMap<>();
      creatEventPayload.put("title", eventTitle);
      creatEventPayload.put("description", "api");
      creatEventPayload.put("category", "Conference");
      creatEventPayload.put("venue", "Test Road");
      creatEventPayload.put("city", "Test City");
      creatEventPayload.put("eventDate", "2026-12-25T03:15:00.000Z");
      creatEventPayload.put("price", 49);
      creatEventPayload.put("totalSeats", 100);

     APIResponse eventResponse = apiRequest.post("https://api.eventhub.rahulshettyacademy.com/api/events",
              RequestOptions.create().setHeader("Authorization", "Bearer "+token)
                   .setData(creatEventPayload));



      Assert.assertTrue(eventResponse.ok(), "Create event API should succeed");
      int eventId = JsonPath.read(eventResponse.text(), "$.data.id");
      System.out.println("Event ID created is: "+eventId);
//      //Get Event
      APIResponse retrieveEvents = apiRequest.get("https://api.eventhub.rahulshettyacademy.com/api/events",
               RequestOptions.create().setQueryParam("page", "1").setQueryParam("limit", "12")
                       .setHeader("Authorization", "Bearer " +token));
      Assert.assertTrue(retrieveEvents.ok(), "Event Retrieval API should succeed");
      List<Integer> allEventIds = JsonPath.read(retrieveEvents.text(), "$.data[*].id");
      Assert.assertTrue(allEventIds.contains(eventId), "Created event should appear in the events list");
      System.out.println(allEventIds);
    //Delete event
      APIResponse deleteResponse =  apiRequest.delete("https://api.eventhub.rahulshettyacademy.com/api/events/"+ eventId,
               RequestOptions.create().setHeader("Authorization", "Bearer " +token));
      Assert.assertTrue(deleteResponse.ok());
//      //Verify deletion is success
       APIResponse verifyEventDelete = apiRequest.get("https://api.eventhub.rahulshettyacademy.com/api/events",
               RequestOptions.create().setQueryParam("page", "1").setQueryParam("limit", "12")
                       .setHeader("Authorization", "Bearer "+token));
       Assert.assertTrue(verifyEventDelete.ok(), "Post-delete events list all call should succeed");
      List<String> idsAfterDelete = JsonPath.read(verifyEventDelete.text(), "$.data[*].id");
      Assert.assertFalse(idsAfterDelete.contains(eventId), "Deleted event must no longer appear in the events list");
      System.out.println("Deletion verified: event no longer in list");
//All event after deletion
       APIResponse retrievePostEvents = apiRequest.get("https://api.eventhub.rahulshettyacademy.com/api/events",
               RequestOptions.create().setQueryParam("page", "1").setQueryParam("limit", "12")

                       .setHeader("Authorization", "Bearer " +token));
       List<String> afterDeleteEvent = JsonPath.read(retrievePostEvents.text(), "$.data[*].id");
    System.out.println(afterDeleteEvent);




   }
}
