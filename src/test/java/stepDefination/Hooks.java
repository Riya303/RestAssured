package stepDefination;

import io.cucumber.java.Before;
import io.restassured.response.Response;

import java.io.IOException;

public class Hooks {
    StepDefination stepDefination = new StepDefination();

    @Before("@DeletePlace")
    public void beforeScenario() throws IOException {
        //write code to give place_id and should run when place_id is null
        if(StepDefination.place_id==null) {
            stepDefination.add_place_payload_with_and("Riya", "French", "501 california");
            stepDefination.user_calls_with_post_http_request("AddPlaceAPI", "Post");
            stepDefination.verify_place_id_created_maps_to_using("Riya", "getPlaceAPI");
        }
    }
}
