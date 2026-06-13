package com.hostel.gui;

import javax.swing.*;
import java.awt.*;

public class LoginWindow extends JFrame {

    public LoginWindow() {

        setTitle("Hostel Login");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        getContentPane().setBackground(new Color(220, 240, 255));

        JLabel title = new JLabel("LOGIN");
        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setBounds(150, 20, 200, 40);
        add(title);

        JLabel lblUser = new JLabel("Username:");
        lblUser.setBounds(60, 90, 140, 25);
        add(lblUser);

        JTextField txtUser = new JTextField();
        txtUser.setBounds(150, 90, 150, 25);
        add(txtUser);

        JLabel lblPass = new JLabel("Password:");
        lblPass.setBounds(60, 130, 140, 25);
        add(lblPass);

        JPasswordField txtPass = new JPasswordField();
        txtPass.setBounds(150, 130, 150, 25);
        add(txtPass);

        JButton btn = new JButton("Login");
        btn.setBounds(140, 180, 100, 35);
        add(btn);

        btn.addActionListener(e -> {
            String u = txtUser.getText();
            String p = new String(txtPass.getPassword());

            if (u.equals("admin") && p.equals("1234")) {
                JOptionPane.showMessageDialog(this, "Login Success!");
                dispose();
                new MainDashboard();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Credentials");
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new LoginWindow();
    }
}

