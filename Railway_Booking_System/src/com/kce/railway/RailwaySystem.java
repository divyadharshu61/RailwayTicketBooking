package com.kce.railway;

import java.time.LocalDate;
import java.util.*;

public class RailwaySystem {
    static List<User> users = new ArrayList<>();
    static List<TrainDetails> trains = new ArrayList<>();
    static List<Bookingdetails> bookings = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void register() {
        System.out.print("Username: ");
        String u = sc.next();
        System.out.print("Password: ");
        String p = sc.next();
        System.out.print("Role(Admin/Clerk/Passenger): ");
        String r = sc.next();

        users.add(new User(u,p,r));
        System.out.println("Registered Successfully!");
    }

    public static User login() {
        System.out.print("Username: ");
        String u = sc.next();
        System.out.print("Password: ");
        String p = sc.next();

        for(User user : users) {
            if(user.getUsername().equals(u)
                    && user.getPassword().equals(p))
                return user;
        }
        System.out.println("Invalid Login!");
        return null;
    }

    public static void addTrain() {
    	
    	    sc.nextLine(); // clear buffer

    	    System.out.print("Train No: ");
    	    int no = sc.nextInt();
    	    sc.nextLine(); // clear buffer

    	    System.out.print("Name: ");
    	    String name = sc.nextLine();

    	    System.out.print("Source: ");
    	    String src = sc.nextLine();

    	    System.out.print("Destination: ");
    	    String dest = sc.nextLine();

    	    System.out.print("Seats: ");
    	    int seats = sc.nextInt();

    	    System.out.print("Fare: ");
    	    double fare = sc.nextDouble();

    	    trains.add(new TrainDetails(no, name, src, dest, seats, fare));

    	    System.out.println("Train Added Successfully!");
    	}
   
    public static void updateTrain() {
        System.out.print("Enter Train No to Update: ");
        int no = sc.nextInt();

        for(TrainDetails t : trains) {
            if(t.getTrainNo() == no) {
                System.out.print("New Fare: ");
                t.setFare(sc.nextDouble());
                System.out.print("New Seats: ");
                t.setSeats(sc.nextInt());
                System.out.println("Updated Successfully!");
                return;
            }
        }
    }

    public static void deleteTrain() {
        System.out.print("Enter Train No to Delete: ");
        int no = sc.nextInt();
        trains.removeIf(t -> t.getTrainNo() == no);
        System.out.println("Deleted!");
    }

    public static void viewAllBookings() {
        bookings.forEach(Bookingdetails::display);
    }

    public static void filterByTrain() {
        System.out.print("Train No: ");
        int no = sc.nextInt();
        bookings.stream()
                .filter(b -> b.getTrain().getTrainNo()==no)
                .forEach(Bookingdetails::display);
    }

    public static void filterByPassenger() {
        System.out.print("Passenger Name: ");
        String name = sc.next();
        bookings.stream()
                .filter(b -> b.getPassenger().getName().equalsIgnoreCase(name))
                .forEach(Bookingdetails::display);
    }

    public static void filterByDate() {
        System.out.print("Date(YYYY-MM-DD): ");
        LocalDate date = LocalDate.parse(sc.next());
        bookings.stream()
                .filter(b -> b.getDate().equals(date))
                .forEach(Bookingdetails::display);
    }

    public static void dateRange() {
        System.out.print("From Date: ");
        LocalDate from = LocalDate.parse(sc.next());
        System.out.print("To Date: ");
        LocalDate to = LocalDate.parse(sc.next());

        bookings.stream()
                .filter(b -> !b.getDate().isBefore(from)
                        && !b.getDate().isAfter(to))
                .forEach(Bookingdetails::display);
    }

    public static void bookTicket() {

        System.out.print("Passenger Name: ");
        String name = sc.next();
        System.out.print("Age: ");
        int age = sc.nextInt();
        System.out.print("Gender: ");
        String gender = sc.next();

        System.out.print("Train No: ");
        int no = sc.nextInt();

        for(TrainDetails t : trains) {
            if(t.getTrainNo()==no && t.getSeats()>0) {
                System.out.print("Journey Date: ");
                LocalDate date = LocalDate.parse(sc.next());

                Passenger p = new Passenger(name,age,gender);
                Bookingdetails b =
                        new Bookingdetails(p,t,date);

                t.setSeats(t.getSeats()-1);
                bookings.add(b);

                System.out.println("Booked Successfully!");
                b.display();
                return;
            }
        }
        System.out.println("No seats available!");
    }

    public static void cancelBooking() {
        System.out.print("Enter PNR: ");
        String pnr = sc.next();
        bookings.removeIf(b -> b.getPnr().equals(pnr));
        System.out.println("Cancelled!");
    }

    public static void updateBooking() {
        System.out.print("Enter PNR: ");
        String pnr = sc.next();
        for(Bookingdetails b : bookings) {
            if(b.getPnr().equals(pnr)) {
                System.out.print("New Date: ");
                LocalDate d = LocalDate.parse(sc.next());
                bookings.remove(b);
                bookings.add(new Bookingdetails(
                        b.getPassenger(),
                        b.getTrain(),
                        d));
                System.out.println("Updated!");
                return;
            }
        }
    }

    public static void searchTrain() {
        System.out.print("Source: ");
        String src = sc.next();
        System.out.print("Destination: ");
        String dest = sc.next();

        trains.stream()
                .filter(t -> t.getSource().equalsIgnoreCase(src)
                        && t.getDestination().equalsIgnoreCase(dest))
                .forEach(TrainDetails::display);
    }

    public static void viewPersonalHistory(String name) {
        bookings.stream()
                .filter(b -> b.getPassenger().getName().equalsIgnoreCase(name))
                .forEach(Bookingdetails::display);
    }
}