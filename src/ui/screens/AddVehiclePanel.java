package ui.screens;

import ui.App;
import ui.Theme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AddVehiclePanel extends JPanel {

    private final Connection conn;
    private final String userId;
    private final String editingVehicleId; // null when adding, non-null when editing

    private JTextField brandField;
    private JTextField modelField;
    private JTextField colorField;
    private JTextField priceField;
    private JComboBox<String> availabilityCombo;

    private JLabel photoPreviewLabel;
    private JLabel photoPathLabel;
    private String selectedImagePath = "";

    public AddVehiclePanel(Connection conn, String userId) {
        this(conn, userId, null, "", "", "", "", "Available", "");
    }

    public AddVehiclePanel(
            Connection conn,
            String userId,
            String vehicleId,
            String brand,
            String model,
            String color,
            String price,
            String availability,
            String imagePath
    ) {
        this.conn = conn;
        this.userId = userId;
        this.editingVehicleId = vehicleId;
        this.selectedImagePath = imagePath != null ? imagePath : "";

        setLayout(new BorderLayout());
        setBackground(Theme.BACKGROUND);
        setBorder(new EmptyBorder(22, 26, 22, 26));

        add(buildHeader(), BorderLayout.NORTH);
        add(buildFormCard(brand, model, color, price, availability), BorderLayout.CENTER);
    }

    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.setBorder(new EmptyBorder(0, 0, 18, 0));

        JPanel titleBox = new JPanel();
        titleBox.setLayout(new BoxLayout(titleBox, BoxLayout.Y_AXIS));
        titleBox.setOpaque(false);

        boolean isEdit = editingVehicleId != null;
        JLabel title = new JLabel(isEdit ? "Edit Vehicle" : "Add Vehicle");
        title.setFont(new Font(Theme.FAMILY, Font.BOLD, 24));
        title.setForeground(Theme.NAVY);

        JLabel subtitle = new JLabel(isEdit ? "Update your vehicle details." : "Put another car up for rent.");
        subtitle.setFont(new Font(Theme.FAMILY, Font.PLAIN, 13));
        subtitle.setForeground(Theme.SUBTITLE);
        subtitle.setBorder(new EmptyBorder(4, 0, 0, 0));

        titleBox.add(title);
        titleBox.add(subtitle);
        header.add(titleBox, BorderLayout.WEST);

        return header;
    }

    private JPanel buildFormCard(String brand, String model, String color, String price, String availability) {
        JPanel card = new JPanel(new BorderLayout(28, 20));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.CARD_BORDER, 1, true),
                new EmptyBorder(24, 28, 24, 28)
        ));

        JPanel fieldsPanel = new JPanel(new GridBagLayout());
        fieldsPanel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.NORTHWEST;

        brandField = createTextField(brand);
        modelField = createTextField(model);
        colorField = createTextField(color);
        priceField = createTextField(price);

        availabilityCombo = new JComboBox<>(new String[]{"Available", "Rented"});
        availabilityCombo.setFont(new Font(Theme.FAMILY, Font.PLAIN, 13));
        availabilityCombo.setBackground(Color.WHITE);
        availabilityCombo.setPreferredSize(new Dimension(0, 38));
        if (availability != null && (availability.equals("Available") || availability.equals("Rented"))) {
            availabilityCombo.setSelectedItem(availability);
        }

        int row = 0;
        addFieldRow(fieldsPanel, gbc, row++, "BRAND", brandField);
        addFieldRow(fieldsPanel, gbc, row++, "MODEL", modelField);
        addFieldRow(fieldsPanel, gbc, row++, "COLOR", colorField);
        addFieldRow(fieldsPanel, gbc, row++, "PRICE PER DAY ($ / day)", priceField);
        addFieldRow(fieldsPanel, gbc, row, "AVAILABILITY", availabilityCombo);

        JPanel photoPanel = buildPhotoPanel();

        JPanel centerSplit = new JPanel(new GridLayout(1, 2, 28, 0));
        centerSplit.setOpaque(false);
        centerSplit.add(fieldsPanel);
        centerSplit.add(photoPanel);

        JPanel actionsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
        actionsPanel.setOpaque(false);

        JButton cancelBtn = new JButton("Cancel");
        cancelBtn.setFont(new Font(Theme.FAMILY, Font.BOLD, 13));
        cancelBtn.setForeground(Theme.NAVY);
        cancelBtn.setBackground(Color.WHITE);
        cancelBtn.setFocusPainted(false);
        cancelBtn.setPreferredSize(new Dimension(110, 34));
        cancelBtn.setBorder(BorderFactory.createLineBorder(Theme.CARD_BORDER, 1, true));
        cancelBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        cancelBtn.addActionListener(e -> App.open(new OwnerVehiclesPanel(conn, userId)));

        JButton saveBtn = new JButton("Save vehicle");
        saveBtn.setFont(new Font(Theme.FAMILY, Font.BOLD, 13));
        saveBtn.setForeground(Color.WHITE);
        saveBtn.setBackground(Theme.NAVY);
        saveBtn.setFocusPainted(false);
        saveBtn.setPreferredSize(new Dimension(140, 34));
        saveBtn.setBorder(BorderFactory.createEmptyBorder());
        saveBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        saveBtn.addActionListener(e -> onSaveVehicle());

        actionsPanel.add(cancelBtn);
        actionsPanel.add(saveBtn);

        card.add(centerSplit, BorderLayout.CENTER);
        card.add(actionsPanel, BorderLayout.SOUTH);

        return card;
    }

    private JPanel buildPhotoPanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 8));
        panel.setOpaque(false);

        JLabel label = new JLabel("PHOTO");
        label.setFont(new Font(Theme.FAMILY, Font.BOLD, 11));
        label.setForeground(Theme.SUBTITLE);

        photoPreviewLabel = new JLabel("Click to choose vehicle photo", SwingConstants.CENTER);
        photoPreviewLabel.setFont(new Font(Theme.FAMILY, Font.PLAIN, 13));
        photoPreviewLabel.setForeground(Theme.SUBTITLE);
        photoPreviewLabel.setOpaque(true);
        photoPreviewLabel.setBackground(Theme.BACKGROUND);
        photoPreviewLabel.setPreferredSize(new Dimension(320, 220));
        photoPreviewLabel.setBorder(BorderFactory.createLineBorder(Theme.CARD_BORDER, 1, true));
        photoPreviewLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        photoPreviewLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                choosePhoto();
            }
        });

        photoPathLabel = new JLabel(selectedImagePath.isEmpty() ? "No file selected" : selectedImagePath);
        photoPathLabel.setFont(new Font(Theme.FAMILY, Font.PLAIN, 12));
        photoPathLabel.setForeground(Theme.SUBTITLE);

        JButton chooseBtn = new JButton("Choose Photo");
        chooseBtn.setFont(new Font(Theme.FAMILY, Font.PLAIN, 12));
        chooseBtn.setForeground(Theme.NAVY);
        chooseBtn.setBackground(Color.WHITE);
        chooseBtn.setFocusPainted(false);
        chooseBtn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.CARD_BORDER, 1, true),
                new EmptyBorder(6, 12, 6, 12)
        ));
        chooseBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        chooseBtn.addActionListener(e -> choosePhoto());

        JPanel bottomBar = new JPanel(new BorderLayout(8, 0));
        bottomBar.setOpaque(false);
        bottomBar.add(photoPathLabel, BorderLayout.CENTER);
        bottomBar.add(chooseBtn, BorderLayout.EAST);

        panel.add(label, BorderLayout.NORTH);
        panel.add(photoPreviewLabel, BorderLayout.CENTER);
        panel.add(bottomBar, BorderLayout.SOUTH);

        if (!selectedImagePath.isEmpty()) {
            loadPreviewImage(selectedImagePath);
        }

        return panel;
    }

    private void choosePhoto() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Select Vehicle Photo");
        chooser.setFileFilter(new FileNameExtensionFilter("Image Files (PNG, JPG, JPEG)", "png", "jpg", "jpeg"));
        int result = chooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            selectedImagePath = file.getAbsolutePath();
            photoPathLabel.setText(file.getName());
            loadPreviewImage(selectedImagePath);
        }
    }

    private void loadPreviewImage(String path) {
        File f = new File(path);
        if (!f.exists()) {
            photoPreviewLabel.setIcon(null);
            photoPreviewLabel.setText("Image not found");
            return;
        }
        ImageIcon raw = new ImageIcon(path);
        Image scaled = raw.getImage().getScaledInstance(320, 220, Image.SCALE_SMOOTH);
        photoPreviewLabel.setText("");
        photoPreviewLabel.setIcon(new ImageIcon(scaled));
    }

    private JTextField createTextField(String initialValue) {
        JTextField field = new JTextField(initialValue != null ? initialValue : "");
        field.setFont(new Font(Theme.FAMILY, Font.PLAIN, 13));
        field.setForeground(Theme.NAVY);
        field.setPreferredSize(new Dimension(0, 38));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.CARD_BORDER, 1, true),
                new EmptyBorder(6, 12, 6, 12)
        ));
        return field;
    }

    private void addFieldRow(JPanel panel, GridBagConstraints gbc, int row, String labelText, JComponent input) {
        gbc.gridy = row * 2;
        gbc.insets = new Insets(row == 0 ? 0 : 12, 0, 4, 0);
        JLabel label = new JLabel(labelText);
        label.setFont(new Font(Theme.FAMILY, Font.BOLD, 11));
        label.setForeground(Theme.SUBTITLE);
        panel.add(label, gbc);

        gbc.gridy = row * 2 + 1;
        gbc.insets = new Insets(0, 0, 0, 0);
        panel.add(input, gbc);
    }

    private void onSaveVehicle() {
        String brand = brandField.getText().trim();
        String model = modelField.getText().trim();
        String color = colorField.getText().trim();
        String priceText = priceField.getText().trim();
        String availability = (String) availabilityCombo.getSelectedItem();

        if (brand.isEmpty() || model.isEmpty() || color.isEmpty() || priceText.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please fill in Brand, Model, Color, and Price per day.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        int price;
        try {
            price = Integer.parseInt(priceText);
            if (price <= 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Price per day must be a valid whole number greater than 0.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        String imagePath = selectedImagePath.isEmpty() ? "images/cars/V001.png" : selectedImagePath;
        if (imagePath.length() > 100) {
            imagePath = imagePath.substring(0, 100);
        }

        if (conn == null) {
            JOptionPane.showMessageDialog(this, "Database connection is not available.", "Database Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            if (editingVehicleId == null) {
                String newId = generateNextVehicleId();
                String sql = "INSERT INTO Vehicle (Vehicle_ID, owner_id, Brand, Color, Availability, Price_Per_Day, Model, Vehicle_Type, Image_Path) "
                        + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setString(1, newId);
                    ps.setString(2, userId);
                    ps.setString(3, brand);
                    ps.setString(4, color);
                    ps.setString(5, availability);
                    ps.setBigDecimal(6, BigDecimal.valueOf(price));
                    ps.setString(7, model);
                    ps.setString(8, "Car");
                    ps.setString(9, imagePath);
                    ps.executeUpdate();
                }
                JOptionPane.showMessageDialog(this, "Vehicle added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                String sql = "UPDATE Vehicle SET Brand = ?, Model = ?, Color = ?, Price_Per_Day = ?, Availability = ?, Image_Path = ? "
                        + "WHERE Vehicle_ID = ? AND owner_id = ?";
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setString(1, brand);
                    ps.setString(2, model);
                    ps.setString(3, color);
                    ps.setBigDecimal(4, BigDecimal.valueOf(price));
                    ps.setString(5, availability);
                    ps.setString(6, imagePath);
                    ps.setString(7, editingVehicleId);
                    ps.setString(8, userId);
                    ps.executeUpdate();
                }
                JOptionPane.showMessageDialog(this, "Vehicle updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            }

            App.open(new OwnerVehiclesPanel(conn, userId));
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Failed to save vehicle: " + ex.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private String generateNextVehicleId() throws SQLException {
        String sql = "SELECT MAX(CAST(SUBSTRING(Vehicle_ID, 2, LEN(Vehicle_ID)) AS INT)) FROM Vehicle WHERE Vehicle_ID LIKE 'V%'";
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            int next = 1;
            if (rs.next()) {
                int max = rs.getInt(1);
                if (!rs.wasNull()) {
                    next = max + 1;
                }
            }
            return String.format("V%03d", next);
        }
    }
}
