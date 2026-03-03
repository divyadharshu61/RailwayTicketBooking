package com.kce.railway;

public class Main {
    public static void main(String[] args) {

        while(true) {

            System.out.println("\n1.Register\n2.Login\n3.Exit");
            int ch = RailwaySystem.sc.nextInt();

            switch(ch) {

                case 1:
                    RailwaySystem.register();
                    break;

                case 2:
                    User user = RailwaySystem.login();
                    if(user == null) break;

                    if(user.getRole().equalsIgnoreCase("Admin")) {
                        RailwaySystem.addTrain();
                        RailwaySystem.updateTrain();
                        RailwaySystem.deleteTrain();
                        RailwaySystem.viewAllBookings();
                    }
                    else if(user.getRole().equalsIgnoreCase("Clerk")) {
                        RailwaySystem.bookTicket();
                        RailwaySystem.updateBooking();
                        RailwaySystem.cancelBooking();
                    }
                    else if(user.getRole().equalsIgnoreCase("Passenger")) {
                        RailwaySystem.searchTrain();
                        RailwaySystem.viewPersonalHistory(user.getUsername());
                    }
                    break;

                case 3:
                    System.exit(0);
            }
        }
    }
}