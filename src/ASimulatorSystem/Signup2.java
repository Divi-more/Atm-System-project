package ASimulatorSystem;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Signup2 extends JFrame implements ActionListener {
    
    JLabel l1, l2, l3, l4, l5, l6, l7, l8, l9, l10, l11, l12, l13;
    JButton b;
    JRadioButton r1, r2, r3, r4;
    JTextField t1, t2;
    JComboBox<String> c1, c2, c3, c4, c5;
    String formno;

    Signup2(String formno) {
        this.formno = formno;
        setTitle("NEW ACCOUNT APPLICATION FORM - PAGE 2");

        // Logo
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("ASimulatorSystem/icons/logo.jpg"));
        Image i2 = i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        JLabel l14 = new JLabel(new ImageIcon(i2));
        l14.setBounds(150, 0, 100, 100);
        add(l14);

        // Labels
        l1 = new JLabel("Page 2: Additional Details");
        l1.setFont(new Font("Raleway", Font.BOLD, 22));

        l2 = new JLabel("Religion:");
        l3 = new JLabel("Category:");
        l4 = new JLabel("Income:");
        l5 = new JLabel("Educational");
        l11 = new JLabel("Qualification:");
        l6 = new JLabel("Occupation:");
        l7 = new JLabel("PAN Number:");
        l8 = new JLabel("Aadhar Number:");
        l9 = new JLabel("Senior Citizen:");
        l10 = new JLabel("Existing Account:");
        l12 = new JLabel("Form No:");
        l13 = new JLabel(formno);

        JLabel[] labels = {l2, l3, l4, l5, l11, l6, l7, l8, l9, l10, l12, l13};
        for (JLabel label : labels) {
            label.setFont(new Font("Raleway", Font.BOLD, 18));
        }
        l12.setFont(new Font("Raleway", Font.BOLD, 13));
        l13.setFont(new Font("Raleway", Font.BOLD, 13));

        // Input fields
        t1 = new JTextField();
        t1.setFont(new Font("Raleway", Font.BOLD, 14));
        t2 = new JTextField();
        t2.setFont(new Font("Raleway", Font.BOLD, 14));

        r1 = new JRadioButton("Yes");
        r2 = new JRadioButton("No");
        r3 = new JRadioButton("Yes");
        r4 = new JRadioButton("No");

        JRadioButton[] radios = {r1, r2, r3, r4};
        for (JRadioButton rb : radios) {
            rb.setFont(new Font("Raleway", Font.BOLD, 14));
            rb.setBackground(Color.WHITE);
        }

        // Group radio buttons
        ButtonGroup bg1 = new ButtonGroup();
        bg1.add(r1);
        bg1.add(r2);
        ButtonGroup bg2 = new ButtonGroup();
        bg2.add(r3);
        bg2.add(r4);

        // Combo Boxes
        String religion[] = {"Hindu", "Muslim", "Sikh", "Christian", "Other"};
        c1 = new JComboBox<>(religion);

        String category[] = {"General", "OBC", "SC", "ST", "Other"};
        c2 = new JComboBox<>(category);

        String income[] = {"Null", "<1,50,000", "<2,50,000", "<5,00,000", "Upto 10,00,000", "Above 10,00,000"};
        c3 = new JComboBox<>(income);

        String education[] = {"Non-Graduate", "Graduate", "Post-Graduate", "Doctorate", "Others"};
        c4 = new JComboBox<>(education);

        String occupation[] = {"Salaried", "Self-Employed", "Business", "Student", "Retired", "Others"};
        c5 = new JComboBox<>(occupation);

        JComboBox[] combos = {c1, c2, c3, c4, c5};
        for (JComboBox cb : combos) {
            cb.setFont(new Font("Raleway", Font.BOLD, 14));
            cb.setBackground(Color.WHITE);
        }

        // Button
        b = new JButton("Next");
        b.setFont(new Font("Raleway", Font.BOLD, 14));
        b.setBackground(Color.BLACK);
        b.setForeground(Color.WHITE);
        b.addActionListener(this);

        // Layout
        setLayout(null);
        l12.setBounds(700, 10, 60, 30);
        add(l12);
        l13.setBounds(760, 10, 60, 30);
        add(l13);
        l1.setBounds(280, 30, 600, 40);
        add(l1);

        l2.setBounds(100, 120, 100, 30);
        add(l2); c1.setBounds(350, 120, 320, 30); add(c1);

        l3.setBounds(100, 170, 100, 30);
        add(l3); c2.setBounds(350, 170, 320, 30); add(c2);

        l4.setBounds(100, 220, 100, 30);
        add(l4); c3.setBounds(350, 220, 320, 30); add(c3);

        l5.setBounds(100, 270, 150, 30);
        add(l5); c4.setBounds(350, 270, 320, 30); add(c4);

        l11.setBounds(100, 310, 150, 30);
        add(l11);

        l6.setBounds(100, 360, 150, 30);
        add(l6); c5.setBounds(350, 360, 320, 30); add(c5);

        l7.setBounds(100, 410, 150, 30);
        add(l7); t1.setBounds(350, 410, 320, 30); add(t1);

        l8.setBounds(100, 460, 180, 30);
        add(l8); t2.setBounds(350, 460, 320, 30); add(t2);

        l9.setBounds(100, 510, 150, 30);
        add(l9); r1.setBounds(350, 510, 100, 30); add(r1);
        r2.setBounds(460, 510, 100, 30); add(r2);

        l10.setBounds(100, 560, 180, 30);
        add(l10); r3.setBounds(350, 560, 100, 30); add(r3);
        r4.setBounds(460, 560, 100, 30); add(r4);

        b.setBounds(570, 640, 100, 30);
        add(b);

        getContentPane().setBackground(Color.WHITE);
        setSize(850, 730);
        setLocation(300, 50);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        String religion = (String) c1.getSelectedItem();
        String category = (String) c2.getSelectedItem();
        String income = (String) c3.getSelectedItem();
        String education = (String) c4.getSelectedItem();
        String occupation = (String) c5.getSelectedItem();

        String pan = t1.getText();
        String aadhar = t2.getText();

        String scitizen = r1.isSelected() ? "Yes" : (r2.isSelected() ? "No" : "");
        String eaccount = r3.isSelected() ? "Yes" : (r4.isSelected() ? "No" : "");

        try {
            if (aadhar.equals("")) {
                JOptionPane.showMessageDialog(null, "Fill all the required fields");
            } else {
                Conn c1 = new Conn();
                String q1 = "insert into signup2 values('" + formno + "','" + religion + "','" + category + "','" + income + "','" + education + "','" + occupation + "','" + pan + "','" + aadhar + "','" + scitizen + "','" + eaccount + "')";
                c1.s.executeUpdate(q1);

                new Signup3(formno).setVisible(true);
                setVisible(false);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Signup2("").setVisible(true);
    }
}
