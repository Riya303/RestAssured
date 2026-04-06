package stepDefination;

import Resources.APIResources;
import Resources.TestDataBuild;
import Resources.Utils;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.IOException;
import static io.restassured.RestAssured.given;
import static org.junit.Assert.assertEquals;

public class StepDefination extends Utils {
    RequestSpecification res;
    Response response;
    TestDataBuild testDataBuild = new TestDataBuild();
    APIResources resource;
    static String place_id;
    String urlsplit;
    String access_token;

    @Given("Add place Payload with {string}, {string} and {string}")
    public void add_place_payload_with_and(String name, String language, String address) throws IOException {
        res = given().spec(RequestSpecification()).body(testDataBuild.addPlacePayload(name, language, address));
    }
    @When("User calls {string} with {string} http request")
    public Response user_calls_with_post_http_request(String apiRequest, String method) {
        resource = APIResources.valueOf(apiRequest);
        if(method.equalsIgnoreCase("Post")) {
            response = res.when().post(resource.getResource()).then().spec(ResponseSpecification()).extract().response();
        }
        else if(method.equalsIgnoreCase("Get")) {
            response = res.queryParam("place_id",place_id).when().get(resource.getResource()).then().extract().response();
        }
        else if(method.equalsIgnoreCase("Delete")) {
            response = res.when().delete(resource.getResource()).then().extract().response();
        }
        System.out.println(response.getStatusCode());
        return response;

    }
    @Then("the API call is success with status code {int}")
    public void the_api_call_is_success_with_status_code(int statusCode) {
        assertEquals(response.getStatusCode(),200);

    }
    @Then("{string} in response body is {string}")
    public void in_response_body_is(String key, String Expectedvalue) {
        assertEquals(getJsonPath(response,key), Expectedvalue);
    }

    @Then("verify place_id created maps to {string} using {string}")
    public void verify_place_id_created_maps_to_using(String name, String apiRequest) {
        resource = APIResources.valueOf(apiRequest);
        place_id = getJsonPath(response,"place_id");
        response = user_calls_with_post_http_request(apiRequest,"GET");
        assertEquals(getJsonPath(response,"name"),name);
    }

    @Given("DeletePlace payload")
    public void delete_place_payload() throws IOException {
        res = given().spec(RequestSpecification()).body(testDataBuild.delete_place_payload(place_id));
    }
    @Then("verify place_id not present using {string}")
    public void verify_place_id_not_present_using(String apiRequest) {
        response = user_calls_with_post_http_request(apiRequest,"GET");
        assertEquals(response.getStatusCode(),404);
    }

    @Given("User extracts code through selenium")
    public void user_extracts_code_through_selenium() {

        //google not allow automation scripts now
//        ChromeOptions options = new ChromeOptions();
//        options.addArguments("--incognito");
//        WebDriver driver = new ChromeDriver(options);// enables incognito mode
//        driver.get("https://accounts.google.com/v3/signin/accountchooser?auth_url=https%3A%2F%2Faccounts.google.com%2Fo%2Foauth2%2Fv2%2Fauth&client_id=692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com&redirect_uri=https%3A%2F%2Frahulshettyacademy.com%2FgetCourse.php&response_type=code&scope=https%3A%2F%2Fwww.googleapis.com%2Fauth%2Fuserinfo.email&dsh=S1343271142%3A1775469752722696&o2v=2&service=lso&flowName=GeneralOAuthFlow&opparams=%253Fauth_url%253Dhttps%25253A%25252F%25252Faccounts.google.com%25252Fo%25252Foauth2%25252Fv2%25252Fauth&continue=https%3A%2F%2Faccounts.google.com%2Fsignin%2Foauth%2Fconsent%3Fauthuser%3Dunknown%26part%3DAJi8hANGhI1Fi8T8huD_QKSiUohMFmgbWU5G_LH8S_NnzM07NKyQL8LiLwKyydkc1r6LnGJ0Tv5XxrJwx_ssaOb4mhmn624dfCLN9t7ei8Y25LIyZ0j2SJYLGJo4ZXk74gKhwSI-goh9Ppp0GB5RsRfdgw2HNBz5oAfw83QGYp7GviCx2sSLhbEHX2lCs9CWOGcEj1Z2WAtpvRz6P5dFc-8ZYhplnM-5VXxWvay2CSXx7YwpeyzTxcom8A0c-0IJuetFNmNhUTGXOyg74vins7ktj7ejrwr3QQPJPtt_CKN0eOE4LXJ6Cz9inz0gfS_yMqJXT7frLgTvXIsqNcNbr3MBSiiVVY6-0QynTUxDMijvlNDdBWEZva5jKa_O40hdOdRpE8j66GLWoyvnL5c1D90qVTsRv1VdUKduCzZ42XH14ZfYl5xAxV6QszxzY9x9oa3Wv5lZn6edXMpoNXxeTsmPtV554tg7mA%26flowName%3DGeneralOAuthFlow%26as%3DS1343271142%253A1775469752722696%26client_id%3D692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com%26requestPath%3D%252Fsignin%252Foauth%252Fconsent%23&app_domain=https%3A%2F%2Frahulshettyacademy.com");
//        Cookie cookie = new Cookie("session", "AeP6CrTPQoEKcRQBJ");
//        driver.manage().addCookie(cookie);
//        driver.navigate().refresh();
//        driver.findElement(By.xpath("//input[@type=\"email\"]")).sendKeys("agarwalriya670@gmail.com");
//        driver.findElement(By.xpath("//span[text()='Next']")).click();
//        driver.findElement(By.xpath("//input[@type='password']")).sendKeys("October@421995");
//        driver.findElement(By.xpath("//span[text()='Next']")).click();
//        driver.findElement(By.xpath("//span[text()='Continue']")).click();
        String url = "https://rahulshettyacademy.com/getCourse.php?iss=https%3A%2F%2Faccounts.google.com&code=4%2F0Aci98E8krPagSEKv4juQXyv6pfT4ubSBHfip0Lb9t-F4OL2Sw2n7ZO04PuAacmgCl4YzsA&scope=email+https%3A%2F%2Fwww.googleapis.com%2Fauth%2Fuserinfo.email+openid&authuser=0&prompt=consent";
        urlsplit = url.split("code=")[1].split("&")[0];
        System.out.println(urlsplit);
    }

    @When("user calls getAccessToken with {string} http request")
    public void user_calls_get_access_token_with_http_request(String string) {
        Response response = given().urlEncodingEnabled(false).queryParams("code",urlsplit).
                queryParams("client_id","692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com").
                queryParams("client_secret","erZOWM9g3UtwNRj340YYaK_W").
                queryParams("redirect_uri","https://rahulshettyacademy.com/getCourse.php").
                queryParams("grant_type","authorization_code").
                when().post("https://www.googleapis.com/oauth2/v4/token").then().extract().response();
        access_token = getJsonPath(response,"access_token");
        System.out.println(access_token);
    }

    @When("user calls actual request")
    public void user_calls_actual_request() {
        response = given().queryParam("access_token",access_token)
                .when().get("https://rahulshettyacademy.com/getCourse.php").then().extract().response();
        System.out.println(response.asString());
    }
    @Then("user is authenticated")
    public void user_is_authenticated() {
        assertEquals(getJsonPath(response,"instructor"),"RahulShetty");
    }
}
