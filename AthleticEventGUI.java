import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class AthleticEventGUI {

    // Store all created events
    static ArrayList<AthleticEvent> events = new ArrayList<>();

    public static void main(String[] args) {

        JFrame frame = new JFrame("Athletic Event Input Form");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(7, 2));

        JLabel sportLabel = new JLabel("Sport:");
        JTextField sportField = new JTextField();

        JLabel dateLabel = new JLabel("Date (MM/DD/YY):");
        JTextField dateField = new JTextField();

        JLabel locationLabel = new JLabel("Location:");
        JTextField locationField = new JTextField();

        JLabel teamNameLabel = new JLabel("Team Name:");
        JTextField teamNameField = new JTextField();

        JButton submitButton = new JButton("Create Event");
        JButton calendarButton = new JButton("Show Calendar");
        JButton clearButton = new JButton("Clear Fields");

        panel.add(sportLabel);     panel.add(sportField);
        panel.add(dateLabel);      panel.add(dateField);
        panel.add(locationLabel);  panel.add(locationField);
        panel.add(teamNameLabel);  panel.add(teamNameField);
        panel.add(submitButton);
        panel.add(calendarButton);
        panel.add(clearButton);

        frame.add(panel);
        frame.setVisible(true);

        // Create Event Button
        submitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String sport = sportField.getText();
                String date = dateField.getText();
                String location = locationField.getText();
                String teamName = teamNameField.getText();

                AthleticEvent event = new AthleticEvent(sport, date, location, teamName);

                // Add to event list
                events.add(event);

                JOptionPane.showMessageDialog(frame,
                        "Event Created:\n" +
                        "Sport: " + event.getSport() +
                        "\nDate: " + event.getDate() +
                        "\nLocation: " + event.getLocation() +
                        "\nTeam Name: " + event.getTeamName());
            }
        });

        // Show Calendar Button
        calendarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showCalendar();
            }
        });

        //Clear button
        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                sportField.setText("");
                dateField.setText("");
                locationField.setText("");
                teamNameField.setText("");
            }
        });
    }

    // -------------------------
    //  CALENDAR DISPLAY METHOD
    // -------------------------
    public static void showCalendar() {
        JFrame calendarFrame = new JFrame("Event Calendar");
        calendarFrame.setSize(500, 500);

        JTextArea calendarArea = new JTextArea();
        calendarArea.setEditable(false);

        calendarArea.append("***=== Athletic Events Calendar ===***\n\n");

        if (events.isEmpty()) {
            calendarArea.append("No events created yet!");
        } else {

            // Group events by date
            for (AthleticEvent event : events) {
                calendarArea.append(event.getDate() + ":");
                calendarArea.append("   • " + event.getTeamName() +
                        "plays " + event.getSport() +
                        " at " + event.getLocation() + "\n\n");
                calendarArea.append("***================================***\n\n");
                        
            }
        }

        calendarFrame.add(new JScrollPane(calendarArea));
        calendarFrame.setVisible(true);
    }
}
