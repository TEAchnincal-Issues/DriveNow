package ui.screens;
import ui.App;
import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.security.MessageDigest;
import java.nio.charset.StandardCharsets;


public class RegisterPanel extends JPanel {
    private Connection conn;
    public RegisterPanel(Connection conn, String userId) {
        this.conn = conn;
        System.out.println("Connection: " + conn);
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        // Left Panel
        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.setBackground(new Color(11, 31, 58));

        ImageIcon carImageIcon = new ImageIcon("images/login_car.jpeg");

        JLabel carLabel = new JLabel();
        carLabel.setHorizontalAlignment(JLabel.CENTER);

        leftPanel.add(carLabel, BorderLayout.CENTER);

        leftPanel.addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentResized(java.awt.event.ComponentEvent e) {

                Image scaledImage = carImageIcon.getImage().getScaledInstance(
                        leftPanel.getWidth(),
                        leftPanel.getHeight(),
                        Image.SCALE_SMOOTH
                );

                carLabel.setIcon(new ImageIcon(scaledImage));
            }
        });
        leftPanel.add(carLabel, BorderLayout.CENTER);

        /*-------------------------------------------------------------------------------------------*/

        // Right Panel
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.setBackground(Color.WHITE);
        rightPanel.setBorder(
            BorderFactory.createEmptyBorder(25, 45, 25, 95)
        );

        // Title
        JLabel title = new JLabel("Create Account");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(new Color(11, 31, 58));
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        // First Name
        JTextField firstNameField = new JTextField();
        styleTextField(firstNameField, "First Name");
        JPanel firstNamePanel = createIconField(firstNameField, "\uD83D\uDC64");


        // Last Name
        JTextField lastNameField = new JTextField();
        styleTextField(lastNameField, "Last Name");
        JPanel lastNamePanel = createIconField(lastNameField, "\uD83D\uDC64");

        // Email
        JTextField emailField = new JTextField();
        styleTextField(emailField, "Email Address");
        JPanel emailPanel = createIconField(emailField, "\u2709");

        // Password
        JPasswordField passwordField = new JPasswordField();
        stylePasswordField(passwordField, "Password");
        JPanel passwordPanel = createIconField(passwordField, "\uD83D\uDD12");

        // Confirm Password
        JPasswordField confirmPasswordField = new JPasswordField();
        stylePasswordField(confirmPasswordField, "Confirm Password");

        JPanel confirmPasswordPanel =
            createIconField(confirmPasswordField, "\uD83D\uDD12");

        // Account Type
        JPanel accountPanel = new JPanel(
            new FlowLayout(FlowLayout.LEFT, 15, 2)
        );
        accountPanel.setBackground(Color.WHITE);
        accountPanel.setPreferredSize(new Dimension(250, 35));
        accountPanel.setMaximumSize(new Dimension(250, 35));
        accountPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel accountLabel = new JLabel("I am:");
        accountLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));

        JRadioButton userRadio = new JRadioButton("User");
        JRadioButton ownerRadio = new JRadioButton("Owner");

        userRadio.setBackground(Color.WHITE);
        ownerRadio.setBackground(Color.WHITE);

        ButtonGroup accountGroup = new ButtonGroup();
        accountGroup.add(userRadio);
        accountGroup.add(ownerRadio);
        userRadio.setSelected(true);

        accountPanel.add(accountLabel);
        accountPanel.add(userRadio);
        accountPanel.add(ownerRadio);

        // User Fields
        JPanel userFieldsPanel = new JPanel(
            new GridLayout(4, 1, 0, 8)
        );
        userFieldsPanel.setBackground(Color.WHITE);

        JComboBox<String> genderField = new JComboBox<>(
            new String[]{"Select Gender", "Male", "Female"}
        );

        JTextField dobField = new JTextField();
        styleTextField(dobField, "Date of Birth (YYYY-MM-DD)");
        JPanel dobPanel = createIconField(dobField, "\uD83D\uDCC5");

        JTextField nationalIdField = new JTextField();
        styleTextField(nationalIdField, "National ID");

        JTextField phoneField = new JTextField();
        styleTextField(phoneField, "Phone Number");
        JPanel phonePanel = createIconField(phoneField, "\u260E");

        userFieldsPanel.add(genderField);
        userFieldsPanel.add(dobPanel);
        userFieldsPanel.add(nationalIdField);
        userFieldsPanel.add(phonePanel);

        // Owner Fields
        JPanel ownerFieldsPanel = new JPanel(
            new GridLayout(3, 1, 0, 8)
        );
        ownerFieldsPanel.setBackground(Color.WHITE);

        JTextField cityField = new JTextField();
        styleTextField(cityField, "City");

        JTextField streetField = new JTextField();
        styleTextField(streetField, "Street");

        JTextField buildingField = new JTextField();
        styleTextField(buildingField, "Building Number");

        ownerFieldsPanel.add(cityField);
        ownerFieldsPanel.add(streetField);
        ownerFieldsPanel.add(buildingField);

        // Specific Fields Container
        CardLayout cardLayout = new CardLayout();

        JPanel specificFieldsPanel = new JPanel(cardLayout);
        specificFieldsPanel.setBackground(Color.WHITE);
        specificFieldsPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        specificFieldsPanel.add(userFieldsPanel, "USER");
        specificFieldsPanel.add(ownerFieldsPanel, "OWNER");

        specificFieldsPanel.setPreferredSize(new Dimension(400, 170));
        specificFieldsPanel.setMinimumSize(new Dimension(300, 170));
        specificFieldsPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 170));

        // Default: User
        cardLayout.show(specificFieldsPanel, "USER");

        userRadio.addActionListener(e ->
            cardLayout.show(specificFieldsPanel, "USER")
        );

        ownerRadio.addActionListener(e ->
            cardLayout.show(specificFieldsPanel, "OWNER")
        );

        // Create Account Button
        JButton registerButton = new JButton("Create Account");
        registerButton.setPreferredSize(new Dimension(300, 45));
        registerButton.setMaximumSize(new Dimension(300, 45));
        registerButton.setMinimumSize(new Dimension(300, 45));
        registerButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        registerButton.setFont(new Font("Segoe UI", Font.BOLD, 16));
        registerButton.setBackground(new Color(11, 53, 112));
        registerButton.setForeground(Color.WHITE);
        registerButton.setFocusPainted(false);
        registerButton.setOpaque(true);
        registerButton.setContentAreaFilled(true);
        registerButton.setBorderPainted(false);

        JPanel buttonWrapper = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        buttonWrapper.setBackground(Color.WHITE);

        buttonWrapper.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        buttonWrapper.setAlignmentX(Component.LEFT_ALIGNMENT);

        buttonWrapper.add(registerButton);


        registerButton.addActionListener(e -> {

            String firstName = firstNameField.getText().trim();
            String lastName = lastNameField.getText().trim();
            String email = emailField.getText().trim();

            String password = new String(passwordField.getPassword());
            String confirmPassword = new String(confirmPasswordField.getPassword());

            if (firstName.isEmpty() || firstName.equals("First Name")) {
                JOptionPane.showMessageDialog(this, "Please enter your first name.");
                return;
            }

            if (lastName.isEmpty() || lastName.equals("Last Name")) {
                JOptionPane.showMessageDialog(this, "Please enter your last name.");
                return;
            }

            if (!firstName.matches("[\\p{L} ]+") ||
                !lastName.matches("[\\p{L} ]+")) {
                JOptionPane.showMessageDialog(this, "Names must contain letters only.");
                return;
            }

            if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
                JOptionPane.showMessageDialog(this, "Please enter a valid email.");
                return;
            }

            if (password.equals("Password") || confirmPassword.equals("Confirm Password") || password.isEmpty() || confirmPassword.isEmpty()) {

            JOptionPane.showMessageDialog(this, "Please enter both password fields.");
            return;
            }

            if (password.length() < 8) {
                JOptionPane.showMessageDialog(this,
                        "Password must be at least 8 characters.");
                return;
            }

            if (!password.equals(confirmPassword)) {
                JOptionPane.showMessageDialog(this,
                        "Passwords do not match.");
                return;
            }


            if (userRadio.isSelected()) {

                String gender = (String) genderField.getSelectedItem();
                String dob = dobField.getText().trim();
                String nationalId = nationalIdField.getText().trim();
                String phone = phoneField.getText().trim();

                if (genderField.getSelectedIndex() == 0) {
                    JOptionPane.showMessageDialog(this, "Please select your gender.");
                    return;
                }

                try {
                    LocalDate birthDate = LocalDate.parse(dob);

                    if (!birthDate.isBefore(LocalDate.now())) {
                        JOptionPane.showMessageDialog(this,"Date of birth must be in the past.");
                        return;
                    }

                } catch (DateTimeParseException ex) {
                    JOptionPane.showMessageDialog(this,"Date must be in YYYY-MM-DD format.");
                    return;
                }

                if (!nationalId.matches("\\d{14}")) {
                    JOptionPane.showMessageDialog(this,"National ID must contain exactly 14 digits.");
                    return;
                }

                if (!phone.matches("\\d{11}")) {
                    JOptionPane.showMessageDialog(this,"Phone number must contain exactly 11 digits.");
                    
                    return;
                }
                try {
                registerUser(
                    firstName,
                    lastName,
                    email,
                    password,
                    gender,
                    dob,
                    nationalId,
                    phone
                );

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(
                    this,
                    "Registration failed: " + ex.getMessage()
                );
            }



            } else {

                String city = cityField.getText().trim();
                String street = streetField.getText().trim();
                String building = buildingField.getText().trim();

                if (city.isEmpty() || city.equals("City")) {
                    JOptionPane.showMessageDialog(this, "Please enter your city.");
                    return;
                }

                if (street.isEmpty() || street.equals("Street")) {
                    JOptionPane.showMessageDialog(this, "Please enter your street.");
                    return;
                }

                if (building.isEmpty() || building.equals("Building Number")) {
                    JOptionPane.showMessageDialog(this,"Please enter your building number.");
                    return;
                }

                try {
                int buildingNumber = Integer.parseInt(building);

                if (buildingNumber <= 0) {
                    JOptionPane.showMessageDialog(this,"Building number must be positive.");
                    return;
                }

                registerOwner(
                    firstName,
                    lastName,
                    email,
                    password,
                    city,
                    street,
                    buildingNumber
                );

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,"Building number must be numeric.");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Registration failed: " + ex.getMessage());
            }


            }

        });


        // Back to Login
        JLabel loginLabel = new JLabel("Already have an account? Login");
        loginLabel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        loginLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        loginLabel.setHorizontalAlignment(JLabel.CENTER);
        loginLabel.setForeground(new Color(11, 53, 112));
        loginLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));

        loginLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                App.open(new LoginPanel(conn, ""));
            }
        });


 
        rightPanel.add(title);
        rightPanel.add(Box.createVerticalStrut(7));

        rightPanel.add(firstNamePanel);
        rightPanel.add(Box.createVerticalStrut(5));

        rightPanel.add(lastNamePanel);
        rightPanel.add(Box.createVerticalStrut(5));

        rightPanel.add(emailPanel);
        rightPanel.add(Box.createVerticalStrut(5));

        rightPanel.add(passwordPanel);
        rightPanel.add(Box.createVerticalStrut(5));

        rightPanel.add(confirmPasswordPanel);
        rightPanel.add(Box.createVerticalStrut(6));

        rightPanel.add(accountPanel);
        rightPanel.add(Box.createVerticalStrut(4));

        rightPanel.add(specificFieldsPanel);
        rightPanel.add(Box.createVerticalStrut(6));

        rightPanel.add(buttonWrapper);
        rightPanel.add(Box.createVerticalStrut(4));

        rightPanel.add(loginLabel);
        /*-------------------------------------------------------------------------------------------------*/
        JSplitPane splitPane = new JSplitPane(
                JSplitPane.HORIZONTAL_SPLIT,
                leftPanel,
                rightPanel
        );

        splitPane.setResizeWeight(0.4);
        splitPane.setDividerSize(0);
        splitPane.setEnabled(false);

        add(splitPane, BorderLayout.CENTER);
        SwingUtilities.invokeLater(() -> {
            splitPane.setDividerLocation(0.4);
        });
        SwingUtilities.invokeLater(() -> {
            requestFocusInWindow();
        });
    }

    private JPanel createIconField(JComponent field, String icon) {

    JPanel panel = new JPanel(new BorderLayout(10, 0));
    panel.setBackground(Color.WHITE);

    panel.setBorder(
        BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(
                new Color(200, 210, 225), 1, true
            ),
            BorderFactory.createEmptyBorder(4, 12, 4, 12)
        )
    );

    JLabel iconLabel = new JLabel(icon);
    iconLabel.setFont(new Font("Segoe UI Symbol", Font.PLAIN, 20));
    iconLabel.setForeground(new Color(16, 89, 184));

    field.setFont(new Font("Segoe UI", Font.PLAIN, 15));
    field.setBorder(null);
    field.setOpaque(false);
    field.setBackground(Color.WHITE);

    panel.add(iconLabel, BorderLayout.WEST);
    panel.add(field, BorderLayout.CENTER);

    panel.setPreferredSize(new Dimension(400, 42));
    panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
    panel.setAlignmentX(Component.LEFT_ALIGNMENT);

    return panel;
}

    private String hashPassword(String password) throws Exception {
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

    private void registerUser(
        String firstName, String lastName, String email,
        String password, String gender, String dob,
        String nationalId, String phone
) throws Exception {

    if (conn == null || conn.isClosed()) {
        throw new SQLException("No database connection.");
    }

    String sql = "INSERT INTO [User] " +
            "(First_Name, Last_Name, Email, Created_At, Gender, " +
            "Date_Of_Birth, Password_Hash, National_ID) " +
            "OUTPUT INSERTED.User_ID " +
            "VALUES (?, ?, ?, SYSDATETIME(), ?, ?, ?, ?)";

    boolean originalAutoCommit = conn.getAutoCommit();
    String userId;

    try {
        conn.setAutoCommit(false);
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, firstName);
            ps.setString(2, lastName);
            ps.setString(3, email);
            ps.setString(4, gender);
            ps.setDate(5, java.sql.Date.valueOf(dob));
            ps.setString(6, hashPassword(password));
            ps.setString(7, nationalId);

            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    throw new SQLException("User ID was not generated.");
                }

                userId = rs.getString("User_ID");
            }
        }

        String phoneSql =
                "INSERT INTO User_Phone (User_ID, Phone_Number) VALUES (?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(phoneSql)) {
            ps.setString(1, userId);
            ps.setString(2, phone);
            ps.executeUpdate();
        }

        conn.commit();

    } catch (Exception ex) {

        try {
            conn.rollback();
        } catch (SQLException rollbackError) {
            ex.addSuppressed(rollbackError);
        }

        throw ex;

    } finally {
        conn.setAutoCommit(originalAutoCommit);
    }

    JOptionPane.showMessageDialog( this, "Account created successfully! Your ID is: " );
    App.open(new LoginPanel(conn, ""));
}

    private void registerOwner(
        String firstName,
        String lastName,
        String email,
        String password,
        String city,
        String street,
        int buildingNumber
) throws Exception {

    if (conn == null || conn.isClosed()) {
    throw new SQLException("No database connection.");
}

    String sql = "INSERT INTO Owner " +
            "(First_Name, Last_Name, Email, City, Street, " +
            "Building_No, Password_Hash) " +
            "OUTPUT INSERTED.Owner_ID " +
            "VALUES (?, ?, ?, ?, ?, ?, ?)";

    try (PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, firstName);
        ps.setString(2, lastName);
        ps.setString(3, email);
        ps.setString(4, city);
        ps.setString(5, street);
        ps.setInt(6, buildingNumber);
        ps.setString(7, hashPassword(password));

        try (ResultSet rs = ps.executeQuery()) {

            if (!rs.next()) {
                throw new SQLException("Owner ID was not generated.");
            }

            String ownerId = rs.getString("Owner_ID");

            JOptionPane.showMessageDialog(this, "Account created successfully! Your ID is: " + ownerId);

            App.open(new LoginPanel(conn, ""));
        }
    }
}
    private void styleTextField(JTextField field, String placeholder) {

    field.setFont(new Font("Segoe UI", Font.PLAIN, 15));
    field.setBorder(
        BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(
                new Color(200, 210, 225), 1, true
            ),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        )
    );

    field.setText(placeholder);
    field.setForeground(Color.GRAY);

    field.addFocusListener(new java.awt.event.FocusAdapter() {

        public void focusGained(java.awt.event.FocusEvent e) {
            if (field.getText().equals(placeholder)) {
                field.setText("");
                field.setForeground(Color.BLACK);
            }
        }

        public void focusLost(java.awt.event.FocusEvent e) {
            if (field.getText().isEmpty()) {
                field.setText(placeholder);
                field.setForeground(Color.GRAY);
            }
        }
    });
}

        private void stylePasswordField(JPasswordField field, String placeholder) {

        field.setFont(new Font("Segoe UI", Font.PLAIN, 15));

        field.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(200, 210, 225), 1, true
                ),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)
            )
        );

        field.setBackground(Color.WHITE);

        field.setEchoChar((char) 0);
        field.setText(placeholder);
        field.setForeground(Color.GRAY);

        field.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent e) {
                if (new String(field.getPassword()).equals(placeholder)) {
                    field.setText("");
                    field.setEchoChar('*');
                    field.setForeground(Color.BLACK);
                }
            }

            public void focusLost(java.awt.event.FocusEvent e) {
                if (field.getPassword().length == 0) {
                    field.setEchoChar((char) 0);
                    field.setText(placeholder);
                    field.setForeground(Color.GRAY);
                }
            }
        });
}

}
