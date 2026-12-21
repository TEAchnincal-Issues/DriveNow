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
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.LinkedHashMap;
import java.util.Map;

public class BookingRequestsPanel extends JPanel {

    private static final String STATUS_CANCELLED = "Cancelled";

    private final Connection conn;
    private final String ownerId;

    private String currentFilter = "Pending";
    private final Map<String, JButton> filterButtons = new LinkedHashMap<>();
    private JPanel listContainer;

    public BookingRequestsPanel(Connection conn, String ownerId) {
        this.conn = conn;
        this.ownerId = ownerId;

        setLayout(new BorderLayout());
        setBackground(Theme.NAVY);

        add(buildTopBar(), BorderLayout.NORTH);
        add(buildSidebar(), BorderLayout.WEST);
        add(buildContentArea(), BorderLayout.CENTER);

        loadRequests();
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
        avatarBtn.addActionListener(e -> App.open(new ProfilePanel(conn, ownerId)));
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
                () -> App.open(new ProfilePanel(conn, ownerId))));
        navGroup.add(Box.createVerticalStrut(8));
        navGroup.add(createNavItem("Manage Vehicles", "images/icons/car.png", false,
                () -> App.open(new OwnerVehiclesPanel(conn, ownerId))));
        navGroup.add(Box.createVerticalStrut(8));
        navGroup.add(createNavItem("Booking Requests", "images/icons/card.png", true,
                fetchPendingCount(), () -> App.open(new BookingRequestsPanel(conn, ownerId))));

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

    private JPanel buildContentArea() {
        JPanel content = new JPanel(new BorderLayout(0, 18)) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Theme.BACKGROUND);
                g2.fillRoundRect(0, 0, getWidth() + 24, getHeight() + 24, 24, 24);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        content.setOpaque(false);
        content.setBorder(new EmptyBorder(24, 28, 24, 28));

        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setOpaque(false);

        JPanel titleRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        titleRow.setOpaque(false);
        titleRow.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel titleIcon = loadIconLabel("images/icons/card.png", 22, 18);
        JLabel title = new JLabel("Booking Requests");
        title.setFont(new Font(Theme.FAMILY, Font.BOLD, 24));
        title.setForeground(Theme.NAVY);

        titleRow.add(titleIcon);
        titleRow.add(title);

        JLabel subtitle = new JLabel("People who want one of your cars. Approve or decline each one.");
        subtitle.setFont(new Font(Theme.FAMILY, Font.PLAIN, 13));
        subtitle.setForeground(Theme.SUBTITLE);
        subtitle.setBorder(new EmptyBorder(4, 2, 0, 0));
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        header.add(titleRow);
        header.add(subtitle);
        content.add(header, BorderLayout.NORTH);

        JPanel mainCard = new JPanel(new BorderLayout(0, 16));
        mainCard.setBackground(Color.WHITE);
        mainCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.CARD_BORDER, 1, true),
                new EmptyBorder(18, 20, 18, 20)
        ));

        JPanel filterBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        filterBar.setOpaque(false);

        String[] filters = {"Pending", "Approved", "Declined", "All"};
        for (String f : filters) {
            JButton btn = createFilterButton(f);
            filterButtons.put(f, btn);
            filterBar.add(btn);
        }
        updateFilterStyles();
        mainCard.add(filterBar, BorderLayout.NORTH);

        listContainer = new JPanel();
        listContainer.setLayout(new BoxLayout(listContainer, BoxLayout.Y_AXIS));
        listContainer.setBackground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(listContainer);
        scrollPane.setBorder(null);
        scrollPane.getViewport().setBackground(Color.WHITE);
        scrollPane.getVerticalScrollBar().setUnitIncrement(14);
        mainCard.add(scrollPane, BorderLayout.CENTER);

        content.add(mainCard, BorderLayout.CENTER);
        return content;
    }

    private JButton createFilterButton(String filterName) {
        JButton btn = new JButton(filterName);
        btn.setFont(new Font(Theme.FAMILY, Font.BOLD, 12));
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(7, 16, 7, 16));
        btn.addActionListener(e -> {
            currentFilter = filterName;
            updateFilterStyles();
            loadRequests();
        });
        return btn;
    }

    private void updateFilterStyles() {
        for (Map.Entry<String, JButton> entry : filterButtons.entrySet()) {
            boolean active = entry.getKey().equals(currentFilter);
            JButton btn = entry.getValue();
            if (active) {
                btn.setBackground(Theme.NAVY);
                btn.setForeground(Color.WHITE);
                btn.setBorder(new EmptyBorder(7, 16, 7, 16));
            } else {
                btn.setBackground(Color.WHITE);
                btn.setForeground(Theme.DARK_GRAY);
                btn.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(Theme.CARD_BORDER, 1, true),
                        new EmptyBorder(6, 15, 6, 15)
                ));
            }
        }
    }

    public void loadRequests() {
        listContainer.removeAll();

        if (conn == null) {
            showEmptyMessage("No database connection available.");
            return;
        }

        StringBuilder sql = new StringBuilder(
                "SELECT b.Booking_ID, b.vehicle_id, b.start_datetime, b.end_datetime, " +
                "b.booking_status, b.total_cost, u.First_Name, u.Last_Name, v.Brand, v.Model " +
                "FROM BOOKING b " +
                "INNER JOIN Vehicle v ON b.vehicle_id = v.Vehicle_ID " +
                "INNER JOIN [User] u ON b.user_id = u.User_ID " +
                "WHERE v.owner_id = ? "
        );

        String dbStatus = mapFilterToDbStatus(currentFilter);
        boolean isApprovedFilter = "Approved".equals(currentFilter);
        if (isApprovedFilter) {
            sql.append("AND b.booking_status IN ('Confirmed', 'Active', 'Completed') ");
        } else if (dbStatus != null) {
            sql.append("AND b.booking_status = ? ");
        }
        sql.append("ORDER BY b.Booking_Number DESC");

        int count = 0;
        try (PreparedStatement ps = conn.prepareStatement(sql.toString())) {
            ps.setString(1, ownerId);
            if (!isApprovedFilter && dbStatus != null) {
                ps.setString(2, dbStatus);
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String bookingId = rs.getString("Booking_ID");
                    String vehicleId = rs.getString("vehicle_id");
                    String customerName = rs.getString("First_Name") + " " + rs.getString("Last_Name");
                    String carName = rs.getString("Brand") + " " + rs.getString("Model");
                    Timestamp startTs = rs.getTimestamp("start_datetime");
                    Timestamp endTs = rs.getTimestamp("end_datetime");
                    String status = rs.getString("booking_status");
                    BigDecimal totalCost = rs.getBigDecimal("total_cost");

                    listContainer.add(buildRequestCard(
                            bookingId, vehicleId, customerName, carName, startTs, endTs, totalCost, status
                    ));
                    listContainer.add(Box.createVerticalStrut(10));
                    count++;
                }
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error loading booking requests: " + ex.getMessage(),
                    "Database Error", JOptionPane.ERROR_MESSAGE);
        }

        if (count == 0) {
            if ("Pending".equals(currentFilter)) {
                showEmptyMessage("No pending booking requests at the moment.");
            } else {
                showEmptyMessage("No booking requests found for \"" + currentFilter + "\".");
            }
        }

        listContainer.revalidate();
        listContainer.repaint();
    }

    private JPanel buildRequestCard(
            String bookingId,
            String vehicleId,
            String customerName,
            String carName,
            Timestamp startTs,
            Timestamp endTs,
            BigDecimal totalCost,
            String status
    ) {
        JPanel card = new JPanel(new BorderLayout(16, 0));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.CARD_BORDER, 1, true),
                new EmptyBorder(14, 16, 14, 16)
        ));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 76));

        JPanel leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 14, 0));
        leftPanel.setOpaque(false);

        String initials = computeInitials(customerName);
        JLabel avatar = new JLabel(initials, SwingConstants.CENTER) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(0xE8F0FE));
                g2.fillOval(0, 0, getWidth(), getHeight());
                g2.dispose();
                super.paintComponent(g);
            }
        };
        avatar.setPreferredSize(new Dimension(40, 40));
        avatar.setFont(new Font(Theme.FAMILY, Font.BOLD, 13));
        avatar.setForeground(Theme.SELECTED);

        JPanel infoCol = new JPanel();
        infoCol.setLayout(new BoxLayout(infoCol, BoxLayout.Y_AXIS));
        infoCol.setOpaque(false);

        JLabel nameLabel = new JLabel(customerName);
        nameLabel.setFont(new Font(Theme.FAMILY, Font.BOLD, 14));
        nameLabel.setForeground(Theme.NAVY);

        String dateRange = formatDateRange(startTs, endTs);
        JLabel detailsLabel = new JLabel(carName + "  ·  " + dateRange);
        detailsLabel.setFont(new Font(Theme.FAMILY, Font.PLAIN, 12));
        detailsLabel.setForeground(Theme.SUBTITLE);

        infoCol.add(nameLabel);
        infoCol.add(Box.createVerticalStrut(3));
        infoCol.add(detailsLabel);

        leftPanel.add(avatar);
        leftPanel.add(infoCol);

        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 4));
        rightPanel.setOpaque(false);

        String priceText = totalCost != null ? totalCost.stripTrailingZeros().toPlainString() + " EGP" : "0 EGP";
        JLabel priceLabel = new JLabel(priceText);
        priceLabel.setFont(new Font(Theme.FAMILY, Font.BOLD, 15));
        priceLabel.setForeground(Theme.NAVY);
        priceLabel.setBorder(new EmptyBorder(0, 0, 0, 10));
        rightPanel.add(priceLabel);

        if ("Pending".equalsIgnoreCase(status)) {
            JButton approveBtn = new JButton("Approve");
            approveBtn.setFont(new Font(Theme.FAMILY, Font.BOLD, 12));
            approveBtn.setBackground(Theme.NAVY);
            approveBtn.setForeground(Color.WHITE);
            approveBtn.setFocusPainted(false);
            approveBtn.setBorder(new EmptyBorder(8, 18, 8, 18));
            approveBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            approveBtn.addActionListener(e -> approveBooking(bookingId, vehicleId, startTs, endTs));

            JButton declineBtn = new JButton("Decline");
            declineBtn.setFont(new Font(Theme.FAMILY, Font.BOLD, 12));
            declineBtn.setBackground(Color.WHITE);
            declineBtn.setForeground(new Color(0xC62828));
            declineBtn.setFocusPainted(false);
            declineBtn.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(Theme.CARD_BORDER, 1, true),
                    new EmptyBorder(7, 17, 7, 17)
            ));
            declineBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            declineBtn.addActionListener(e -> rejectBooking(bookingId));

            rightPanel.add(approveBtn);
            rightPanel.add(declineBtn);
        } else {
            JLabel statusBadge = new JLabel(status);
            statusBadge.setFont(new Font(Theme.FAMILY, Font.BOLD, 12));
            boolean isPositiveStatus = "Confirmed".equalsIgnoreCase(status)
                    || "Active".equalsIgnoreCase(status)
                    || "Completed".equalsIgnoreCase(status);
            statusBadge.setForeground(isPositiveStatus
                    ? new Color(0x1B7A3E)
                    : new Color(0xC62828));
            statusBadge.setBorder(new EmptyBorder(6, 12, 6, 12));
            rightPanel.add(statusBadge);
        }

        card.add(leftPanel, BorderLayout.WEST);
        card.add(rightPanel, BorderLayout.EAST);
        return card;
    }

    private void approveBooking(String bookingId, String vehicleId, Timestamp startTs, Timestamp endTs) {
        if (conn == null) {
            return;
        }

        boolean isCurrentlyActive = isBookingActiveNow(startTs, endTs);

        String updateBookingSql = "UPDATE BOOKING SET booking_status = 'Confirmed' WHERE Booking_ID = ?";
        String updateVehicleSql = "UPDATE Vehicle SET Availability = 'Rented' WHERE Vehicle_ID = ?";
        String updatePaymentSql = "UPDATE Payment SET payment_status = 'Paid' WHERE Booking_ID = ?";
        String cancelOverlapPaymentsSql =
                "UPDATE Payment SET payment_status = '" + STATUS_CANCELLED + "' " +
                "WHERE Booking_ID IN (" +
                "  SELECT Booking_ID FROM BOOKING " +
                "  WHERE vehicle_id = ? AND Booking_ID <> ? AND booking_status = 'Pending' " +
                "  AND start_datetime <= ? AND end_datetime >= ?" +
                ")";
        String cancelOverlapBookingsSql =
                "UPDATE BOOKING SET booking_status = '" + STATUS_CANCELLED + "' " +
                "WHERE vehicle_id = ? AND Booking_ID <> ? AND booking_status = 'Pending' " +
                "AND start_datetime <= ? AND end_datetime >= ?";

        try {
            conn.setAutoCommit(false);

            try (PreparedStatement psBooking = conn.prepareStatement(updateBookingSql);
                 PreparedStatement psVehicle = conn.prepareStatement(updateVehicleSql);
                 PreparedStatement psPayment = conn.prepareStatement(updatePaymentSql);
                 PreparedStatement psOverlapPay = conn.prepareStatement(cancelOverlapPaymentsSql);
                 PreparedStatement psOverlapBook = conn.prepareStatement(cancelOverlapBookingsSql)) {

                psBooking.setString(1, bookingId);
                psBooking.executeUpdate();

                if (isCurrentlyActive) {
                    psVehicle.setString(1, vehicleId);
                    psVehicle.executeUpdate();
                }

                psPayment.setString(1, bookingId);
                psPayment.executeUpdate();

                psOverlapPay.setString(1, vehicleId);
                psOverlapPay.setString(2, bookingId);
                psOverlapPay.setTimestamp(3, endTs);
                psOverlapPay.setTimestamp(4, startTs);
                psOverlapPay.executeUpdate();

                psOverlapBook.setString(1, vehicleId);
                psOverlapBook.setString(2, bookingId);
                psOverlapBook.setTimestamp(3, endTs);
                psOverlapBook.setTimestamp(4, startTs);
                int autoRejected = psOverlapBook.executeUpdate();

                conn.commit();
                String msg = autoRejected > 0
                        ? "Booking approved. " + autoRejected + " conflicting request(s) automatically declined."
                        : "Booking approved successfully.";
                JOptionPane.showMessageDialog(this, msg, "Success", JOptionPane.INFORMATION_MESSAGE);
                loadRequests();
            } catch (SQLException ex) {
                conn.rollback();
                throw ex;
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Failed to approve booking: " + ex.getMessage(),
                    "Transaction Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            try {
                conn.setAutoCommit(true);
            } catch (SQLException ignored) {
            }
        }
    }

    private boolean isBookingActiveNow(Timestamp startTs, Timestamp endTs) {
        if (startTs == null || endTs == null) {
            return false;
        }
        Timestamp now = new Timestamp(System.currentTimeMillis());
        return !now.before(startTs) && !now.after(endTs);
    }

    private void rejectBooking(String bookingId) {
        if (conn == null) {
            return;
        }

        String updateBookingSql = "UPDATE BOOKING SET booking_status = '" + STATUS_CANCELLED + "' WHERE Booking_ID = ?";
        String updatePaymentSql = "UPDATE Payment SET payment_status = '" + STATUS_CANCELLED + "' WHERE Booking_ID = ?";

        try {
            conn.setAutoCommit(false);

            try (PreparedStatement psBooking = conn.prepareStatement(updateBookingSql);
                 PreparedStatement psPayment = conn.prepareStatement(updatePaymentSql)) {

                psBooking.setString(1, bookingId);
                psBooking.executeUpdate();

                psPayment.setString(1, bookingId);
                psPayment.executeUpdate();

                conn.commit();
                JOptionPane.showMessageDialog(this, "Booking declined.",
                        "Updated", JOptionPane.INFORMATION_MESSAGE);
                loadRequests();
            } catch (SQLException ex) {
                conn.rollback();
                throw ex;
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Failed to decline booking: " + ex.getMessage(),
                    "Database Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            try {
                conn.setAutoCommit(true);
            } catch (SQLException ignored) {
            }
        }
    }

    private void showEmptyMessage(String message) {
        JLabel emptyLabel = new JLabel(message, SwingConstants.CENTER);
        emptyLabel.setFont(new Font(Theme.FAMILY, Font.PLAIN, 14));
        emptyLabel.setForeground(Theme.SUBTITLE);
        emptyLabel.setBorder(new EmptyBorder(40, 10, 40, 10));
        emptyLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        listContainer.add(emptyLabel);
        listContainer.revalidate();
        listContainer.repaint();
    }

    private String mapFilterToDbStatus(String filter) {
        switch (filter) {
            case "Pending":
                return "Pending";
            case "Approved":
                return "Confirmed";
            case "Declined":
                return STATUS_CANCELLED;
            default:
                return null;
        }
    }

    private String formatDateRange(Timestamp start, Timestamp end) {
        if (start == null || end == null) {
            return "";
        }
        SimpleDateFormat dayFmt = new SimpleDateFormat("dd");
        SimpleDateFormat fullFmt = new SimpleDateFormat("dd MMMM yyyy");
        return dayFmt.format(start) + " - " + fullFmt.format(end);
    }

    private int fetchPendingCount() {
        if (conn == null || ownerId == null || ownerId.trim().isEmpty()) {
            return 0;
        }
        String sql = "SELECT COUNT(*) FROM BOOKING b " +
                "INNER JOIN Vehicle v ON b.vehicle_id = v.Vehicle_ID " +
                "WHERE v.owner_id = ? AND b.booking_status = 'Pending'";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, ownerId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (SQLException ignored) {
        }
        return 0;
    }

    private String fetchOwnerName() {
        String fallback = (ownerId != null && !ownerId.trim().isEmpty()) ? ownerId : "Owner";
        if (conn == null || ownerId == null || ownerId.trim().isEmpty()) {
            return fallback;
        }
        String sql = "SELECT First_Name, Last_Name FROM Owner WHERE Owner_ID = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, ownerId);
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
        if (name == null || name.trim().isEmpty()) {
            return "U";
        }
        String[] parts = name.trim().split("\\s+");
        if (parts.length >= 2) {
            return ("" + parts[0].charAt(0) + parts[1].charAt(0)).toUpperCase();
        }
        return parts[0].substring(0, Math.min(2, parts[0].length())).toUpperCase();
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
