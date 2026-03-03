package com.kce.railway;

import java.time.LocalDate;
import java.util.UUID;

public class Bookingdetails {

    private String pnr;
    private Passenger passenger;
    private TrainDetails train;
    private LocalDate date;

    public Bookingdetails(Passenger passenger,
                          TrainDetails train,
                          LocalDate date) {
        this.pnr = UUID.randomUUID().toString().substring(0,8);
        this.passenger = passenger;
        this.train = train;
        this.date = date;
    }

    public String getPnr() { return pnr; }
    public Passenger getPassenger() { return passenger; }
    public TrainDetails getTrain() { return train; }
    public LocalDate getDate() { return date; }

    public void display() {
        System.out.println("PNR: " + pnr + " | Passenger: " + passenger.getName() +
                " | Train: " + train.getName() +
                " | Date: " + date);
    }
}