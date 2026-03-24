package ASimulatorSystem;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;
import java.util.Date;
import java.text.SimpleDateFormat;

public class FastCash extends JFrame implements ActionListener {

    JLabel l1;
    JButton b1, b2, b3, b4, b5, b6, b7;
    String cardNumber;

    FastCash(String cardNumber) {
        this.cardNumber = cardNumber;

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("ASimulatorSystem/icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1000, 1180, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel l3 = new JLabel(i3);
        l3.setBounds(0, 0, 960, 1080);
        add(l3);

        l1 = new JLabel("SELECT WITHDRAWAL AMOUNT");
        l1.setForeground(Color.WHITE);
        l1.setFont(new Font("System", Font.BOLD, 16));
        l1.setBounds(235, 400, 700, 35);
        l3.add(l1);

        b1 = new JButton("Rs 100");
        b2 = new JButton("Rs 500");
        b3 = new JButton("Rs 1000");
        b4 = new JButton("Rs 2000");
        b5 = new JButton("Rs 5000");
        b6 = new JButton("Rs 10000");
        b7 = new JButton("BACK");

        b1.setBounds(170, 499, 150, 35);
        b2.setBounds(390, 499, 150, 35);
        b3.setBounds(170, 543, 150, 35);
        b4.setBounds(390, 543, 150, 35);
        b5.setBounds(170, 588, 150, 35);
        b6.setBounds(390, 588, 150, 35);
        b7.setBounds(390, 633, 150, 35);

        l3.add(b1); l3.add(b2); l3.add(b3);
        l3.add(b4); l3.add(b5); l3.add(b6); l3.add(b7);

        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);
        b5.addActionListener(this);
        b6.addActionListener(this);
        b7.addActionListener(this);

        setLayout(null);
        setSize(960, 1080);
        setLocation(500, 0);
        setUndecorated(true);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        try {
            Conn c = new Conn();

            String amount = ((JButton) ae.getSource()).getText().substring(3).trim();

            String pin = this.cardNumber;
            // 1. Get current balance
            ResultSet rs = c.s.executeQuery("SELECT * FROM bank WHERE pin = '" + pin + "'");
            int balance = 0;
            while (rs.next()) {
                String type = rs.getString("type");
                double amt = Double.parseDouble(rs.getString("amount"));
                if (type.equals("Deposit")) {
                    balance += amt;
                } else if (type.equals("Withdraw")) {
                    balance -= amt;
                }
            }

            if (ae.getSource() == b7) {
                this.setVisible(false);
                new Transactions(cardNumber).setVisible(true);
            } else {
                if (balance < Integer.parseInt(amount)) {
                    JOptionPane.showMessageDialog(null, "Insufficient Balance");
                    return;
                }

                Date date = new Date();
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                String formattedDate = sdf.format(date);

                // 2. Insert withdrawal record
                c.s.executeUpdate(
                        "INSERT INTO bank (pin, date, type, amount) " +
                                "VALUES ('" + pin + "', '" + formattedDate + "', 'Withdrawl', '" + amount + "')"
                );

                JOptionPane.showMessageDialog(null, "Rs. " + amount + " Debited Successfully");
                this.setVisible(false);
                new Transactions(pin).setVisible(true);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new FastCash("").setVisible(true);
    }
}
