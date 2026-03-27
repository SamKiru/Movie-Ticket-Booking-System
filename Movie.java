public class Movie {

    private int movieId;
    private String movieName;
    private String showTime;

    public Movie(int movieId, String movieName, String showTime) {
        this.movieId = movieId;
        this.movieName = movieName;
        this.showTime = showTime;
    }

    public int getMovieId() {
        return movieId;
    }

    public String getMovieName() {
        return movieName;
    }

    public String getShowTime() {
        return showTime;
    }
}