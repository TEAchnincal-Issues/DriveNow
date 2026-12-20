
package ui.screens;

import javax.swing.*;

import ui.App;

import java.awt.*;
import java.sql.Connection;

// JDBC
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.security.MessageDigest;
import java.nio.charset.StandardCharsets;

public class LoginPanel extends JPanel {

    private Connection conn;

    public LoginPanel(Connection conn, String userId) {

        this.conn = conn;

        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.setBackground(new Color(11, 31, 58));
        leftPanel.setPreferredSize(new Dimension(400,600));
        ImageIcon carImageIcon = new ImageIcon("../images/login_car.jpeg");
        
        Image scaledImage = carImageIcon.getImage().getScaledInstance(
        400, 600, Image.SCALE_SMOOTH
        );
        
        JLabel  carLabel = new JLabel  (new ImageIcon(scaledImage));
        carLabel.setHorizontalAlignment(JLabel .CENTER);
        leftPanel.add(carLabel, BorderLayout.CENTER);

        /*-------------------------------------------------------------*/
        
        JPanel rightPanel = new JPanel(new GridLayout(7, 1, 10, 10));
        rightPanel.setBackground(Color.WHITE);
        rightPanel.setBorder(BorderFactory.createEmptyBorder(50, 70, 50, 70));

        // Title
        JLabel title = new JLabel("Welcome Back!");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(new Color(11, 31, 58));
        title.setHorizontalAlignment(JLabel.CENTER);


        // Email
        JPanel emailPanel = new JPanel(new BorderLayout(10, 0));
        emailPanel.setBackground(Color.WHITE);

        emailPanel.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 210, 225), 1, true),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)
            )
        );

        JTextField emailField = new JTextField();
        emailField.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        emailField.setBorder(null);
        emailField.setOpaque(false);
        emailField.setBackground(Color.WHITE);

        emailField.setText("Email Address");
        emailField.setForeground(Color.GRAY);

        emailField.addFocusListener(new java.awt.event.FocusAdapter() {

            public void focusGained(java.awt.event.FocusEvent e) {
                if (emailField.getText().equals("Email Address")) {
                    emailField.setText("");
                    emailField.setForeground(Color.BLACK);
                }
            }

            public void focusLost(java.awt.event.FocusEvent e) {
                if (emailField.getText().isEmpty()) {
                    emailField.setText("Email Address");
                    emailField.setForeground(Color.GRAY);
                }
            }
        });

        JLabel emailIcon = new JLabel("\u2709");
        emailIcon.setFont(new Font("Segoe UI Symbol", Font.PLAIN, 20));
        emailIcon.setForeground(new Color(16, 89, 184));


        emailPanel.add(emailIcon, BorderLayout.WEST);
        emailPanel.add(emailField, BorderLayout.CENTER);

        // Password
        JPanel passwordPanel = new JPanel(new BorderLayout(10, 0));
        passwordPanel.setBackground(Color.WHITE);

        passwordPanel.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 210, 225), 1, true),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)
            )
        );

        JPasswordField passwordField = new JPasswordField();
        passwordField.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        passwordField.setBorder(null);
        passwordField.setOpaque(false);
        passwordField.setBackground(Color.WHITE);

       char defaultEchoChar = passwordField.getEchoChar();
        passwordField.setText("Password");
        passwordField.setEchoChar((char) 0);
        passwordField.setForeground(Color.GRAY);

        passwordField.addFocusListener(new java.awt.event.FocusAdapter() {

            public void focusGained(java.awt.event.FocusEvent e) {
                if (new String(passwordField.getPassword()).equals("Password")){
                    passwordField.setText("");
                    passwordField.setEchoChar(defaultEchoChar);
                    passwordField.setForeground(Color.BLACK);
                }
            }

            public void focusLost(java.awt.event.FocusEvent e) {
                if (passwordField.getPassword().length==0) {
                    passwordField.setText("Password");
                    passwordField.setEchoChar((char) 0);
                    passwordField.setForeground(Color.GRAY);
                   
                }
            }
        });

        JLabel passwordIcon = new JLabel("\uD83D\uDD12");
        passwordIcon.setFont(new Font("Segoe UI Symbol", Font.PLAIN, 20));
        passwordIcon.setForeground(new Color(16, 89, 184));


        passwordPanel.add(passwordIcon, BorderLayout.WEST);
        passwordPanel.add(passwordField, BorderLayout.CENTER);


        // Account Type
        JLabel AccountTypeLabel = new JLabel("I am : ");
        AccountTypeLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));

        JRadioButton userRadio = new JRadioButton("User");
        JRadioButton ownerRadio = new JRadioButton("Owner");
        userRadio.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        ownerRadio.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        userRadio.setBackground(Color.WHITE);
        ownerRadio.setBackground(Color.WHITE);
        userRadio.setForeground(new Color(11, 31, 58));
        ownerRadio.setForeground(new Color(11, 31, 58));
        userRadio.setFocusPainted(false);
        ownerRadio.setFocusPainted(false);

        ButtonGroup accountGroup = new ButtonGroup();
        accountGroup.add(userRadio);
        accountGroup.add(ownerRadio);

        userRadio.setSelected(true);

        JPanel accountPanel = new JPanel(new FlowLayout(FlowLayout.LEFT , 15 , 5));
        accountPanel.setBackground(Color.WHITE);

        accountPanel.add(AccountTypeLabel);
        accountPanel.add(userRadio);
        accountPanel.add(ownerRadio);

        // Login Button
        JButton loginButton = new JButton("Login");
        loginButton.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        loginButton.setBackground(new Color(11, 53, 112));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(new Font("Segoe UI", Font.BOLD, 16));
        loginButton.setBorder(BorderFactory.createEmptyBorder(12, 0, 12, 0));
        loginButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        loginButton.setOpaque(true);
        loginButton.setContentAreaFilled(true);
        loginButton.setBorderPainted(false);
        loginButton.setFocusPainted(false);

        loginButton.addActionListener( e -> {
            String email = emailField.getText().trim();
            String password = new String(passwordField.getPassword());

            if (email.isEmpty() || email.equals("Email Address")){
                JOptionPane.showMessageDialog(this, "Please enter your email.");
                return;
            }

            if (password.isEmpty() || password.equals("Password")) {
            JOptionPane.showMessageDialog(this, "Please enter your password.");
            return;
            }

            if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            JOptionPane.showMessageDialog(this, "Please enter a valid email.");
            return;
            }

            if (password.length() < 8) {
            JOptionPane.showMessageDialog(this,
                "Password must be at least 8 characters.");
            return;
            }


            // Check Account Type
            boolean isUser = userRadio.isSelected();

            try {

                String loggedInUserId = authenticate(
                        email, password, isUser
                );

                if (loggedInUserId != null) {

                    JOptionPane.showMessageDialog(this,"Login successful! Welcome.");

                    if (isUser) {
                        App.open(new BrowseVehiclesPanel(conn, loggedInUserId));
                    } else {
                        App.open(new OwnerDashboardPanel(conn, loggedInUserId));
                    }

                } else {

                    JOptionPane.showMessageDialog(this,
                            "Invalid email or password.");

                }

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(this,
                        "An error occurred during login.");

                ex.printStackTrace();
            }

        });



        JPanel dividerPanel = new JPanel(new GridLayout(1, 3, 10, 0));
        dividerPanel.setBackground(Color.WHITE);

        JSeparator leftLine = new JSeparator();
        JLabel orLabel = new JLabel("OR");
        JSeparator rightLine = new JSeparator();

        leftLine.setForeground(new Color(200, 210, 225));
        rightLine.setForeground(new Color(200, 210, 225));

        orLabel.setForeground(new Color(107, 122, 144));
        orLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        orLabel.setHorizontalAlignment(JLabel.CENTER);

        dividerPanel.add(leftLine);
        dividerPanel.add(orLabel);
        dividerPanel.add(rightLine);

        JPanel registerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        registerPanel.setBackground(Color.WHITE);

        JLabel registerLabel = new JLabel("Don't have an account?");
        registerLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        JButton registerButton = new JButton("Create new account");
        registerButton.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        registerButton.setBackground(new Color(11, 53, 112));
        registerButton.setForeground(Color.WHITE);
        registerButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        registerButton.setFocusPainted(false);
        registerButton.setOpaque(true);
        registerButton.setContentAreaFilled(true);
        registerButton.setBorderPainted(false);
        registerButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        registerButton.addActionListener(e -> {
        App.open(new RegisterPanel(conn, ""));
         });

        registerPanel.add(registerLabel);
        registerPanel.add(registerButton);


        // Add Components
        rightPanel.add(title);
        rightPanel.add(emailPanel);
        rightPanel.add(passwordPanel);
        rightPanel.add(accountPanel);
        rightPanel.add(loginButton);
        rightPanel.add(dividerPanel);
        rightPanel.add(registerPanel);
                
    



        /*-------------------------------------------------------------*/
        add(leftPanel,BorderLayout.WEST);
        add(rightPanel,BorderLayout.CENTER);
        
        SwingUtilities.invokeLater(() -> {
        requestFocusInWindow();
        });

    }

    private String hashPassword(String password)
        throws Exception {

        MessageDigest digest = MessageDigest.getInstance("SHA-256");

        byte[] hashBytes = digest.digest(
            password.getBytes(StandardCharsets.UTF_8)
        );

        StringBuilder hash = new StringBuilder();

        for (byte b : hashBytes) {
            hash.append(String.format("%02x", b));
        }

        return "sha256:" + hash.toString();
       }

       private String authenticate(
        String email,
        String password,
        boolean isUser
        ) throws Exception {

            String sql;

            if (isUser) {
                sql = "SELECT User_ID, Password_Hash " +
                    "FROM [User] WHERE Email = ?";
            } else {
                sql = "SELECT Owner_ID, Password_Hash " +
                    "FROM [Owner] WHERE Email = ?";
            }

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, email);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {

                        String storedHash = rs.getString("Password_Hash");

                        String enteredHash = hashPassword(password);

                        if (storedHash.equals(enteredHash)) {

                            if (isUser) {
                                return rs.getString("User_ID");
                            } else {
                                return rs.getString("Owner_ID");
                            }
                        }
                    }
                }
            }

            return null;
        }

}
