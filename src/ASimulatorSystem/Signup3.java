package ASimulatorSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.sql.*;

public class Signup3 extends JFrame implements ActionListener {
    JRadioButton r1, r2, r3, r4;
    JCheckBox c1, c2, c3, c4, c5, c6, c7;
    JButton submit, cancel;
    String formno;

    JComboBox<String> questionBox;
    JTextField answerField;

    Signup3(String formno) {
        this.formno = formno;
        setTitle("NEW ACCOUNT APPLICATION FORM - PAGE 3");

        setLayout(null);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("ASimulatorSystem/icons/logo.jpg"));
        Image i2 = i1.getImage().getScaledInstance(90, 90, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel l14 = new JLabel(i3);
        l14.setBounds(30, 20, 90, 90);
        add(l14);

        JLabel l1 = new JLabel("Page 3: Account Details");
        l1.setFont(new Font("Raleway", Font.BOLD, 28));
        l1.setBounds(150, 40, 400, 40);
        add(l1);

        JLabel l2 = new JLabel("Account Type:");
        l2.setFont(new Font("Raleway", Font.BOLD, 22));
        l2.setBounds(60, 120, 200, 30);
        add(l2);

        r1 = new JRadioButton("Saving Account");
        r1.setFont(new Font("Raleway", Font.PLAIN, 18));
        r1.setBounds(60, 160, 200, 30);
        add(r1);

        r2 = new JRadioButton("Fixed Deposit");
        r2.setFont(new Font("Raleway", Font.PLAIN, 18));
        r2.setBounds(300, 160, 200, 30);
        add(r2);

        r3 = new JRadioButton("Current Account");
        r3.setFont(new Font("Raleway", Font.PLAIN, 18));
        r3.setBounds(60, 200, 200, 30);
        add(r3);

        r4 = new JRadioButton("Recurring Deposit");
        r4.setFont(new Font("Raleway", Font.PLAIN, 18));
        r4.setBounds(300, 200, 200, 30);
        add(r4);

        ButtonGroup groupaccount = new ButtonGroup();
        groupaccount.add(r1);
        groupaccount.add(r2);
        groupaccount.add(r3);
        groupaccount.add(r4);

        JLabel l3 = new JLabel("Card Number:");
        l3.setFont(new Font("Raleway", Font.BOLD, 22));
        l3.setBounds(60, 250, 200, 30);
        add(l3);

        JLabel l4 = new JLabel("XXXX-XXXX-XXXX-4184");
        l4.setFont(new Font("Raleway", Font.PLAIN, 22));
        l4.setBounds(300, 250, 250, 30);
        add(l4);

        JLabel l5 = new JLabel("(Your 16-digit Card Number)");
        l5.setFont(new Font("Raleway", Font.PLAIN, 14));
        l5.setBounds(60, 280, 200, 20);
        add(l5);

        JLabel l6 = new JLabel("PIN:");
        l6.setFont(new Font("Raleway", Font.BOLD, 22));
        l6.setBounds(60, 320, 200, 30);
        add(l6);

        JLabel l7 = new JLabel("XXXX");
        l7.setFont(new Font("Raleway", Font.PLAIN, 22));
        l7.setBounds(300, 320, 100, 30);
        add(l7);

        JLabel l8 = new JLabel("(Your 4-digit password)");
        l8.setFont(new Font("Raleway", Font.PLAIN, 14));
        l8.setBounds(60, 350, 200, 20);
        add(l8);

        JLabel l9 = new JLabel("Services Required:");
        l9.setFont(new Font("Raleway", Font.BOLD, 22));
        l9.setBounds(60, 390, 250, 30);
        add(l9);

        c1 = new JCheckBox("ATM Card");
        c1.setFont(new Font("Raleway", Font.PLAIN, 18));
        c1.setBounds(60, 430, 150, 30);
        add(c1);

        c2 = new JCheckBox("Internet Banking");
        c2.setFont(new Font("Raleway", Font.PLAIN, 18));
        c2.setBounds(250, 430, 200, 30);
        add(c2);

        c3 = new JCheckBox("Mobile Banking");
        c3.setFont(new Font("Raleway", Font.PLAIN, 18));
        c3.setBounds(60, 470, 200, 30);
        add(c3);

        c4 = new JCheckBox("EMAIL Alerts");
        c4.setFont(new Font("Raleway", Font.PLAIN, 18));
        c4.setBounds(250, 470, 200, 30);
        add(c4);

        c5 = new JCheckBox("Cheque Book");
        c5.setFont(new Font("Raleway", Font.PLAIN, 18));
        c5.setBounds(60, 510, 200, 30);
        add(c5);

        c6 = new JCheckBox("E-Statement");
        c6.setFont(new Font("Raleway", Font.PLAIN, 18));
        c6.setBounds(250, 510, 200, 30);
        add(c6);

        c7 = new JCheckBox("I hereby declare that the above entered details are correct to the best of my knowledge.");
        c7.setFont(new Font("Raleway", Font.PLAIN, 14));
        c7.setBounds(60, 550, 600, 30);
        add(c7);

        // Security Question Section
        JLabel questionLabel = new JLabel("Security Question:");
        questionLabel.setFont(new Font("Raleway", Font.BOLD, 20));
        questionLabel.setBounds(60, 600, 200, 30);
        add(questionLabel);

        String[] questions = {
            "What is your mother's maiden name?",
            "What was your first pet's name?",
            "What is your favorite color?",
            "What is your birthplace?"
        };
        questionBox = new JComboBox<>(questions);
        questionBox.setFont(new Font("Arial", Font.PLAIN, 18));
        questionBox.setBounds(300, 600, 350, 30);
        add(questionBox);

        JLabel answerLabel = new JLabel("Answer:");
        answerLabel.setFont(new Font("Raleway", Font.BOLD, 20));
        answerLabel.setBounds(60, 640, 100, 30);
        add(answerLabel);

        answerField = new JTextField();
        answerField.setFont(new Font("Arial", Font.PLAIN, 18));
        answerField.setBounds(300, 640, 350, 30);
        add(answerField);

        submit = new JButton("Submit");
        cancel = new JButton("Cancel");

        submit.addActionListener(this);
        submit.setFont(new Font("Raleway", Font.BOLD, 18));
        submit.setBackground(Color.BLACK);
        submit.setForeground(Color.WHITE);
        submit.setBounds(250, 690, 120, 35);
        add(submit);

        cancel.addActionListener(this);
        cancel.setFont(new Font("Raleway", Font.BOLD, 18));
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.setBounds(400, 690, 120, 35);
        add(cancel);

        getContentPane().setBackground(Color.WHITE);

        setSize(830, 765); // Updated size
        setLocation(250, 50); // Updated location
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
    try {
        if (ae.getSource() == submit) {
            String atype = null;
            if (r1.isSelected()) atype = "Saving Account";
            else if (r2.isSelected()) atype = "Fixed Deposit";
            else if (r3.isSelected()) atype = "Current Account";
            else if (r4.isSelected()) atype = "Recurring Deposit";

            Random ran = new Random();
            String prefix = String.format("%3d",ran.nextInt(900)+100);
            String suffix = String.format("%05d", ran.nextInt(100000));
            String cardno = prefix  + suffix; // Ensures 16-digit card number starting with 4
            String pin = String.format("%04d", ran.nextInt(9000) + 1000);


            String facility = "";
            if (c1.isSelected()) facility += " ATM Card";
            if (c2.isSelected()) facility += " Internet Banking";
            if (c3.isSelected()) facility += " Mobile Banking";
            if (c4.isSelected()) facility += " EMAIL Alerts";
            if (c5.isSelected()) facility += " Cheque Book";
            if (c6.isSelected()) facility += " E-Statement";

            if (!c7.isSelected()) {
                JOptionPane.showMessageDialog(null, "Please confirm declaration before submitting.");
                return;
            }

            String question = (String) questionBox.getSelectedItem();
            String answer = answerField.getText();

            if (answer.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please provide an answer to the security question.");
                return;
            }

            Conn c1 = new Conn(); // your database connection class

            // Use PreparedStatements for safe SQL queries
            String q1 = "INSERT INTO signup3 (formno, account_type, cardno, pin, facility) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps1 = c1.c.prepareStatement(q1);
            ps1.setString(1, formno);
            ps1.setString(2, atype);
            ps1.setString(3, cardno);
            ps1.setString(4, pin);
            ps1.setString(5, facility);
            ps1.executeUpdate();

            String q2 = "INSERT INTO login (cardno, pin, formno) VALUES (?, ?, ?)";
            PreparedStatement ps2 = c1.c.prepareStatement(q2);
            ps2.setString(1, cardno);
            ps2.setString(2, pin);
            ps2.setString(3, formno);
            ps2.executeUpdate();

            String q3 = "INSERT INTO security_questions (cardno, question, answer) VALUES (?, ?, ?)";
            PreparedStatement ps3 = c1.c.prepareStatement(q3);
            ps3.setString(1, cardno);
            ps3.setString(2, question);
            ps3.setString(3, answer);
            ps3.executeUpdate();

            JOptionPane.showMessageDialog(null, "Card Number: " + cardno + "\nPIN: " + pin);

            setVisible(false);
            new Deposit(pin).setVisible(true);

        } else if (ae.getSource() == cancel) {
            setVisible(false);
            new Login().setVisible(true);
        }
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
        e.printStackTrace();
    }
}

   

    public static void main(String[] args) {
        new Signup3("").setVisible(true);
    }
}