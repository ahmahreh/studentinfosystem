
package com.mycompany.studentinformationsystem;

import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {

    public DashboardFrame(String firstName, String lastName, String role) {

        setTitle("SIS - " + role + " Dashboard");
        setSize(700, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);

        JLabel lblTitle = new JLabel(role.toUpperCase() + " DASHBOARD");
        lblTitle.setBounds(30, 30, 620, 40);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 24));
        panel.add(lblTitle);

        JLabel lblWelcome = new JLabel(
            "Welcome, " + firstName + " " + lastName + "!"
        );
        lblWelcome.setBounds(30, 100, 500, 30);
        lblWelcome.setFont(new Font("Arial", Font.PLAIN, 18));
        panel.add(lblWelcome);

        JLabel lblRole = new JLabel("Your account role: " + role);
        lblRole.setBounds(30, 140, 400, 30);
        panel.add(lblRole);

        JButton btnLogout = new JButton("LOG OUT");
        btnLogout.setBounds(30, 220, 150, 40);
        panel.add(btnLogout);

        btnLogout.addActionListener(e -> {
            new LoginForm().setVisible(true);
            dispose();
        });

        add(panel);
    }
}
