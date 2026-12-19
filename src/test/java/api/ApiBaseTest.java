package api;

import com.microsoft.playwright.APIRequest;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.Playwright;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.util.HashMap;

/*
 * ApiBaseTest is like BaseClass, but for API testing.
 *
 * BaseClass  -> opens a BROWSER
 * ApiBaseTest -> opens an API CLIENT (like Postman, but inside Java)
 *
 * There is no browser window in API testing.
 */
public class ApiBaseTest {

    protected Playwright playwright;
    protected APIRequestContext request;   // this object sends GET, POST, PUT, PATCH, DELETE

    @BeforeClass
    public void setUpApi() {
        // Step 1: start Playwright
        playwright = Playwright.create();

        // Step 2: headers that every request will send (like the Headers tab in Postman)
        HashMap<String, String> headers = new HashMap<>();
        headers.put("Content-Type", "application/json");   // "I am sending JSON"
        headers.put("Accept", "application/json");         // "Please answer with JSON"

        // Step 3: create the API client
        APIRequest.NewContextOptions options = new APIRequest.NewContextOptions();
        options.setBaseURL("https://api.restful-api.dev");  // so we can write "/objects" instead of the full URL
        options.setExtraHTTPHeaders(headers);

        request = playwright.request().newContext(options);
    }

    @AfterClass
    public void tearDownApi() {
        // Close everything when all tests in the class are finished
        if (request != null) {
            request.dispose();
        }
        if (playwright != null) {
            playwright.close();
        }
    }
}
