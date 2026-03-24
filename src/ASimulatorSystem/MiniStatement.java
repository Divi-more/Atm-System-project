package ASimulatorSystem;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;

public class MiniStatement extends JFrame implements ActionListener {

    JButton b1;
    JLabel l2, l3, l4;
    JTextArea statementArea;

    MiniStatement(String pin) {
        super("Mini Statement");
        getContentPane().setBackground(Color.WHITE);
        setSize(400, 600);
        setLocation(20, 20);
        setLayout(null);

        l2 = new JLabel("Indian Bank");
        l2.setFont(new Font("System", Font.BOLD, 18));
        l2.setBounds(140, 20, 200, 30);
        add(l2);

        l3 = new JLabel();
        l3.setBounds(20, 60, 360, 20);
        add(l3);

        // Statement display area
        statementArea = new JTextArea();
        statementArea.setEditable(false);
        statementArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(statementArea);
        scrollPane.setBounds(20, 100, 340, 300);
        add(scrollPane);

        l4 = new JLabel();
        l4.setBounds(20, 420, 300, 20);
        add(l4);

        b1 = new JButton("Exit");
        b1.setBounds(140, 470, 100, 30);
        b1.addActionListener(this);
        add(b1);

        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("SELECT * FROM login WHERE pin = '" + pin + "'");
            while (rs.next()) {
                l3.setText("Card Number: " + rs.getString("cardno").substring(0, 4) + "XXXXXXXX" + rs.getString("cardno").substring(12));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        try {
            int balance = 0;
            Conn c1 = new Conn();
            ResultSet rs = c1.s.executeQuery("SELECT * FROM bank WHERE pin = '" + pin + "'");
            StringBuilder sb = new StringBuilder();

            while (rs.next()) {
                String date = rs.getString("date");
                String type = rs.getString("type"); // Changed from "mode" to "type" based on your `bank` table schema
                String amount = rs.getString("amount");

                sb.append(date).append("    ").append(type).append("    Rs.").append(amount).append("\n");

                if (type.equalsIgnoreCase("Deposit")) {
                    balance += Double.parseDouble(amount);
                } else {
                    balance -= Double.parseDouble(amount);
                }
            }

            statementArea.setText(sb.toString());
            l4.setText("Total Balance: Rs. " + balance);

        } catch (Exception e) {
            e.printStackTrace();
        }

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        this.setVisible(false);
    }

    public static void main(String[] args) {
        new MiniStatement("").setVisible(true);
    }
}
