import java.sql.*;
import java.util.*;

public class BookingDAO {

    // BOOK TICKET
    public void bookTicket(String movie, String venue, String time,
                           String seatLabel, String user) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO bookings(movie_name, venue, show_time, seat_label, user_name) VALUES(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, movie);
            ps.setString(2, venue);
            ps.setString(3, time);
            ps.setString(4, seatLabel);
            ps.setString(5, user);

            ps.executeUpdate();

        } catch(Exception e){
            e.printStackTrace();
        }
    }

    // GET BOOKED SEATS (for seat coloring)
    public List<String> getBookedSeats(String movie, String venue, String time)
    {
        List<String> seats = new ArrayList<>();

        try{

            Connection con = DBConnection.getConnection();

            String sql = "SELECT seat_label FROM bookings WHERE movie_name=? AND venue=? AND show_time=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, movie);
            ps.setString(2, venue);
            ps.setString(3, time);

            ResultSet rs = ps.executeQuery();

            while(rs.next())
            {
                seats.add(rs.getString("seat_label"));
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        return seats;
    }

    // GET ALL BOOKINGS (FOR JTable)
    public Object[][] getAllBookings() {

        Object[][] data = null;

        try {

            Connection con = DBConnection.getConnection();

            String countQuery = "SELECT COUNT(*) FROM bookings";
            Statement st1 = con.createStatement();
            ResultSet rs1 = st1.executeQuery(countQuery);

            rs1.next();
            int rows = rs1.getInt(1);

            data = new Object[rows][7];

            String sql = "SELECT * FROM bookings";

            Statement st2 = con.createStatement();
            ResultSet rs2 = st2.executeQuery(sql);

            int i = 0;

            while(rs2.next()) {

                data[i][0] = rs2.getInt("ticket_id");
                data[i][1] = rs2.getString("movie_name");
                data[i][2] = rs2.getString("venue");
                data[i][3] = rs2.getString("show_time");
                data[i][4] = rs2.getString("seat_label");
                data[i][5] = rs2.getString("user_name");
                data[i][6] = rs2.getTimestamp("booking_time");

                i++;

            }

        } catch(Exception e){
            e.printStackTrace();
        }

        return data;
    }

    // DELETE BOOKING
    public void cancelBooking(int ticketId){

        try{

            Connection con = DBConnection.getConnection();

            String sql = "DELETE FROM bookings WHERE ticket_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1,ticketId);

            ps.executeUpdate();

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    // UPDATE BOOKING
public void updateBooking(int ticketId, String movie, String venue,
                          String time, String seat, String user)
{
    try{

        Connection con = DBConnection.getConnection();

        String sql = "UPDATE bookings SET venue=?, show_time=?, seat_label=?, user_name=? WHERE ticket_id=?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, venue);
        ps.setString(2, time);
        ps.setString(3, seat);
        ps.setString(4, user);
        ps.setInt(5, ticketId);

        ps.executeUpdate();

    }catch(Exception e){
        e.printStackTrace();
    }
}
}