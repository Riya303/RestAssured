package Resources;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import java.io.*;
import java.util.Properties;

public class Utils  {
    static RequestSpecification request;
    public RequestSpecification RequestSpecification() throws IOException {
        if(request==null) {
            PrintStream log = new PrintStream(new FileOutputStream("logging.txt"));
            request = new RequestSpecBuilder().setBaseUri(this.getGlobalValues("baseUrl"))
                    .addQueryParam("key", "qaclick123")
                    .addFilter(RequestLoggingFilter.logRequestTo(log))
                    .addFilter(ResponseLoggingFilter.logResponseTo(log))
                    .setContentType(ContentType.JSON).build();
            return request;
        }
        return request;
    }

    public ResponseSpecification ResponseSpecification(){
        ResponseSpecification response = new ResponseSpecBuilder()
                .expectStatusCode(200).expectContentType(ContentType.JSON).build();
        return response;
    }

    public String getGlobalValues(String key) throws IOException {
        Properties properties = new Properties();
        properties.load(new FileInputStream("src/test/java/Resources/global.properties"));
        return properties.getProperty(key);
    }

    public String getJsonPath(Response response, String key){
        JsonPath jsonPath = new JsonPath(response.asString());
        return jsonPath.get(key);
    }
}
