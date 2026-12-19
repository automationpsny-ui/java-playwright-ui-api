package api;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.microsoft.playwright.APIResponse;
import org.testng.Assert;
import com.microsoft.playwright.options.RequestOptions;
import org.testng.annotations.Test;

/*
 * API tests for https://restful-api.dev
 *
 * Every test follows the same 3 steps:
 *   1. SEND the request
 *   2. PRINT the response (so we can see it in the console)
 *   3. CHECK the response with Assert
 *
 * "priority" decides the order: 1 runs first, then 2, then 3 ...
 *
 * The CRUD tests share the created ID and run in sequence.
 * dependsOnMethods skips later steps if a prerequisite fails.
 * A successful full run sends 9 requests; API limits may vary.
 */
public class ObjectsApiTest extends ApiBaseTest {

    // Base URL and request are inherited from ApiBaseTest.
    String endpoint = "/objects";

    // We save the id of the object we create, so the next tests can use it
    String newObjectId;

    // ================= READ (GET) =================

    @Test(priority = 1)
    public void getAllObjects() {
        // 1. Send
        APIResponse response = request.get(endpoint);

        // 2. Print
        System.out.println("Status: " + response.status());

        // 3. Check
        Assert.assertEquals(response.status(), 200);

        // The answer is a LIST of objects: [ {...}, {...}, ... ]
        JsonArray list = JsonParser.parseString(response.text()).getAsJsonArray();
        System.out.println("Number of objects: " + list.size());
        Assert.assertTrue(list.size() > 0, "The list should not be empty");
    }

    @Test(priority = 2)
    public void getOneObject() {
        // 1. Send
        String url = endpoint + "/7";
        APIResponse response = request.get(url);

        // 2. Print
        System.out.println("Status: " + response.status());
        System.out.println("Body: " + response.text());

        // 3. Check
        Assert.assertEquals(response.status(), 200);

        // The answer is ONE object: { "id": "7", "name": "...", "data": {...} }
        JsonObject json = JsonParser.parseString(response.text()).getAsJsonObject();
        String name = json.get("name").getAsString();
        Assert.assertEquals(name, "Apple MacBook Pro 16");
    }

    @Test(priority = 3)
    public void getTwoObjects() {
        // 1. Send
        String url = endpoint + "?id=3&id=5";
        APIResponse response = request.get(url);

        // 2. Print
        System.out.println("Body: " + response.text());

        // 3. Check: we asked for 2 objects, so we should get 2 back
        Assert.assertEquals(response.status(), 200);
        JsonArray list = JsonParser.parseString(response.text()).getAsJsonArray();
        Assert.assertEquals(list.size(), 2);
    }

    // ================= CREATE (POST) =================

    @Test(priority = 4)
    public void createObject() {   //POST
        // The JSON we send. It looks exactly like the Body tab in Postman.
        String body = """
                {
                  "name": "Student Laptop2",
                  "data": {
                    "year": 2025,
                    "price": 999.99,
                    "color": "black"
                  }
                }
                """;

        // 1. Send
        RequestOptions options = RequestOptions.create();
        options.setData(body);

        APIResponse response = request.post(endpoint, options);

        //https://api.restful-api.dev - URL (base URL)
        // /objects - EndPoint
        // /7 - Path parameter - path param

        // 2. Print
        System.out.println("Status: " + response.status());
        System.out.println("Body: " + response.text());

        // 3. Check------------------
        Assert.assertTrue(response.ok(), "Create failed. Status was " + response.status());

        JsonObject json = JsonParser.parseString(response.text()).getAsJsonObject();
        Assert.assertEquals(json.get("name").getAsString(), "Student Laptop2");

//        Assert.assertEquals(json.get("data.year").getAsString(), "2025");
//        Assert.assertEquals(json.get("color").getAsString(), "black");

//        Assert.assertEquals(json.get("id").getAsString(), );


        // Save the new id for the next tests
        newObjectId = json.get("id").getAsString();
        System.out.println("New object id: " + newObjectId);
    }

    @Test(priority = 5, dependsOnMethods = "createObject")
    public void getCreatedObject() {
        // 1. Send
        String url = endpoint + "/" + newObjectId;
        APIResponse response = request.get(url);

        // 2. Print
        System.out.println("Body: " + response.text());

        // 3. Check: the object we created really exists
        Assert.assertEquals(response.status(), 200);
        JsonObject json = JsonParser.parseString(response.text()).getAsJsonObject();
        Assert.assertEquals(json.get("name").getAsString(), "Student Laptop");
    }

    // ================= UPDATE (PUT and PATCH) =================

    @Test(priority = 6, dependsOnMethods = "getCreatedObject")
    public void updateObject() {
        // PUT replaces EVERYTHING, so we send the full object again
        String body = """
                {
                  "name": "Student Laptop Updated",
                  "data": {
                    "year": 2026,
                    "price": 1199.99,
                    "color": "silver"
                  }
                }
                """;

        // 1. Send
        String url = endpoint + "/" + newObjectId;
        RequestOptions options = RequestOptions.create();
        options.setData(body);
        APIResponse response = request.put(url, options);

        // 2. Print
        System.out.println("Body: " + response.text());

        // 3. Check -----
        Assert.assertEquals(response.status(), 200);
        JsonObject json = JsonParser.parseString(response.text()).getAsJsonObject();
        Assert.assertEquals(json.get("name").getAsString(), "Student Laptop Updated");

        // "data" is an object inside the object, so we open it first
        JsonObject data = json.get("data").getAsJsonObject();
        Assert.assertEquals(data.get("color").getAsString(), "silver");
    }

    @Test(priority = 7, dependsOnMethods = "updateObject")
    public void partiallyUpdateObject() {
        // PATCH changes ONLY what we send. Here: only the name.
        String body = """
                {
                  "name": "Patched Laptop"
                }
                """;

        // 1. Send
        String url = endpoint + "/" + newObjectId;
        RequestOptions options = RequestOptions.create();
        options.setData(body);
        APIResponse response = request.patch(url, options);

        // 2. Print
        System.out.println("Body: " + response.text());

        // 3. Check
        Assert.assertEquals(response.status(), 200);
        JsonObject json = JsonParser.parseString(response.text()).getAsJsonObject();
        Assert.assertEquals(json.get("name").getAsString(), "Patched Laptop");
    }

    // ================= DELETE =================

    @Test(priority = 8, dependsOnMethods = "partiallyUpdateObject")
    public void deleteObject() {
        // 1. Send
        String url = endpoint + "/" + newObjectId;
        APIResponse response = request.delete(url);

        // 2. Print
        System.out.println("Body: " + response.text());

        // 3. Check: the message should mention our id
        Assert.assertEquals(response.status(), 200);
        Assert.assertTrue(response.text().contains(newObjectId));
    }

    @Test(priority = 9, dependsOnMethods = "deleteObject")
    public void deletedObjectIsGone() {
        // 1. Send: try to get the object we just deleted
        String url = endpoint + "/" + newObjectId;
        APIResponse response = request.get(url);

        // 2. Print
        System.out.println("Status: " + response.status());

        // 3. Check: 404 means "Not Found"
        Assert.assertEquals(response.status(), 404);
    }
}
