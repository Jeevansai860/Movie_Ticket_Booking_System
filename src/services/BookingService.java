package services;

import exceptions.InvalidMovieIDException;
import exceptions.SeatAlreadyBookedException;
import models.*;

import java.util.HashMap;

public class BookingService {
    private MovieService movieService;
    private PaymentService paymentService;
    private HashMap<Integer, Booking> bookings = new HashMap<>();

    public BookingService(MovieService movieService, PaymentService paymentService) {
        this.movieService = movieService;
        this.paymentService = paymentService;
    }

    public Booking bookTicket(User user, int movieId, int row, int col)
            throws InvalidMovieIDException, SeatAlreadyBookedException {

        Movie movie = movieService.getMovieById(movieId);
        if (movie == null) throw new InvalidMovieIDException("Movie ID " + movieId + " not found.");

        if (!movie.isSeatAvailable(row, col)) throw new SeatAlreadyBookedException("Seat already booked.");

        if (paymentService.processPayment(user.getUserId(), movie.getPrice())) {
            movie.bookSeat(row, col);
            Booking booking = new Booking(user, movie, row, col);
            bookings.put(booking.getBookingId(), booking);
            booking.confirmBooking();
            return booking;
        } else {
            System.out.println("Payment failed.");
            return null;
        }
    }

    public void cancelBooking(int bookingId, String userId) {
        Booking booking = bookings.get(bookingId);
        if (booking != null && !booking.getMovie().isSeatAvailable(booking.getRow(), booking.getCol())) {
            booking.getMovie().getSeatMatrix()[booking.getRow()][booking.getCol()] = false;
            booking.getMovie().displaySeats();
            paymentService.refund(userId, booking.getMovie().getPrice());
            bookings.remove(bookingId);
            System.out.println("Booking canceled successfully.");
        } else {
            System.out.println("Invalid or already canceled booking.");
        }
    }
}