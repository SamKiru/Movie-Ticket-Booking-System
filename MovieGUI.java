import javax.swing.*;
import java.awt.*;
import java.util.*;

public class MovieGUI {

    static java.util.List<String> selectedSeats = new ArrayList<>();
    static Map<String, JButton> seatButtons = new HashMap<>();

    public static void main(String[] args) {

        JFrame frame = new JFrame("Movie Ticket Booking");
        frame.setSize(550,600);
        frame.setLayout(null);

        // MOVIES
        String movies[] = {
                "Avengers Endgame",
                "Spiderman No Way Home",
                "Batman",
                "Interstellar",
                "Inception",
                "Joker"
        };

        // VENUES
        String venues[] = {
                "Orion Mall - PVR",
                "Forum Mall - PVR",
                "Garuda Mall - INOX",
                "Phoenix Marketcity - PVR",
                "UB City - PVR Director's Cut"
        };

        // SHOW TIMES
        String timings[] = {
                "10:00 AM",
                "1:30 PM",
                "4:30 PM",
                "7:30 PM",
                "10:30 PM"
        };

        // MOVIE
        JLabel movieLabel = new JLabel("Select Movie:");
        movieLabel.setBounds(30,30,120,30);

        JComboBox<String> movieBox = new JComboBox<>(movies);
        movieBox.setBounds(150,30,200,30);

        // VENUE
        JLabel venueLabel = new JLabel("Select Venue:");
        venueLabel.setBounds(30,70,120,30);

        JComboBox<String> venueBox = new JComboBox<>(venues);
        venueBox.setBounds(150,70,200,30);

        // TIME
        JLabel timeLabel = new JLabel("Show Time:");
        timeLabel.setBounds(30,110,120,30);

        JComboBox<String> timeBox = new JComboBox<>(timings);
        timeBox.setBounds(150,110,200,30);

        // USER NAME
        JLabel userLabel = new JLabel("Your Name:");
        userLabel.setBounds(30,150,120,30);

        JTextField userField = new JTextField();
        userField.setBounds(150,150,200,30);

        // SCREEN
        JLabel screen = new JLabel("SCREEN", JLabel.CENTER);
        screen.setBounds(150,190,200,30);
        screen.setFont(new Font("Arial",Font.BOLD,16));

        // SEAT PANEL
        JPanel seatPanel = new JPanel();
        seatPanel.setBounds(100,230,320,200);
        seatPanel.setLayout(new GridLayout(5,5,10,10));

        char row='A';

        for(int i=0;i<5;i++)
        {
            for(int j=1;j<=5;j++)
            {
                String seat = row + String.valueOf(j);

                JButton seatBtn = new JButton(seat);
                seatBtn.setBackground(Color.GREEN);

                seatButtons.put(seat, seatBtn);

                seatBtn.addActionListener(e -> {

                    if(selectedSeats.contains(seat))
                    {
                        selectedSeats.remove(seat);
                        seatBtn.setBackground(Color.GREEN);
                    }
                    else
                    {
                        selectedSeats.add(seat);
                        seatBtn.setBackground(Color.YELLOW);
                    }

                    System.out.println("Selected Seats: "+selectedSeats);
                });

                seatPanel.add(seatBtn);
            }

            row++;
        }

        // BOOK BUTTON
        JButton bookButton = new JButton("Book Ticket");
        bookButton.setBounds(110,460,150,40);

        // VIEW BOOKINGS BUTTON
        JButton viewButton = new JButton("View Bookings");
        viewButton.setBounds(280,460,150,40);

        // ADD COMPONENTS
        frame.add(movieLabel);
        frame.add(movieBox);
        frame.add(venueLabel);
        frame.add(venueBox);
        frame.add(timeLabel);
        frame.add(timeBox);
        frame.add(userLabel);
        frame.add(userField);
        frame.add(screen);
        frame.add(seatPanel);
        frame.add(bookButton);
        frame.add(viewButton);

        frame.setVisible(true);

        // RESET WHEN SELECTION CHANGES
        movieBox.addActionListener(e -> resetSeats(movieBox, venueBox, timeBox));
        venueBox.addActionListener(e -> resetSeats(movieBox, venueBox, timeBox));
        timeBox.addActionListener(e -> resetSeats(movieBox, venueBox, timeBox));

        // VIEW BOOKINGS
        viewButton.addActionListener(e -> {

            BookingDashboard.showDashboard();

        });

        // BOOK TICKET
        bookButton.addActionListener(e -> {

            String user = userField.getText().trim();

            if(user.isEmpty())
            {
                JOptionPane.showMessageDialog(frame,
                "Please enter your name before booking!",
                "Name Required",
                JOptionPane.WARNING_MESSAGE);
                return;
            }

            if(selectedSeats.isEmpty())
            {
                JOptionPane.showMessageDialog(frame,
                "Please select at least one seat!",
                "Seat Required",
                JOptionPane.WARNING_MESSAGE);
                return;
            }

            String movie = movieBox.getSelectedItem().toString();
            String venue = venueBox.getSelectedItem().toString();
            String time = timeBox.getSelectedItem().toString();

            BookingDAO dao = new BookingDAO();

            for(String seat : selectedSeats)
            {
                dao.bookTicket(movie, venue, time, seat, user);
            }

            JOptionPane.showMessageDialog(frame,
                    "Movie: "+movie+
                    "\nVenue: "+venue+
                    "\nTime: "+time+
                    "\nSeats: "+selectedSeats+
                    "\nBooked Successfully!");

            userField.setText("");

            resetSeats(movieBox, venueBox, timeBox);
        });
    }

    // RESET SEATS AND LOAD BOOKED SEATS
    static void resetSeats(JComboBox<String> movieBox,
                           JComboBox<String> venueBox,
                           JComboBox<String> timeBox)
    {
        selectedSeats.clear();

        for(JButton btn : seatButtons.values())
        {
            btn.setBackground(Color.GREEN);
            btn.setEnabled(true);
        }

        String movie = movieBox.getSelectedItem().toString();
        String venue = venueBox.getSelectedItem().toString();
        String time = timeBox.getSelectedItem().toString();

        BookingDAO dao = new BookingDAO();

        java.util.List<String> bookedSeats = dao.getBookedSeats(movie, venue, time);

        for(String seat : bookedSeats)
        {
            JButton btn = seatButtons.get(seat);

            if(btn != null)
            {
                btn.setBackground(Color.RED);
                btn.setEnabled(false);
            }
        }
    }
}