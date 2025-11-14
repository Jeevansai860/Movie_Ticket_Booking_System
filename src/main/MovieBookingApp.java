package main;

import exceptions.*;
import models.*;
import services.*;

import java.util.Scanner;

public class MovieBookingApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MovieService movieService = new MovieService();
        PaymentService paymentService = new PaymentService();
        BookingService bookingService = new BookingService(movieService, paymentService);
        UserService userService = new UserService();

        movieService.addMovie(new Movie(1, "Inception", "Sci-Fi", 5, 5, 10.0));
        movieService.addMovie(new Movie(2, "Joker", "Drama", 5, 5, 8.0));

        User currentUser = null;

        while (true) {
            System.out.println("\n1. Register\n2. Login\n3. Exit");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("User ID: ");
                String id = sc.nextLine();
                System.out.print("Name: ");
                String name = sc.nextLine();
                System.out.print("Email: ");
                String email = sc.nextLine();
                userService.register(id, name, email);
            } else if (choice == 2) {
                System.out.print("Enter User ID: ");
                String id = sc.nextLine();
                currentUser = userService.login(id);
                if (currentUser == null) {
                    System.out.println("User not found!");
                    continue;
                }

                while (true) {
                    System.out.println("\n--- Welcome " + currentUser.getName() + " ---");
                    System.out.println("1. View Movies\n2. Book Ticket\n3. Cancel Booking\n4. Logout");
                    int opt = sc.nextInt();

                    if (opt == 1) {
                        movieService.displayAllMovies();
                    } else if (opt == 2) {
                        movieService.displayAllMovies();
                        System.out.print("Enter Movie ID: ");
                        int movieId = sc.nextInt();
                        Movie m = movieService.getMovieById(movieId);
                        if (m != null) {
                            m.displaySeats();
                            System.out.print("Row (1-5): ");
                            int row = sc.nextInt() - 1;
                            System.out.print("Column (1-5): ");
                            int col = sc.nextInt() - 1;
                            try {
                                bookingService.bookTicket(currentUser, movieId, row, col);
                            } catch (Exception e) {
                                System.out.println("Error: " + e.getMessage());
                            }
                        }
                    } else if (opt == 3) {
                        System.out.print("Enter Booking ID to cancel: ");
                        int bookingId = sc.nextInt();
                        bookingService.cancelBooking(bookingId, currentUser.getUserId());
                    } else {
                        break;
                    }
                }
            } else {
                break;
            }
        }

        sc.close();
        System.out.println("Thank you for using Movie Ticket Booking System.");
    }
}