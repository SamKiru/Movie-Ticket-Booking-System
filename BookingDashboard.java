import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class BookingDashboard {

    public static void showDashboard() {

        JFrame frame = new JFrame("All Movie Bookings");

        String columns[] = {
                "Ticket ID",
                "Movie",
                "Venue",
                "Time",
                "Seat",
                "User",
                "Booking Time"
        };

        BookingDAO dao = new BookingDAO();

        Object[][] data = dao.getAllBookings();

        DefaultTableModel model = new DefaultTableModel(data, columns);

        JTable table = new JTable(model);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(20,20,750,300);

        // Ticket ID field
        JLabel idLabel = new JLabel("Ticket ID:");
        idLabel.setBounds(100,340,80,30);

        JTextField idField = new JTextField();
        idField.setBounds(170,340,100,30);

        // UPDATE BUTTON
        JButton updateBtn = new JButton("Update Booking");
        updateBtn.setBounds(300,340,150,30);

        updateBtn.addActionListener(e -> {

            if(idField.getText().isEmpty())
            {
                JOptionPane.showMessageDialog(frame,"Enter Ticket ID");
                return;
            }

            int ticketId = Integer.parseInt(idField.getText());

            openUpdateForm(ticketId);

        });

        // DELETE BUTTON
        JButton deleteBtn = new JButton("Cancel Booking");
        deleteBtn.setBounds(470,340,150,30);

        deleteBtn.addActionListener(e -> {

            int id = Integer.parseInt(idField.getText());

            dao.cancelBooking(id);

            JOptionPane.showMessageDialog(frame,"Booking Cancelled");

            frame.dispose();
            showDashboard();

        });

        frame.add(scroll);
        frame.add(idLabel);
        frame.add(idField);
        frame.add(updateBtn);
        frame.add(deleteBtn);

        frame.setSize(800,430);
        frame.setLayout(null);
        frame.setVisible(true);
    }

    // UPDATE FORM
    static void openUpdateForm(int ticketId){

        JFrame updateFrame = new JFrame("Update Booking");

        updateFrame.setSize(350,320);
        updateFrame.setLayout(null);

        // VENUES
        String venues[] = {
                "Orion Mall - PVR",
                "Forum Mall - PVR",
                "Garuda Mall - INOX",
                "Phoenix Marketcity - PVR",
                "UB City - PVR Director's Cut"
        };

        // TIMINGS
        String timings[] = {
                "10:00 AM",
                "1:30 PM",
                "4:30 PM",
                "7:30 PM",
                "10:30 PM"
        };

        JLabel venueLabel = new JLabel("Venue:");
        venueLabel.setBounds(40,40,80,30);

        JComboBox<String> venueBox = new JComboBox<>(venues);
        venueBox.setBounds(130,40,160,30);

        JLabel timeLabel = new JLabel("Time:");
        timeLabel.setBounds(40,80,80,30);

        JComboBox<String> timeBox = new JComboBox<>(timings);
        timeBox.setBounds(130,80,160,30);

        JLabel seatLabel = new JLabel("Seat:");
        seatLabel.setBounds(40,120,80,30);

        JTextField seatField = new JTextField();
        seatField.setBounds(130,120,160,30);

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(40,160,80,30);

        JTextField nameField = new JTextField();
        nameField.setBounds(130,160,160,30);

        JButton saveBtn = new JButton("Update");
        saveBtn.setBounds(120,210,100,35);

        BookingDAO dao = new BookingDAO();

        saveBtn.addActionListener(e -> {

            String venue = venueBox.getSelectedItem().toString();
            String time = timeBox.getSelectedItem().toString();
            String seat = seatField.getText();
            String name = nameField.getText();

            dao.updateBooking(ticketId,null,venue,time,seat,name);

            JOptionPane.showMessageDialog(updateFrame,"Booking Updated!");

            updateFrame.dispose();

        });

        updateFrame.add(venueLabel);
        updateFrame.add(venueBox);
        updateFrame.add(timeLabel);
        updateFrame.add(timeBox);
        updateFrame.add(seatLabel);
        updateFrame.add(seatField);
        updateFrame.add(nameLabel);
        updateFrame.add(nameField);
        updateFrame.add(saveBtn);

        updateFrame.setVisible(true);
    }
}