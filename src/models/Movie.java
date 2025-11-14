package models;

public class Movie {
    private int id;
    private String name;
    private String genre;
    private boolean[][] seatMatrix;
    private double price;

    public Movie(int id, String name, String genre, int rows, int cols, double price) {
        this.id = id;
        this.name = name;
        this.genre = genre;
        this.seatMatrix = new boolean[rows][cols];
        this.price = price;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getGenre() { return genre; }
    public boolean[][] getSeatMatrix() { return seatMatrix; }
    public double getPrice() { return price; }

    public boolean isSeatAvailable(int row, int col) {
        return !seatMatrix[row][col];
    }

    public void bookSeat(int row, int col) {
        seatMatrix[row][col] = true;
    }

    public void displaySeats() {
        System.out.println("Seat Matrix:");
        for (int i = 0; i < seatMatrix.length; i++) {
            for (int j = 0; j < seatMatrix[i].length; j++) {
                System.out.print(seatMatrix[i][j] ? "X " : "O ");
            }
            System.out.println();
        }
    }

    public void displayAvailableSeats() {
        System.out.println("Available Seats:");
        for (int i = 0; i < seatMatrix.length; i++) {
            for (int j = 0; j < seatMatrix[i].length; j++) {
                if (!seatMatrix[i][j]) {
                    System.out.print("(" + (i + 1) + "," + (j + 1) + ") ");
                }
            }
        }
        System.out.println();
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Name: " + name + " | Genre: " + genre + " | Price: $" + price;
    }
}