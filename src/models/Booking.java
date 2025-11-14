package models;

public class Booking {
    private static int counter = 1000;
    private final int bookingId;
    private User user;
    private Movie movie;
    private int row;
    private int col;

    public Booking(User user, Movie movie, int row, int col) {
        this.bookingId = counter++;
        this.user = user;
        this.movie = movie;
        this.row = row;
        this.col = col;
    }

    public int getBookingId() { return bookingId; }
    public Movie getMovie() { return movie; }
    public int getRow() { return row; }
    public int getCol() { return col; }

    public void confirmBooking() {
        System.out.println("Booking confirmed! Booking ID: " + bookingId +
                " | Movie: " + movie.getName() +
                " | Seat: (" + (row+1) + "," + (col+1) + ")");
    }
}