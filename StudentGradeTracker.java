import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class StudentGradeTracker {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Student Grade Tracker");
        frame.setSize(500, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridLayout(8, 2, 10, 10));

        JTextField name = new JTextField();
        JTextField regNo = new JTextField();
        JTextField mark1 = new JTextField();
        JTextField mark2 = new JTextField();
        JTextField mark3 = new JTextField();

        frame.add(new JLabel("Student Name:"));
        frame.add(name);

        frame.add(new JLabel("Register Number:"));
        frame.add(regNo);

        frame.add(new JLabel("Subject 1 Marks:"));
        frame.add(mark1);

        frame.add(new JLabel("Subject 2 Marks:"));
        frame.add(mark2);

        frame.add(new JLabel("Subject 3 Marks:"));
        frame.add(mark3);

        JButton calculate = new JButton("Calculate Grade");
        frame.add(calculate);

        JLabel result = new JLabel("Result will appear here");
        frame.add(result);

        calculate.addActionListener(e -> {
            try {
                int m1 = Integer.parseInt(mark1.getText());
                int m2 = Integer.parseInt(mark2.getText());
                int m3 = Integer.parseInt(mark3.getText());

                if (m1 < 0 || m1 > 100 || m2 < 0 || m2 > 100 || m3 < 0 || m3 > 100) {
                    JOptionPane.showMessageDialog(frame, "Enter marks between 0 and 100");
                    return;
                }

                int total = m1 + m2 + m3;
                double average = total / 3.0;

                String grade = average >= 90 ? "A" :
                               average >= 75 ? "B" :
                               average >= 60 ? "C" :
                               average >= 40 ? "D" : "Fail";

                result.setText("Total: " + total + " | Grade: " + grade);

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Please enter valid marks!");
            }
        });

        frame.setVisible(true);
    }
}