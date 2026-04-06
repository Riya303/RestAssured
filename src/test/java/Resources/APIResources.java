package Resources;

public enum APIResources {

    AddPlaceAPI("/maps/api/place/add/json"),
    getPlaceAPI("maps/api/place/get/json"),
    deletePlaceAPI("maps/api/place/delete/json");
    private String apirequest;
    APIResources(String apirequest){
        this.apirequest = apirequest;
    }

    public String getResource(){
        return apirequest;
    }
}
