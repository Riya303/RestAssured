package Resources;

import pojo.AddPlace;
import pojo.Location;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class TestDataBuild {

    public AddPlace addPlacePayload(String name, String language, String address){
        AddPlace addPlace = new AddPlace();
        addPlace.setAccuracy(1);
        addPlace.setAddress(address);
        addPlace.setPhone_number("880876");
        addPlace.setName(name);
        addPlace.setWebsite("www.place.com");
        addPlace.setLanguage(language);
        List<String> types = new ArrayList<>();
        types.add("typ1");
        types.add("typ2");
        addPlace.setTypes(types);
        Location location = new Location();
        location.setLat(-33.0234);
        location.setLng(33.0234);
        addPlace.setLocation(location);
        return addPlace;
    }

    public String delete_place_payload(String placeid) throws IOException {
        return "{\n    \"place_id\":\""+placeid+"\"\n}";
    }
}
