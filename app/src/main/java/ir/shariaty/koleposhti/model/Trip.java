package ir.shariaty.koleposhti.model;

import java.io.Serializable;

public class Trip implements Serializable {
    private String origin;
    private String destination;
    private String startDate;
    private String endDate;
    private int people;

    public Trip() {}

    public Trip(String origin, String destination, String startDate, String endDate, int people) {
        this.origin = origin;
        this.destination = destination;
        this.startDate = startDate;
        this.endDate = endDate;
        this.people = people;
    }

    public String getOrigin() { return origin; }
    public String getDestination() { return destination; }
    public String getStartDate() { return startDate; }
    public String getEndDate() { return endDate; }
    public int getPeople() { return people; }

    public void setOrigin(String origin) { this.origin = origin; }
    public void setDestination(String destination) { this.destination = destination; }
    public void setStartDate(String startDate) { this.startDate = startDate; }
    public void setEndDate(String endDate) { this.endDate = endDate; }
    public void setPeople(int people) { this.people = people; }
}
