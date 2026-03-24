package ASimulatorSystem;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.Date;
import java.sql.*;

public class Withdrawl extends JFrame implements ActionListener {
    
    JTextField t1;
    JButton b1, b2;
    JLabel l1, l2;
    String pin;

    Withdrawl(String pin) {
        this.pin = pin;

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("ASimulatorSystem/icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1000, 1180, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel background = new JLabel(i3);
        background.setBounds(0, 0, 960, 1080);
        add(background);
        
        l1 = new JLabel("MAXIMUM WITHDRAWAL IS RS.10,000");
        l1.setForeground(Color.WHITE);
        l1.setFont(new Font("System", Font.BOLD, 16));
        l1.setBounds(190, 350, 400, 20);
        background.add(l1);
        
        l2 = new JLabel("PLEASE ENTER YOUR AMOUNT");
        l2.setForeground(Color.WHITE);
        l2.setFont(new Font("System", Font.BOLD, 16));
        l2.setBounds(190, 400, 400, 20);
        background.add(l2);
        
        t1 = new JTextField();
        t1.setFont(new Font("Raleway", Font.BOLD, 25));
        t1.setBounds(190, 450, 330, 30);
        background.add(t1);
        
        b1 = new JButton("WITHDRAW");
        b1.setBounds(390, 588, 150, 35);
        background.add(b1);
        
        b2 = new JButton("BACK");
        b2.setBounds(390, 633, 150, 35);
        background.add(b2);
        
        b1.addActionListener(this);
        b2.addActionListener(this);
        
        setLayout(null);
        setSize(960, 1080);
        setLocation(500, 0);
        setUndecorated(true);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        try {
            if (ae.getSource() == b2) {
                // BACK button: no withdrawal logic, just go back
                setVisible(false);
                new Transactions(pin).setVisible(true);
                return;
            }

            String amountStr = t1.getText().trim();
            if (amountStr.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please enter the Amount you want to Withdraw");
                return;
            }

            double amount = Double.parseDouble(amountStr);
            if (amount > 10000) {
                JOptionPane.showMessageDialog(null, "Maximum withdrawal limit is Rs.10,000");
                return;
            }

            Conn c1 = new Conn();
            ResultSet rs = c1.s.executeQuery("SELECT * FROM bank WHERE pin = '" + pin + "'");
            double balance = 0;

            while (rs.next()) {
                String type = rs.getString("type");
                double amt = rs.getDouble("amount");
                if (type.equalsIgnoreCase("Deposit")) {
                    balance += amt;
                } else if (type.equalsIgnoreCase("Withdrawl")) {
                    balance -= amt;
                }
            }

            if (balance < amount) {
                JOptionPane.showMessageDialog(null, "Insufficient Balance");
                return;
            }

            Date date = new Date();
            String query = "INSERT INTO bank(pin, date, type, amount) VALUES ('" + pin + "', '" + new java.sql.Timestamp(date.getTime()) + "', 'Withdrawl', '" + amount + "')";
            c1.s.executeUpdate(query);

            JOptionPane.showMessageDialog(null, "Rs. " + amount + " Debited Successfully");

            setVisible(false);
            new Transactions(pin).setVisible(true);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Please enter a valid numeric amount");
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        new Withdrawl("").setVisible(true);
    }
}
