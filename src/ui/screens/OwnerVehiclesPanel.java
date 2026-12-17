package ui.screens;

import ui.App;
import ui.Theme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.File;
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
        setBorder(new EmptyBorder(22, 26, 22, 26));

        add(buildHeader(), BorderLayout.NORTH);
        add(buildContentCard(), BorderLayout.CENTER);

        loadVehicles();
    }

    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.setBorder(new EmptyBorder(0, 0, 18, 0));

        JPanel titleBox = new JPanel();
        titleBox.setLayout(new BoxLayout(titleBox, BoxLayout.Y_AXIS));
        titleBox.setOpaque(false);

        JLabel title = new JLabel("Manage Vehicles");
        title.setFont(new Font(Theme.FAMILY, Font.BOLD, 24));
        title.setForeground(Theme.NAVY);

        JLabel subtitle = new JLabel("The cars you rent out, and what they cost.");
        subtitle.setFont(new Font(Theme.FAMILY, Font.PLAIN, 13));
        subtitle.setForeground(Theme.SUBTITLE);
        subtitle.setBorder(new EmptyBorder(4, 0, 0, 0));

        titleBox.add(title);
        titleBox.add(subtitle);

        JButton addBtn = new JButton("Add vehicle");
        addBtn.setFont(new Font(Theme.FAMILY, Font.BOLD, 13));
        addBtn.setForeground(Color.WHITE);
        addBtn.setBackground(Theme.NAVY);
        addBtn.setFocusPainted(false);
        addBtn.setPreferredSize(new Dimension(130, 34));
        addBtn.setBorder(BorderFactory.createEmptyBorder());
        addBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        addBtn.addActionListener(e -> App.open(new AddVehiclePanel(conn, userId)));

        JPanel btnWrapper = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        btnWrapper.setOpaque(false);
        btnWrapper.add(addBtn);

        header.add(titleBox, BorderLayout.WEST);
        header.add(btnWrapper, BorderLayout.EAST);

        return header;
    }

    private JPanel buildContentCard() {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.CARD_BORDER, 1, true),
                new EmptyBorder(16, 20, 16, 20)
        ));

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
            list.add(new VehicleRow("V001", "Toyota", "Corolla", "White", 50, "Available", 12, "images/cars/V011.png"));
            list.add(new VehicleRow("V002", "BMW", "320i", "Red", 80, "Rented", 8, "images/cars/V005.png"));
            list.add(new VehicleRow("V003", "Mercedes", "C-Class", "Silver", 90, "Available", 5, "images/cars/V007.png"));
            return list;
        }

        String sql = "SELECT v.Vehicle_ID, v.Brand, v.Model, v.Color, v.Price_Per_Day, v.Availability, v.Image_Path, "
                + "COUNT(b.Booking_ID) AS booking_count "
                + "FROM Vehicle v "
                + "LEFT JOIN BOOKING b ON v.Vehicle_ID = b.vehicle_id "
                + "WHERE v.owner_id = ? "
                + "GROUP BY v.Vehicle_ID, v.Brand, v.Model, v.Color, v.Price_Per_Day, v.Availability, v.Image_Path "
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
                            rs.getBigDecimal("Price_Per_Day").intValue(),
                            rs.getString("Availability"),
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

    private JPanel buildVehicleRow(VehicleRow v) {
        JPanel row = new JPanel(new GridBagLayout());
        row.setBackground(Color.WHITE);
        row.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.CARD_BORDER, 1, true),
                new EmptyBorder(14, 14, 14, 14)
        ));
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 84));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridy = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.CENTER;

        // Vehicle info (Image + Brand Model + Price)
        JPanel infoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 14, 0));
        infoPanel.setOpaque(false);

        JLabel imgLabel = createThumbnail(v.imagePath);
        infoPanel.add(imgLabel);

        JPanel textCol = new JPanel();
        textCol.setLayout(new BoxLayout(textCol, BoxLayout.Y_AXIS));
        textCol.setOpaque(false);

        JLabel nameLabel = new JLabel(v.brand + " " + v.model);
        nameLabel.setFont(new Font(Theme.FAMILY, Font.BOLD, 16));
        nameLabel.setForeground(Theme.NAVY);

        JLabel priceLabel = new JLabel("$" + v.pricePerDay + " / day");
        priceLabel.setFont(new Font(Theme.FAMILY, Font.PLAIN, 12));
        priceLabel.setForeground(Theme.SUBTITLE);
        priceLabel.setBorder(new EmptyBorder(3, 0, 0, 0));

        textCol.add(nameLabel);
        textCol.add(priceLabel);
        infoPanel.add(textCol);

        gbc.gridx = 0;
        gbc.weightx = 0.50;
        row.add(infoPanel, gbc);

        // Status badge
        JPanel statusWrap = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        statusWrap.setOpaque(false);
        statusWrap.add(createStatusBadge(v.availability));
        gbc.gridx = 1;
        gbc.weightx = 0.16;
        row.add(statusWrap, gbc);

        // Bookings count
        JLabel bookingsLabel = new JLabel(v.bookings + (v.bookings == 1 ? " booking" : " bookings"));
        bookingsLabel.setFont(new Font(Theme.FAMILY, Font.PLAIN, 13));
        bookingsLabel.setForeground(Theme.SUBTITLE);
        gbc.gridx = 2;
        gbc.weightx = 0.16;
        row.add(bookingsLabel, gbc);

        // Action buttons
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        actions.setOpaque(false);

        JButton editBtn = createActionButton("Edit", Theme.NAVY);
        editBtn.addActionListener(e -> App.open(new AddVehiclePanel(
                conn,
                userId,
                v.vehicleId,
                v.brand,
                v.model,
                v.color,
                String.valueOf(v.pricePerDay),
                v.availability,
                v.imagePath
        )));

        JButton removeBtn = createActionButton("Remove", new Color(0xC62828));
        removeBtn.addActionListener(e -> onRemoveVehicle(v));

        actions.add(editBtn);
        actions.add(removeBtn);

        gbc.gridx = 3;
        gbc.weightx = 0.18;
        row.add(actions, gbc);

        return row;
    }

    private JLabel createThumbnail(String imagePath) {
        JLabel label = new JLabel("No Image", SwingConstants.CENTER);
        label.setPreferredSize(new Dimension(78, 52));
        label.setOpaque(true);
        label.setBackground(Theme.BACKGROUND);
        label.setForeground(Theme.SUBTITLE);
        label.setFont(new Font(Theme.FAMILY, Font.PLAIN, 10));
        label.setBorder(BorderFactory.createLineBorder(Theme.CARD_BORDER, 1, true));

        if (imagePath != null && !imagePath.trim().isEmpty()) {
            File f = new File(imagePath);
            if (f.exists()) {
                ImageIcon icon = new ImageIcon(imagePath);
                Image scaled = icon.getImage().getScaledInstance(78, 52, Image.SCALE_SMOOTH);
                label.setText("");
                label.setIcon(new ImageIcon(scaled));
            }
        }
        return label;
    }

    private JLabel createStatusBadge(String status) {
        JLabel badge = new JLabel(status);
        badge.setFont(new Font(Theme.FAMILY, Font.BOLD, 11));
        badge.setOpaque(true);
        badge.setBorder(new EmptyBorder(4, 10, 4, 10));

        if ("Available".equalsIgnoreCase(status)) {
            badge.setBackground(new Color(0xE8F5E9));
            badge.setForeground(new Color(0x2E7D32));
        } else if ("Rented".equalsIgnoreCase(status)) {
            badge.setBackground(new Color(0xE3F2FD));
            badge.setForeground(Theme.SELECTED);
        } else {
            badge.setBackground(new Color(0xFFF3E0));
            badge.setForeground(new Color(0xEF6C00));
        }
        return badge;
    }

    private JButton createActionButton(String text, Color fg) {
        JButton btn = new JButton(text);
        btn.setFont(new Font(Theme.FAMILY, Font.BOLD, 12));
        btn.setForeground(fg);
        btn.setBackground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setPreferredSize(new Dimension(76, 34));
        btn.setBorder(BorderFactory.createLineBorder(Theme.CARD_BORDER, 1, true));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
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

    private static class VehicleRow {
        final String vehicleId;
        final String brand;
        final String model;
        final String color;
        final int pricePerDay;
        final String availability;
        final int bookings;
        final String imagePath;

        VehicleRow(String vehicleId, String brand, String model, String color,
                   int pricePerDay, String availability, int bookings, String imagePath) {
            this.vehicleId = vehicleId;
            this.brand = brand;
            this.model = model;
            this.color = color;
            this.pricePerDay = pricePerDay;
            this.availability = availability;
            this.bookings = bookings;
            this.imagePath = imagePath;
        }
    }
}
