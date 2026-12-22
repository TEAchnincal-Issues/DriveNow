package ui.screens;

import ui.App;
import ui.Theme;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class AddVehiclePanel extends JPanel {

    private final Connection conn;
    private final String userId;
    private final String editingVehicleId;

    private JTextField brandField;
    private JTextField modelField;
    private JTextField colorField;
    private JTextField priceField;
    private JComboBox<String> availabilityCombo;
    private JComboBox<String> vehicleTypeCombo;

    private JLabel photoPreviewLabel;
    private JLabel photoPathLabel;
    private String selectedImagePath = "";

    public AddVehiclePanel(Connection conn, String userId) {
        this(conn, userId, null, "", "", "", "", "Available", "Car", "");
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
        this(conn, userId, vehicleId, brand, model, color, price, availability, "Car", imagePath);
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
            String vehicleType,
            String imagePath
    ) {
        this.conn = conn;
        this.userId = userId;
        this.editingVehicleId = vehicleId;
        this.selectedImagePath = imagePath != null ? imagePath : "";

        setLayout(new BorderLayout());
        setBackground(Theme.BACKGROUND);

        add(buildTopBar(), BorderLayout.NORTH);
        add(buildSidebar(), BorderLayout.WEST);
        add(buildContentArea(brand, model, color, price, availability, vehicleType), BorderLayout.CENTER);
    }

    private JPanel buildTopBar() {
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(Theme.NAVY);
        topBar.setPreferredSize(new Dimension(0, 70));
        topBar.setBorder(new EmptyBorder(0, 20, 0, 20));

        JPanel brandBox = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        brandBox.setOpaque(false);
        brandBox.setBorder(new EmptyBorder(18, 0, 0, 0));

        JLabel logo = loadIconLabel("images/icons/car.png", 26, 20);
        JLabel wordmark = new JLabel("DriveNow");
        wordmark.setFont(new Font(Theme.FAMILY, Font.BOLD, 21));
        wordmark.setForeground(Color.WHITE);

        brandBox.add(logo);
        brandBox.add(wordmark);

        JPanel rightBox = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        rightBox.setOpaque(false);
        rightBox.setBorder(new EmptyBorder(18, 0, 0, 0));

        JButton avatarBtn = createCircleIconButton("images/icons/person.png", 34);
        avatarBtn.setToolTipText("Profile");
        avatarBtn.addActionListener(e -> App.open(new ProfilePanel(conn, userId)));
        rightBox.add(avatarBtn);

        topBar.add(brandBox, BorderLayout.WEST);
        topBar.add(rightBox, BorderLayout.EAST);
        return topBar;
    }

    private JPanel buildSidebar() {
        JPanel sidebar = new JPanel(new BorderLayout());
        sidebar.setBackground(Theme.NAVY);
        sidebar.setPreferredSize(new Dimension(220, 0));
        sidebar.setBorder(new EmptyBorder(18, 12, 18, 12));

        JPanel navGroup = new JPanel();
        navGroup.setLayout(new BoxLayout(navGroup, BoxLayout.Y_AXIS));
        navGroup.setOpaque(false);

        JLabel menuLabel = new JLabel("MENU");
        menuLabel.setFont(new Font(Theme.FAMILY, Font.BOLD, 10));
        menuLabel.setForeground(new Color(0x7A8DA0));
        menuLabel.setBorder(new EmptyBorder(0, 10, 10, 0));
        menuLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        navGroup.add(menuLabel);

        navGroup.add(createNavItem("Owner Profile", "images/icons/person.png", false,
                () -> App.open(new ProfilePanel(conn, userId))));
        navGroup.add(Box.createVerticalStrut(8));
        navGroup.add(createNavItem("Manage Vehicles", "images/icons/car.png", true,
                () -> App.open(new OwnerVehiclesPanel(conn, userId))));
        navGroup.add(Box.createVerticalStrut(8));
        navGroup.add(createNavItem("Booking Requests", "images/icons/card.png", false,
                fetchPendingCount(), () -> App.open(new BookingRequestsPanel(conn, userId))));

        sidebar.add(navGroup, BorderLayout.NORTH);
        sidebar.add(buildUserBlock(), BorderLayout.SOUTH);
        return sidebar;
    }

    private JPanel createNavItem(String text, String iconPath, boolean selected, Runnable onClick) {
        return createNavItem(text, iconPath, selected, 0, onClick);
    }

    private JPanel createNavItem(String text, String iconPath, boolean selected, int badgeCount, Runnable onClick) {
        JPanel item = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0)) {
            @Override
            protected void paintComponent(Graphics g) {
                if (selected) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setColor(Theme.SELECTED);
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                    g2.dispose();
                }
                super.paintComponent(g);
            }
        };
        item.setOpaque(false);
        item.setPreferredSize(new Dimension(196, 46));
        item.setMaximumSize(new Dimension(196, 46));
        item.setBorder(new EmptyBorder(12, 14, 12, 14));
        item.setAlignmentX(Component.LEFT_ALIGNMENT);
        item.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        JLabel icon = loadIconLabel(iconPath, 16, 16);
        JLabel label = new JLabel(text);
        label.setFont(new Font(Theme.FAMILY, selected ? Font.BOLD : Font.PLAIN, 14));
        label.setForeground(selected ? Color.WHITE : new Color(0xD6E0EC));

        item.add(icon);
        item.add(label);
        if (badgeCount > 0) {
            JLabel badge = new JLabel(String.valueOf(badgeCount), SwingConstants.CENTER) {
                @Override
                protected void paintComponent(Graphics g) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setColor(new Color(0xD32F2F));
                    g2.fillOval(0, 0, getWidth(), getHeight());
                    g2.dispose();
                    super.paintComponent(g);
                }
            };
            badge.setPreferredSize(new Dimension(20, 20));
            badge.setFont(new Font(Theme.FAMILY, Font.BOLD, 10));
            badge.setForeground(Color.WHITE);
            item.add(badge);
        }

        item.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                onClick.run();
            }
        });
        return item;
    }

    private int fetchPendingCount() {
        if (conn == null || userId == null || userId.trim().isEmpty()) {
            return 0;
        }
        String sql = "SELECT COUNT(*) FROM BOOKING b "
                + "INNER JOIN Vehicle v ON b.vehicle_id = v.Vehicle_ID "
                + "WHERE v.owner_id = ? AND b.booking_status = 'Pending'";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (SQLException ignored) {
        }
        return 0;
    }

    private JPanel buildUserBlock() {
        JPanel userBlock = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        userBlock.setOpaque(false);
        userBlock.setBorder(new EmptyBorder(8, 4, 4, 4));

        String displayName = fetchOwnerName();
        String initials = computeInitials(displayName);

        JLabel avatar = new JLabel(initials, SwingConstants.CENTER) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(0x1E3554));
                g2.fillOval(0, 0, getWidth(), getHeight());
                g2.dispose();
                super.paintComponent(g);
            }
        };
        avatar.setPreferredSize(new Dimension(32, 32));
        avatar.setFont(new Font(Theme.FAMILY, Font.BOLD, 11));
        avatar.setForeground(Color.WHITE);

        JPanel textCol = new JPanel();
        textCol.setLayout(new BoxLayout(textCol, BoxLayout.Y_AXIS));
        textCol.setOpaque(false);

        JLabel nameLabel = new JLabel(displayName);
        nameLabel.setFont(new Font(Theme.FAMILY, Font.BOLD, 13));
        nameLabel.setForeground(Color.WHITE);

        JLabel roleLabel = new JLabel("Owner account");
        roleLabel.setFont(new Font(Theme.FAMILY, Font.PLAIN, 11));
        roleLabel.setForeground(new Color(0x7A8DA0));

        textCol.add(nameLabel);
        textCol.add(roleLabel);

        userBlock.add(avatar);
        userBlock.add(textCol);
        return userBlock;
    }

    private String fetchOwnerName() {
        String fallback = (userId != null && !userId.trim().isEmpty()) ? userId : "Owner";
        if (conn == null || userId == null || userId.trim().isEmpty()) {
            return fallback;
        }
        String sql = "SELECT First_Name, Last_Name FROM Owner WHERE Owner_ID = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("First_Name") + " " + rs.getString("Last_Name");
                }
            }
        } catch (SQLException ignored) {
        }
        return fallback;
    }

    private String computeInitials(String name) {
        String[] parts = name.trim().split("\\s+");
        if (parts.length >= 2) {
            return ("" + parts[0].charAt(0) + parts[1].charAt(0)).toUpperCase();
        }
        return name.isEmpty() ? "O" : name.substring(0, 1).toUpperCase();
    }

    private JPanel buildContentArea(String brand, String model, String color, String price, String availability, String vehicleType) {
        JPanel content = new JPanel(new BorderLayout());
        content.setBackground(Theme.BACKGROUND);
        content.setBorder(new EmptyBorder(22, 26, 22, 26));

        content.add(buildHeader(), BorderLayout.NORTH);
        content.add(buildFormCard(brand, model, color, price, availability, vehicleType), BorderLayout.CENTER);
        return content;
    }

    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.setBorder(new EmptyBorder(0, 0, 18, 0));

        JPanel titleBox = new JPanel();
        titleBox.setLayout(new BoxLayout(titleBox, BoxLayout.Y_AXIS));
        titleBox.setOpaque(false);

        boolean isEdit = editingVehicleId != null;
        JPanel titleRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        titleRow.setOpaque(false);
        titleRow.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel titleIcon = loadIconLabel("images/icons/car-navy.png", 24, 18);
        JLabel title = new JLabel(isEdit ? "Edit Vehicle" : "Add Vehicle");
        title.setFont(new Font(Theme.FAMILY, Font.BOLD, 24));
        title.setForeground(Theme.NAVY);

        titleRow.add(titleIcon);
        titleRow.add(title);

        JLabel subtitle = new JLabel(isEdit ? "Update your vehicle details." : "Put another car up for rent.");
        subtitle.setFont(new Font(Theme.FAMILY, Font.PLAIN, 13));
        subtitle.setForeground(Theme.SUBTITLE);
        subtitle.setBorder(new EmptyBorder(4, 0, 0, 0));
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        titleBox.add(titleRow);
        titleBox.add(subtitle);
        header.add(titleBox, BorderLayout.WEST);

        return header;
    }

    private JPanel buildFormCard(String brand, String model, String color, String price, String availability, String vehicleType) {
        JPanel card = createRoundedPanel(Color.WHITE, Theme.CARD_BORDER, 14);
        card.setLayout(new BorderLayout(28, 16));
        card.setBorder(new EmptyBorder(20, 24, 20, 24));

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

        priceField = new JTextField(price != null ? price : "");
        priceField.setFont(new Font(Theme.FAMILY, Font.PLAIN, 13));
        priceField.setForeground(Theme.NAVY);
        priceField.setBorder(BorderFactory.createEmptyBorder());
        priceField.setOpaque(false);

        JPanel priceWrap = new JPanel(new BorderLayout(8, 0));
        priceWrap.setBackground(Color.WHITE);
        priceWrap.setPreferredSize(new Dimension(0, 36));
        priceWrap.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.CARD_BORDER, 1, true),
                new EmptyBorder(4, 12, 4, 12)
        ));
        JLabel perDayHint = new JLabel("EGP / day");
        perDayHint.setFont(new Font(Theme.FAMILY, Font.PLAIN, 12));
        perDayHint.setForeground(Theme.SUBTITLE);
        priceWrap.add(priceField, BorderLayout.CENTER);
        priceWrap.add(perDayHint, BorderLayout.EAST);

        availabilityCombo = new JComboBox<>(new String[]{"Available", "Rented", "Maintenance"});
        availabilityCombo.setFont(new Font(Theme.FAMILY, Font.PLAIN, 13));
        availabilityCombo.setBackground(Color.WHITE);
        availabilityCombo.setPreferredSize(new Dimension(0, 36));
        if (availability != null && (availability.equals("Available") || availability.equals("Rented") || availability.equals("Maintenance"))) {
            availabilityCombo.setSelectedItem(availability);
        }

        vehicleTypeCombo = new JComboBox<>(new String[]{"Car", "Motorcycle", "Scooter", "Bicycle"});
        vehicleTypeCombo.setFont(new Font(Theme.FAMILY, Font.PLAIN, 13));
        vehicleTypeCombo.setBackground(Color.WHITE);
        vehicleTypeCombo.setPreferredSize(new Dimension(0, 36));
        if (vehicleType != null && (vehicleType.equals("Car") || vehicleType.equals("Motorcycle") || vehicleType.equals("Scooter") || vehicleType.equals("Bicycle"))) {
            vehicleTypeCombo.setSelectedItem(vehicleType);
        }

        int row = 0;
        addFieldRow(fieldsPanel, gbc, row++, "BRAND", brandField);
        addFieldRow(fieldsPanel, gbc, row++, "MODEL", modelField);
        addFieldRow(fieldsPanel, gbc, row++, "COLOR", colorField);
        addFieldRow(fieldsPanel, gbc, row++, "PRICE PER DAY", priceWrap);
        addFieldRow(fieldsPanel, gbc, row++, "AVAILABILITY", availabilityCombo);
        addFieldRow(fieldsPanel, gbc, row, "VEHICLE TYPE", vehicleTypeCombo);

        JPanel photoPanel = buildPhotoPanel();

        JPanel centerSplit = new JPanel(new GridLayout(1, 2, 28, 0));
        centerSplit.setOpaque(false);
        centerSplit.add(fieldsPanel);
        centerSplit.add(photoPanel);

        JPanel actionsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
        actionsPanel.setOpaque(false);

        JButton cancelBtn = createOutlinedButton("Cancel", Theme.NAVY, 100, 34);
        cancelBtn.addActionListener(e -> App.open(new OwnerVehiclesPanel(conn, userId)));

        JButton saveBtn = createPrimaryButton("Save vehicle", 136, 34);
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
        photoPreviewLabel.setPreferredSize(new Dimension(280, 200));
        photoPreviewLabel.setBorder(BorderFactory.createLineBorder(Theme.CARD_BORDER, 1, true));
        photoPreviewLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        photoPreviewLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                choosePhoto();
            }
        });

        photoPathLabel = new JLabel(selectedImagePath.isEmpty() ? "No file selected" : new File(selectedImagePath).getName());
        photoPathLabel.setFont(new Font(Theme.FAMILY, Font.PLAIN, 12));
        photoPathLabel.setForeground(Theme.SUBTITLE);

        JButton chooseBtn = createOutlinedButton("Choose Photo", Theme.NAVY, 110, 30);
        chooseBtn.setFont(new Font(Theme.FAMILY, Font.PLAIN, 12));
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
            photoPreviewLabel.setText("Click to choose vehicle photo");
            return;
        }
        ImageIcon raw = new ImageIcon(path);
        Image scaled = raw.getImage().getScaledInstance(280, 200, Image.SCALE_SMOOTH);
        photoPreviewLabel.setText("");
        photoPreviewLabel.setIcon(new ImageIcon(scaled));
    }

    private JTextField createTextField(String initialValue) {
        JTextField field = new JTextField(initialValue != null ? initialValue : "");
        field.setFont(new Font(Theme.FAMILY, Font.PLAIN, 13));
        field.setForeground(Theme.NAVY);
        field.setPreferredSize(new Dimension(0, 36));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.CARD_BORDER, 1, true),
                new EmptyBorder(6, 12, 6, 12)
        ));
        return field;
    }

    private void addFieldRow(JPanel panel, GridBagConstraints gbc, int row, String labelText, JComponent input) {
        gbc.gridy = row * 2;
        gbc.insets = new Insets(row == 0 ? 0 : 10, 0, 4, 0);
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

        BigDecimal price;
        try {
            price = new BigDecimal(priceText);
            if (price.compareTo(BigDecimal.ZERO) <= 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Price per day must be a valid number greater than 0.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        if (conn == null) {
            JOptionPane.showMessageDialog(this, "Database connection is not available.", "Database Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            boolean vehicleIdComputed = isColumnComputed("Vehicle", "Vehicle_ID");
            boolean hasVehicleType = columnExists("Vehicle", "Vehicle_Type");
            boolean hasImagePath = columnExists("Vehicle", "Image_Path");
            boolean imagePathComputed = hasImagePath && isColumnComputed("Vehicle", "Image_Path");

            if (editingVehicleId == null) {
                String generatedVehicleId = null;
                StringBuilder cols = new StringBuilder();
                StringBuilder vals = new StringBuilder();
                java.util.List<Object> params = new java.util.ArrayList<>();

                if (!vehicleIdComputed) {
                    generatedVehicleId = generateNextVehicleId();
                    cols.append("Vehicle_ID, ");
                    vals.append("?, ");
                    params.add(generatedVehicleId);
                }
                cols.append("owner_id, Brand, Color, Availability, Price_Per_Day, Model");
                vals.append("?, ?, ?, ?, ?, ?");
                params.add(userId);
                params.add(brand);
                params.add(color);
                params.add(availability);
                params.add(price);
                params.add(model);

                String vehicleType = (String) vehicleTypeCombo.getSelectedItem();
                if (hasVehicleType) {
                    cols.append(", Vehicle_Type");
                    vals.append(", ?");
                    params.add(vehicleType);
                }
                if (hasImagePath && !imagePathComputed) {
                    String fallbackPath = selectedImagePath.isEmpty() ? "images/cars/V001.png" : selectedImagePath;
                    if (fallbackPath.length() > 100) {
                        fallbackPath = fallbackPath.substring(0, 100);
                    }
                    cols.append(", Image_Path");
                    vals.append(", ?");
                    params.add(fallbackPath);
                }

                String sql = "INSERT INTO Vehicle (" + cols + ") VALUES (" + vals + ")";
                try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                    for (int i = 0; i < params.size(); i++) {
                        ps.setObject(i + 1, params.get(i));
                    }
                    ps.executeUpdate();
                    if (generatedVehicleId == null) {
                        try (ResultSet keys = ps.getGeneratedKeys()) {
                            if (keys.next()) {
                                generatedVehicleId = "V" + keys.getLong(1);
                            }
                        }
                    }
                }
                saveSelectedImageForVehicle(generatedVehicleId);
                JOptionPane.showMessageDialog(this, "Vehicle added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                StringBuilder sql = new StringBuilder("UPDATE Vehicle SET Brand = ?, Model = ?, Color = ?, Price_Per_Day = ?, Availability = ?");
                java.util.List<Object> params = new java.util.ArrayList<>();
                params.add(brand);
                params.add(model);
                params.add(color);
                params.add(price);
                params.add(availability);

                if (hasVehicleType) {
                    sql.append(", Vehicle_Type = ?");
                    params.add((String) vehicleTypeCombo.getSelectedItem());
                }
                if (hasImagePath && !imagePathComputed && !selectedImagePath.isEmpty()) {
                    String pathVal = selectedImagePath.length() > 100 ? selectedImagePath.substring(0, 100) : selectedImagePath;
                    sql.append(", Image_Path = ?");
                    params.add(pathVal);
                }
                sql.append(" WHERE Vehicle_ID = ? AND owner_id = ?");
                params.add(editingVehicleId);
                params.add(userId);

                try (PreparedStatement ps = conn.prepareStatement(sql.toString())) {
                    for (int i = 0; i < params.size(); i++) {
                        ps.setObject(i + 1, params.get(i));
                    }
                    ps.executeUpdate();
                }
                saveSelectedImageForVehicle(editingVehicleId);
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

    private void saveSelectedImageForVehicle(String vehicleId) {
        if (vehicleId == null || vehicleId.isEmpty() || selectedImagePath == null || selectedImagePath.trim().isEmpty()) {
            return;
        }
        File source = new File(selectedImagePath);
        if (!source.exists()) {
            return;
        }
        try {
            BufferedImage img = ImageIO.read(source);
            if (img == null) {
                return;
            }
            File dir = new File("images/vehicles");
            if (!dir.exists()) {
                dir.mkdirs();
            }
            File dest = new File(dir, vehicleId + ".png");
            ImageIO.write(img, "png", dest);
        } catch (IOException ignored) {
        }
    }

    private boolean columnExists(String tableName, String columnName) {
        String sql = "SELECT 1 FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_NAME = ? AND COLUMN_NAME = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tableName);
            ps.setString(2, columnName);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException ex) {
            return false;
        }
    }

    private boolean isColumnComputed(String tableName, String columnName) {
        String sql = "SELECT COLUMNPROPERTY(OBJECT_ID(?), ?, 'IsComputed')";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tableName);
            ps.setString(2, columnName);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt(1) == 1;
            }
        } catch (SQLException ex) {
            return false;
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

    private JButton createPrimaryButton(String text, int w, int h) {
        JButton btn = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Theme.NAVY);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setFont(new Font(Theme.FAMILY, Font.BOLD, 13));
        btn.setForeground(Color.WHITE);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setPreferredSize(new Dimension(w, h));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private JButton createOutlinedButton(String text, Color fg, int w, int h) {
        JButton btn = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Color.WHITE);
                g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 10, 10);
                g2.setColor(Theme.CARD_BORDER);
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 10, 10);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setFont(new Font(Theme.FAMILY, Font.BOLD, 12));
        btn.setForeground(fg);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setPreferredSize(new Dimension(w, h));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private JPanel createRoundedPanel(Color bg, Color border, int radius) {
        return new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(bg);
                g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);
                g2.setColor(border);
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);
                g2.dispose();
                super.paintComponent(g);
            }

            {
                setOpaque(false);
            }
        };
    }

    private JButton createCircleIconButton(String iconPath, int size) {
        JButton btn = new JButton() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(0x1E3554));
                g2.fillOval(0, 0, getWidth(), getHeight());
                g2.dispose();
                super.paintComponent(g);
            }
        };
        File f = new File(iconPath);
        if (f.exists()) {
            ImageIcon icon = new ImageIcon(iconPath);
            Image scaled = icon.getImage().getScaledInstance(16, 16, Image.SCALE_SMOOTH);
            btn.setIcon(new ImageIcon(scaled));
        } else {
            btn.setText("U");
            btn.setForeground(Color.WHITE);
        }
        btn.setPreferredSize(new Dimension(size, size));
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private JLabel loadIconLabel(String path, int w, int h) {
        JLabel label = new JLabel();
        File f = new File(path);
        if (f.exists()) {
            ImageIcon icon = new ImageIcon(path);
            Image scaled = icon.getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
            label.setIcon(new ImageIcon(scaled));
        }
        return label;
    }
}
