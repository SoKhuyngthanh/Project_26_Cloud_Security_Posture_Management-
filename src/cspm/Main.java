package cspm;

import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            createLoginScreen();
        });
    }

    private static void createLoginScreen() {
        JFrame loginFrame = new JFrame("Login System");
        loginFrame.setSize(400, 200);
        loginFrame.setLocationRelativeTo(null);
        loginFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        loginFrame.setLayout(new GridLayout(3, 2, 10, 10));

        JLabel lblUser = new JLabel("Username:", SwingConstants.CENTER);
        JTextField txtUser = new JTextField("admin");
        JLabel lblPass = new JLabel("Password:", SwingConstants.CENTER);
        JPasswordField txtPass = new JPasswordField();
        JButton btnLogin = new JButton("LOGIN");

        btnLogin.addActionListener(e -> {
            String user = txtUser.getText();
            String pass = new String(txtPass.getPassword());
            
            // Check password don gian
            if (user.equals("admin") && pass.equals("123456")) {
                loginFrame.dispose(); // Tat man hinh login
                new DashboardUI().setVisible(true); // Mo man hinh chinh
            } else {
                JOptionPane.showMessageDialog(loginFrame, "Sai mat khau! (Thu: 123456)");
            }
        });

        loginFrame.add(lblUser); loginFrame.add(txtUser);
        loginFrame.add(lblPass); loginFrame.add(txtPass);
        loginFrame.add(new JLabel("")); loginFrame.add(btnLogin);
        
        loginFrame.setVisible(true);
    }
}