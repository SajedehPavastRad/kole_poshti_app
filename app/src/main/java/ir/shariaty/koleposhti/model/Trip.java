package ir.shariaty.koleposhti.model;

public class Trip {
    private String destination;
    private String startDate;
    private String endDate;
    private int people;

    public Trip() {}

    public Trip(String destination, String startDate, String endDate, int people) {
        this.destination = destination;
        this.startDate = startDate;
        this.endDate = endDate;
        this.people = people;
    }

    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }

    public String getStartDate() { return startDate; }
    public void setStartDate(String startDate) { this.startDate = startDate; }

    public String getEndDate() { return endDate; }
    public void setEndDate(String endDate) { this.endDate = endDate; }

    public int getPeople() { return people; }
    public void setPeople(int people) { this.people = people; }
}
