package ASimulatorSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class ForgotPin extends JFrame implements ActionListener {
    JTextField cardField, answerField;
    JLabel questionLabel;
    JButton submitBtn;

    ForgotPin() {
        setTitle("Forgot PIN");
        setLayout(null);

        JLabel cardLabel = new JLabel("Enter Card No:");
        cardLabel.setBounds(50, 50, 120, 30);
        add(cardLabel);

        cardField = new JTextField();
        cardField.setBounds(180, 50, 150, 30);
        add(cardField);

        questionLabel = new JLabel("Security Question:");
        questionLabel.setBounds(50, 100, 300, 30);
        add(questionLabel);

        answerField = new JTextField();
        answerField.setBounds(180, 140, 150, 30);
        add(answerField);

        submitBtn = new JButton("Submit");
        submitBtn.setBounds(180, 190, 100, 30);
        add(submitBtn);

        submitBtn.addActionListener(this);

        setSize(400, 300);
        setLocation(600, 300);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        String cardno = cardField.getText();
        String answer = answerField.getText();
        try {
            Conn c = new Conn();
            String q = "SELECT question, answer FROM security_questions WHERE cardno='" + cardno + "'";
            ResultSet rs = c.s.executeQuery(q);
            if (rs.next()) {
                String correctAnswer = rs.getString("answer");
                String question = rs.getString("question");
                questionLabel.setText("Security Question: " + question);
                if (answer.equalsIgnoreCase(correctAnswer)) {
                    String newPin = JOptionPane.showInputDialog("Enter new PIN:");
                    if (newPin != null && !newPin.isEmpty()) {
                        String updatePin = "UPDATE login SET pin='" + newPin + "' WHERE cardno='" + cardno + "'";
                        c.s.executeUpdate(updatePin);
                        JOptionPane.showMessageDialog(null, "PIN updated successfully!");
                        setVisible(false);
                        new Login().setVisible(true);
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Incorrect answer.");
                }
            } else {
                JOptionPane.showMessageDialog(null, "Card number not found.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}