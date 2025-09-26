package java_class_andObject;

public class MovieTicket {
	String movieName;
    int seatNumber;
    double price;
    public MovieTicket(String name, int seat, double cost) {
        movieName = name;
        seatNumber = seat;
        price = cost;
    }

    void displayTicket() {
        System.out.println("Movie: " + movieName);
        System.out.println("Seat Number: " + seatNumber);
        System.out.println("Price: " + price);
    }

    public static void main(String[] args) {
        MovieTicket ticket = new MovieTicket("Avengers", 12, 250.00);
        ticket.displayTicket();
    }
}
