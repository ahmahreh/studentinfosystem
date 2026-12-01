
package com.mycompany.studentinformationsystem;

import javax.swing.SwingUtilities;

public class StudentInformationSystem {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new LoginForm().setVisible(true);
        });

    }
}
