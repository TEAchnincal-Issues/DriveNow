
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
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        // Left Panel
        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.setBackground(new Color(11, 31, 58));
        leftPanel.setPreferredSize(new Dimension(400, 600));

        ImageIcon carImageIcon = new ImageIcon("images/login_car.jpeg");

        Image scaledImage = carImageIcon.getImage().getScaledInstance(
                400, 600, Image.SCALE_SMOOTH
        );

        JLabel carLabel = new JLabel(new ImageIcon(scaledImage));
        carLabel.setHorizontalAlignment(JLabel.CENTER);

        leftPanel.add(carLabel, BorderLayout.CENTER);

        /*-------------------------------------------------------------------------------------------*/

        // Right Panel
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.setBackground(Color.WHITE);
        rightPanel.setBorder(
            BorderFactory.createEmptyBorder(25, 70, 25, 70)
        );

        // Title
        JLabel title = new JLabel("Create Account");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(new Color(11, 31, 58));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        // First Name
        JTextField firstNameField = new JTextField();
        styleTextField(firstNameField, "First Name");
        firstNameField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        firstNameField.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Last Name
        JTextField lastNameField = new JTextField();
        styleTextField(lastNameField, "Last Name");
        lastNameField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        lastNameField.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Email
        JTextField emailField = new JTextField();
        styleTextField(emailField, "Email Address");
        emailField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        emailField.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Password
        JPasswordField passwordField = new JPasswordField();
        stylePasswordField(passwordField, "Password");
        passwordField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        passwordField.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Confirm Password
        JPasswordField confirmPasswordField = new JPasswordField();
        stylePasswordField(confirmPasswordField, "Confirm Password");
        confirmPasswordField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        confirmPasswordField.setAlignmentX(Component.LEFT_ALIGNMENT);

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

        JTextField nationalIdField = new JTextField();
        styleTextField(nationalIdField, "National ID");

        JTextField phoneField = new JTextField();
        styleTextField(phoneField, "Phone Number");

        userFieldsPanel.add(genderField);
        userFieldsPanel.add(dobField);
        userFieldsPanel.add(nationalIdField);
        userFieldsPanel.add(phoneField);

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
        registerButton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        registerButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        registerButton.setFont(new Font("Segoe UI", Font.BOLD, 16));
        registerButton.setBackground(new Color(11, 53, 112));
        registerButton.setForeground(Color.WHITE);
        registerButton.setFocusPainted(false);
        registerButton.setOpaque(true);
        registerButton.setContentAreaFilled(true);
        registerButton.setBorderPainted(false);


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
        rightPanel.add(Box.createVerticalStrut(9));

        rightPanel.add(firstNameField);
        rightPanel.add(Box.createVerticalStrut(5));

        rightPanel.add(lastNameField);
        rightPanel.add(Box.createVerticalStrut(5));

        rightPanel.add(emailField);
        rightPanel.add(Box.createVerticalStrut(5));

        rightPanel.add(passwordField);
        rightPanel.add(Box.createVerticalStrut(5));

        rightPanel.add(confirmPasswordField);
        rightPanel.add(Box.createVerticalStrut(6));

        rightPanel.add(accountPanel);
        rightPanel.add(Box.createVerticalStrut(4));

        rightPanel.add(specificFieldsPanel);
        rightPanel.add(Box.createVerticalStrut(6));

        rightPanel.add(registerButton);
        rightPanel.add(Box.createVerticalStrut(4));

        rightPanel.add(loginLabel);
        /*-------------------------------------------------------------------------------------------------*/
        add(leftPanel, BorderLayout.WEST);

        JScrollPane scrollPane = new JScrollPane(rightPanel);
        scrollPane.setBorder(null);
        scrollPane.setHorizontalScrollBarPolicy(
            JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );
        scrollPane.setVerticalScrollBarPolicy(
            JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED
        );

        add(rightPanel, BorderLayout.CENTER);
       
        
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

    JOptionPane.showMessageDialog(
            this,
            "Account created successfully! Your ID is: " + userId
    );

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
                    field.setEchoChar('•');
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
