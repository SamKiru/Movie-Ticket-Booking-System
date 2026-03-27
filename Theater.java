public class Theater {

    private String theaterName;
    private int totalSeats;

    public Theater(String theaterName, int totalSeats) {
        this.theaterName = theaterName;
        this.totalSeats = totalSeats;
    }

    public String getTheaterName() {
        return theaterName;
    }

    public int getTotalSeats() {
        return totalSeats;
    }
}