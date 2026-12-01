
package com.mycompany.studentinformationsystem;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class LoginForm extends JFrame {

    private JTextField txtUserID;
    private JPasswordField txtPassword;
    private JButton btnLogin;

    public LoginForm() {

        setTitle("Student Information System");
        setSize(400, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);

        JLabel lblTitle = new JLabel("STUDENT INFORMATION SYSTEM");
        lblTitle.setBounds(40, 30, 320, 30);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 17));
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(lblTitle);

        JLabel lblUserID = new JLabel("User ID:");
        lblUserID.setBounds(50, 100, 100, 25);
        panel.add(lblUserID);

        txtUserID = new JTextField();
        txtUserID.setBounds(50, 125, 290, 30);
        panel.add(txtUserID);

        JLabel lblPassword = new JLabel("Password:");
        lblPassword.setBounds(50, 165, 100, 25);
        panel.add(lblPassword);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(50, 190, 290, 30);
        panel.add(txtPassword);

        btnLogin = new JButton("LOGIN");
        btnLogin.setBounds(50, 245, 290, 35);
        panel.add(btnLogin);

        btnLogin.addActionListener(e -> login());

        add(panel);
    }

    private void login() {

        String userID = txtUserID.getText().trim();
        String password = new String(txtPassword.getPassword());

        if (userID.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Please enter your User ID and Password.");
            return;
        }

        String sql = "SELECT u.FirstName, u.LastName, r.RoleName " +
             "FROM tbl_User AS u " +
             "INNER JOIN tbl_role AS r ON u.Role = r.RoleId " +
             "WHERE u.UserID = ? AND u.[Password] = ?";

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) {
                JOptionPane.showMessageDialog(this,
                    "Cannot connect to the database.");
                return;
            }

            try (PreparedStatement pst = conn.prepareStatement(sql)) {

                pst.setString(1, userID);
                pst.setString(2, password);

                try (ResultSet rs = pst.executeQuery()) {

                    if (rs.next()) {

                        String firstName = rs.getString("FirstName");
                        String lastName = rs.getString("LastName");
                        String role = rs.getString("RoleName");

                        JOptionPane.showMessageDialog(this,
                            "Welcome, " + firstName + "!");

                        new DashboardFrame(
                            firstName,
                            lastName,
                            role
                        ).setVisible(true);

                        dispose();

                    } else {

                        JOptionPane.showMessageDialog(this,
                            "Invalid User ID or Password.");

                    }
                }
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                "Login error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
