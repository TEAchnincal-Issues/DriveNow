package ui.screens;

import ui.App;
import ui.Theme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class OwnerVehiclesPanel extends JPanel {

    private final Connection conn;
    private final String userId;
    private JPanel listContainer;

    public OwnerVehiclesPanel(Connection conn, String userId) {
        this.conn = conn;
        this.userId = userId;

        setLayout(new BorderLayout());
        setBackground(Theme.BACKGROUND);

        add(buildTopBar(), BorderLayout.NORTH);
        add(buildSidebar(), BorderLayout.WEST);
        add(buildContentArea(), BorderLayout.CENTER);

        loadVehicles();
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

    private JPanel buildContentArea() {
        JPanel content = new JPanel(new BorderLayout());
        content.setBackground(Theme.BACKGROUND);
        content.setBorder(new EmptyBorder(22, 26, 22, 26));

        content.add(buildHeader(), BorderLayout.NORTH);
        content.add(buildContentCard(), BorderLayout.CENTER);
        return content;
    }

    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.setBorder(new EmptyBorder(0, 0, 18, 0));

        JPanel titleBox = new JPanel();
        titleBox.setLayout(new BoxLayout(titleBox, BoxLayout.Y_AXIS));
        titleBox.setOpaque(false);

        JPanel titleRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        titleRow.setOpaque(false);
        titleRow.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel titleIcon = loadIconLabel("images/icons/car-navy.png", 24, 18);
        JLabel title = new JLabel("Manage Vehicles");
        title.setFont(new Font(Theme.FAMILY, Font.BOLD, 24));
        title.setForeground(Theme.NAVY);

        titleRow.add(titleIcon);
        titleRow.add(title);

        JLabel subtitle = new JLabel("The cars you rent out, and what they cost.");
        subtitle.setFont(new Font(Theme.FAMILY, Font.PLAIN, 13));
        subtitle.setForeground(Theme.SUBTITLE);
        subtitle.setBorder(new EmptyBorder(4, 0, 0, 0));
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        titleBox.add(titleRow);
        titleBox.add(subtitle);

        JButton addBtn = createPrimaryButton("Add vehicle", 130, 34);
        addBtn.addActionListener(e -> App.open(new AddVehiclePanel(conn, userId)));

        JPanel btnWrapper = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 4));
        btnWrapper.setOpaque(false);
        btnWrapper.add(addBtn);

        header.add(titleBox, BorderLayout.WEST);
        header.add(btnWrapper, BorderLayout.EAST);

        return header;
    }

    private JPanel buildContentCard() {
        JPanel card = createRoundedPanel(Color.WHITE, Theme.CARD_BORDER, 14);
        card.setLayout(new BorderLayout());
        card.setBorder(new EmptyBorder(16, 20, 16, 20));

        JPanel tableHeader = new JPanel(new GridBagLayout());
        tableHeader.setOpaque(false);
        tableHeader.setBorder(new EmptyBorder(0, 8, 12, 8));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridy = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.weightx = 0.50;
        tableHeader.add(createColumnHeader("VEHICLE"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.16;
        tableHeader.add(createColumnHeader("STATUS"), gbc);

        gbc.gridx = 2;
        gbc.weightx = 0.16;
        tableHeader.add(createColumnHeader("BOOKINGS"), gbc);

        gbc.gridx = 3;
        gbc.weightx = 0.18;
        tableHeader.add(new JLabel(""), gbc);

        listContainer = new JPanel();
        listContainer.setLayout(new BoxLayout(listContainer, BoxLayout.Y_AXIS));
        listContainer.setOpaque(false);

        JScrollPane scrollPane = new JScrollPane(listContainer);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getViewport().setBackground(Color.WHITE);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        card.add(tableHeader, BorderLayout.NORTH);
        card.add(scrollPane, BorderLayout.CENTER);

        return card;
    }

    private JLabel createColumnHeader(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font(Theme.FAMILY, Font.BOLD, 11));
        label.setForeground(Theme.SUBTITLE);
        return label;
    }

    public void loadVehicles() {
        listContainer.removeAll();
        List<VehicleRow> vehicles = fetchVehicles();

        if (vehicles.isEmpty()) {
            JLabel empty = new JLabel("No vehicles found. Click 'Add vehicle' to list your first car.");
            empty.setFont(new Font(Theme.FAMILY, Font.PLAIN, 14));
            empty.setForeground(Theme.SUBTITLE);
            empty.setBorder(new EmptyBorder(32, 12, 32, 12));
            listContainer.add(empty);
        } else {
            for (VehicleRow v : vehicles) {
                listContainer.add(buildVehicleRow(v));
                listContainer.add(Box.createVerticalStrut(10));
            }
        }

        listContainer.revalidate();
        listContainer.repaint();
    }

    private List<VehicleRow> fetchVehicles() {
        List<VehicleRow> list = new ArrayList<>();
        if (conn == null) {
            list.add(new VehicleRow("V011", "Toyota", "Corolla", "White", BigDecimal.valueOf(50), "Available", "Car", 12, "images/cars/V011.png"));
            list.add(new VehicleRow("V005", "BMW", "320i", "Red", BigDecimal.valueOf(80), "Rented", "Car", 8, "images/cars/V005.png"));
            list.add(new VehicleRow("V007", "Mercedes", "C-Class", "Silver", BigDecimal.valueOf(90), "Available", "Car", 5, "images/cars/V007.png"));
            return list;
        }

        boolean hasImagePath = columnExists("Vehicle", "Image_Path");
        boolean hasVehicleType = columnExists("Vehicle", "Vehicle_Type");
        String imageSelect = hasImagePath ? "v.Image_Path" : "'' AS Image_Path";
        String typeSelect = hasVehicleType ? "v.Vehicle_Type" : "'Car' AS Vehicle_Type";
        String imageGroup = hasImagePath ? ", v.Image_Path" : "";
        String typeGroup = hasVehicleType ? ", v.Vehicle_Type" : "";

        String sql = "SELECT v.Vehicle_ID, v.Brand, v.Model, v.Color, v.Price_Per_Day, v.Availability, "
                + typeSelect + ", " + imageSelect + ", COUNT(b.Booking_ID) AS booking_count "
                + "FROM Vehicle v "
                + "LEFT JOIN BOOKING b ON v.Vehicle_ID = b.vehicle_id "
                + "WHERE v.owner_id = ? "
                + "GROUP BY v.Vehicle_ID, v.Brand, v.Model, v.Color, v.Price_Per_Day, v.Availability" + typeGroup + imageGroup + " "
                + "ORDER BY v.Vehicle_ID";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new VehicleRow(
                            rs.getString("Vehicle_ID"),
                            rs.getString("Brand"),
                            rs.getString("Model"),
                            rs.getString("Color"),
                            rs.getBigDecimal("Price_Per_Day"),
                            rs.getString("Availability"),
                            rs.getString("Vehicle_Type"),
                            rs.getInt("booking_count"),
                            rs.getString("Image_Path")
                    ));
                }
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Failed to load vehicles: " + ex.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
        return list;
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

    private JPanel buildVehicleRow(VehicleRow v) {
        JPanel row = createRoundedPanel(Color.WHITE, Theme.CARD_BORDER, 12);
        row.setLayout(new GridBagLayout());
        row.setBorder(new EmptyBorder(14, 14, 14, 14));
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 84));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridy = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.CENTER;

        JPanel infoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 14, 0));
        infoPanel.setOpaque(false);

        JLabel imgLabel = createThumbnail(v.imagePath, v.vehicleId);
        infoPanel.add(imgLabel);

        JPanel textCol = new JPanel();
        textCol.setLayout(new BoxLayout(textCol, BoxLayout.Y_AXIS));
        textCol.setOpaque(false);

        JLabel nameLabel = new JLabel(v.brand + " " + v.model);
        nameLabel.setFont(new Font(Theme.FAMILY, Font.BOLD, 16));
        nameLabel.setForeground(Theme.NAVY);

        JLabel priceLabel = new JLabel(formatPrice(v.pricePerDay) + " EGP / day");
        priceLabel.setFont(new Font(Theme.FAMILY, Font.PLAIN, 12));
        priceLabel.setForeground(Theme.SUBTITLE);
        priceLabel.setBorder(new EmptyBorder(3, 0, 0, 0));

        textCol.add(nameLabel);
        textCol.add(priceLabel);
        infoPanel.add(textCol);

        gbc.gridx = 0;
        gbc.weightx = 0.50;
        row.add(infoPanel, gbc);

        JPanel statusWrap = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        statusWrap.setOpaque(false);
        statusWrap.add(createStatusBadge(v.availability));
        gbc.gridx = 1;
        gbc.weightx = 0.16;
        row.add(statusWrap, gbc);

        JLabel bookingsLabel = new JLabel(v.bookings + (v.bookings == 1 ? " booking" : " bookings"));
        bookingsLabel.setFont(new Font(Theme.FAMILY, Font.PLAIN, 13));
        bookingsLabel.setForeground(Theme.SUBTITLE);
        gbc.gridx = 2;
        gbc.weightx = 0.16;
        row.add(bookingsLabel, gbc);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        actions.setOpaque(false);

        JButton editBtn = createOutlinedButton("Edit", Theme.NAVY, 72, 34);
        editBtn.addActionListener(e -> App.open(new AddVehiclePanel(
                conn,
                userId,
                v.vehicleId,
                v.brand,
                v.model,
                v.color,
                formatPrice(v.pricePerDay),
                v.availability,
                v.vehicleType,
                v.imagePath
        )));

        JButton removeBtn = createOutlinedButton("Remove", new Color(0xC62828), 82, 34);
        removeBtn.addActionListener(e -> onRemoveVehicle(v));

        actions.add(editBtn);
        actions.add(removeBtn);

        gbc.gridx = 3;
        gbc.weightx = 0.18;
        row.add(actions, gbc);

        return row;
    }

    private JLabel createThumbnail(String imagePath, String vehicleId) {
        JLabel label = new JLabel("No Image", SwingConstants.CENTER);
        label.setPreferredSize(new Dimension(78, 52));
        label.setOpaque(true);
        label.setBackground(Theme.BACKGROUND);
        label.setForeground(Theme.SUBTITLE);
        label.setFont(new Font(Theme.FAMILY, Font.PLAIN, 10));
        label.setBorder(BorderFactory.createLineBorder(Theme.CARD_BORDER, 1, true));

        String resolved = resolveImageFile(imagePath, vehicleId);
        if (resolved != null) {
            ImageIcon icon = new ImageIcon(resolved);
            Image scaled = icon.getImage().getScaledInstance(78, 52, Image.SCALE_SMOOTH);
            label.setText("");
            label.setIcon(new ImageIcon(scaled));
        }
        return label;
    }

    private String resolveImageFile(String imagePath, String vehicleId) {
        if (imagePath != null && !imagePath.trim().isEmpty()) {
            File f = new File(imagePath);
            if (f.exists()) {
                return f.getPath();
            }
        }
        if (vehicleId != null && !vehicleId.trim().isEmpty()) {
            File vehFile = new File("images/vehicles/" + vehicleId + ".png");
            if (vehFile.exists()) {
                return vehFile.getPath();
            }
            File f = new File("images/cars/" + vehicleId + ".png");
            if (f.exists()) {
                return f.getPath();
            }
            if (vehicleId.startsWith("V") && vehicleId.length() > 1) {
                try {
                    int num = Integer.parseInt(vehicleId.substring(1));
                    File padded = new File(String.format("images/cars/V%03d.png", num));
                    if (padded.exists()) {
                        return padded.getPath();
                    }
                } catch (NumberFormatException ignored) {
                }
            }
        }
        return null;
    }

    private JLabel createStatusBadge(String status) {
        Color bg;
        Color fg;
        if ("Available".equalsIgnoreCase(status)) {
            bg = new Color(0xE8F5E9);
            fg = new Color(0x2E7D32);
        } else if ("Rented".equalsIgnoreCase(status)) {
            bg = new Color(0xE3F2FD);
            fg = Theme.SELECTED;
        } else {
            bg = new Color(0xFFF3E0);
            fg = new Color(0xEF6C00);
        }

        JLabel badge = new JLabel(status) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(bg);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        badge.setFont(new Font(Theme.FAMILY, Font.BOLD, 11));
        badge.setForeground(fg);
        badge.setBorder(new EmptyBorder(4, 12, 4, 12));
        return badge;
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

    private void onRemoveVehicle(VehicleRow v) {
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to remove " + v.brand + " " + v.model + "?",
                "Confirm Removal",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        if (conn == null) {
            JOptionPane.showMessageDialog(this, "Database connection is not available.", "Database Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String sql = "DELETE FROM Vehicle WHERE Vehicle_ID = ? AND owner_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, v.vehicleId);
            ps.setString(2, userId);
            int affected = ps.executeUpdate();
            if (affected > 0) {
                JOptionPane.showMessageDialog(this, "Vehicle removed successfully.", "Removed", JOptionPane.INFORMATION_MESSAGE);
                loadVehicles();
            } else {
                JOptionPane.showMessageDialog(this, "Vehicle could not be removed.", "Error", JOptionPane.WARNING_MESSAGE);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Cannot remove vehicle (it may have existing bookings): " + ex.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private String formatPrice(BigDecimal price) {
        if (price == null) {
            return "0";
        }
        BigDecimal stripped = price.stripTrailingZeros();
        return stripped.scale() <= 0 ? stripped.toPlainString() : stripped.toPlainString();
    }

    private static class VehicleRow {
        final String vehicleId;
        final String brand;
        final String model;
        final String color;
        final BigDecimal pricePerDay;
        final String availability;
        final String vehicleType;
        final int bookings;
        final String imagePath;

        VehicleRow(String vehicleId, String brand, String model, String color,
                   BigDecimal pricePerDay, String availability, String vehicleType, int bookings, String imagePath) {
            this.vehicleId = vehicleId;
            this.brand = brand;
            this.model = model;
            this.color = color;
            this.pricePerDay = pricePerDay;
            this.availability = availability;
            this.vehicleType = vehicleType;
            this.bookings = bookings;
            this.imagePath = imagePath;
        }
    }
}
