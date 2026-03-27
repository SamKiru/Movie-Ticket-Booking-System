public class Ticket {

    private int ticketId;
    private String movieName;
    private int seatNumber;
    private String userName;

    public Ticket(int ticketId, String movieName, int seatNumber, String userName) {
        this.ticketId = ticketId;
        this.movieName = movieName;
        this.seatNumber = seatNumber;
        this.userName = userName;
    }

    public int getTicketId() {
        return ticketId;
    }

    public String getMovieName() {
        return movieName;
    }

    public int getSeatNumber() {
        return seatNumber;
    }

    public String getUserName() {
        return userName;
    }
}