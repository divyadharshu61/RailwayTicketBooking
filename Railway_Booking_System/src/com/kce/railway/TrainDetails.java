package com.kce.railway;

public class TrainDetails {
    private int trainNo;
    private String name;
    private String source;
    private String destination;
    private int seats;
    private double fare;

    public TrainDetails(int trainNo, String name, String source,
                        String destination, int seats, double fare) {
        this.trainNo = trainNo;
        this.name = name;
        this.source = source;
        this.destination = destination;
        this.seats = seats;
        this.fare = fare;
    }

    public int getTrainNo() { return trainNo; }
    public String getName() { return name; }
    public String getSource() { return source; }
    public String getDestination() { return destination; }
    public int getSeats() { return seats; }
    public double getFare() { return fare; }

    public void setSeats(int seats) { this.seats = seats; }
    public void setFare(double fare) { this.fare = fare; }

    public void display() {
        System.out.println(trainNo + " | " + name + " | " +
                source + " -> " + destination +
                " | Seats: " + seats + " | Fare: " + fare);
    }
}