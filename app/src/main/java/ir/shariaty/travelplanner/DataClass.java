package ir.shariaty.travelplanner;

public class DataClass {

    public String origin;
    public String destination;
    public String tripStartDate;
    public String tripEndDate;
    public String moveTime;
    public String transportation;
    public String tripReason;
    public String placeToStayAddress;
    public String key;


    public String getKey() {
        return key;
    }
    public void setKey(String key) {
        this.key = key;
    }

    public DataClass(String origin, String destination, String startDatePicker, String endDatePicker, String moveTime, String transportation, String tripReson, String placeToStayAddress) {
        this.origin = origin;
        this.destination = destination;
        this.tripStartDate = startDatePicker;
        this.tripEndDate = endDatePicker;
        this.moveTime = moveTime;
        this.transportation = transportation;
        this.tripReason = tripReson;
        this.placeToStayAddress = placeToStayAddress;
    }

    public DataClass(){

    }

    public String getOrigin() {
        return origin;
    }

    public String getDestination() {
        return destination;
    }

    public String getTripStartDate() {
        return tripStartDate;
    }

    public String getTripEndDate() {
        return tripEndDate;
    }

    public String getMoveTime() {
        return moveTime;
    }

    public String getTransportation() {
        return transportation;
    }

    public String getTripReason() {
        return tripReason;
    }

    public String getPlaceToStayAddress() {
        return placeToStayAddress;
    }
}
