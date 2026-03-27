import java.sql.Connection;
import java.sql.PreparedStatement;

public class CancelDAO {

    public void cancelTicket(int ticketId) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "DELETE FROM bookings WHERE ticket_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, ticketId);

            ps.executeUpdate();

            System.out.println("Ticket Cancelled");

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}