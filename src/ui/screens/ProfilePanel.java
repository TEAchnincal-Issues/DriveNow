package ui.screens;

import ui.*;
import javax.swing.*;
import java.awt.*;
import java.awt.geom.*;
import java.awt.event.*;
import java.io.*;
import java.sql.*;

public class ProfilePanel extends JPanel {

    private final Connection conn;
    private final String userId;
    private final boolean isOwner;

    private String firstName = "";
    private String lastName = "";
    private String email = "-";
    private String phone = "-";
    private String cityOrMemberSince = "-"; // City for an owner, Member since for a user

    public ProfilePanel(Connection conn, String userId) {
        this.conn = conn;
        this.userId = userId;
        this.isOwner = userId != null && userId.startsWith("O");

        loadProfile();
        setLayout(new BorderLayout());
        setBackground(Theme.NAVY);
        add(createTopBar(), BorderLayout.NORTH);
        add(createSidebar(), BorderLayout.WEST);
        add(createMainPanel(), BorderLayout.CENTER);
    }

    private Font font(int style, int size) {
        return new Font(Theme.FAMILY, style, size);
    }

    private JPanel createTopBar() {
        JPanel bar = new JPanel(new BorderLayout());
        bar.setBackground(Theme.NAVY);
        bar.setPreferredSize(new Dimension(0, 70));
        bar.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));

        JPanel brandBox = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        brandBox.setOpaque(false);
        brandBox.setBorder(BorderFactory.createEmptyBorder(18, 0, 0, 0));

        JLabel logo = loadIconLabel("images/icons/car.png", 26, 20);
        JLabel wordmark = new JLabel("DriveNow");
        wordmark.setFont(font(Font.BOLD, 21));
        wordmark.setForeground(Color.WHITE);

        brandBox.add(logo);
        brandBox.add(wordmark);
        bar.add(brandBox, BorderLayout.WEST);
        return bar;
    }

    private JPanel createSidebar() {
        JPanel sidebar = new JPanel(new BorderLayout());
        sidebar.setBackground(Theme.NAVY);
        sidebar.setPreferredSize(new Dimension(220, 0));
        sidebar.setBorder(BorderFactory.createEmptyBorder(18, 12, 18, 12));

        JPanel navGroup = new JPanel();
        navGroup.setLayout(new BoxLayout(navGroup, BoxLayout.Y_AXIS));
        navGroup.setOpaque(false);
        navGroup.add(createMenuLabel());

        if (isOwner) {
            navGroup.add(createNavItem("Owner Profile", "images/icons/person.png", true));
            navGroup.add(Box.createVerticalStrut(8));
            navGroup.add(createNavLink("Manage Vehicles", "images/icons/car.png",
                    () -> App.open(new OwnerVehiclesPanel(conn, userId))));
            navGroup.add(Box.createVerticalStrut(8));
            JButton bookingLink = createNavItem("Booking Requests", "images/icons/card.png", false, fetchPendingCount());
            bookingLink.addActionListener(e -> App.open(new BookingRequestsPanel(conn, userId)));
            navGroup.add(bookingLink);
        } else {
            navGroup.add(createNavLink("Browse Vehicles", "images/icons/car.png",
                    () -> App.open(new BrowseVehiclesPanel(conn, userId))));
            navGroup.add(Box.createVerticalStrut(8));
            navGroup.add(createNavItem("My Profile", "images/icons/person.png", true));
            navGroup.add(Box.createVerticalStrut(8));
            navGroup.add(createNavLink("Payment and Reviews", "images/icons/card.png",
                    () -> App.open(new PaymentPanel(conn, userId))));
        }

        sidebar.add(navGroup, BorderLayout.NORTH);
        sidebar.add(createLogout(), BorderLayout.SOUTH);
        return sidebar;
    }

    private JLabel createMenuLabel() {
        JLabel label = new JLabel("MENU");
        label.setFont(font(Font.BOLD, 10));
        label.setForeground(isOwner ? new Color(0x7A8DA0) : Theme.MUTED);
        label.setBorder(BorderFactory.createEmptyBorder(0, isOwner ? 10 : 12, 10, 0));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }

    private JComponent createNavLink(String text, String iconPath, Runnable open) {
        JButton item = createNavItem(text, iconPath, false);
        item.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        item.addActionListener(e -> open.run());
        return item;
    }

    private JButton createNavItem(String text, String iconPath, boolean selected) {
        return createNavItem(text, iconPath, selected, 0);
    }

    private JButton createNavItem(String text, String iconPath, boolean selected, int badgeCount) {
        int height = isOwner ? 46 : 44;
        int iconSize = isOwner ? 16 : 18;
        int fontSize = isOwner ? 14 : 13;
        JButton item = new JButton(text) {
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
                if (badgeCount > 0) {
                    Graphics2D g3 = (Graphics2D) g.create();
                    g3.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    String count = String.valueOf(badgeCount);
                    int x = getWidth() - 34, y = (getHeight() - 20) / 2;
                    g3.setColor(new Color(0xD32F2F));
                    g3.fillOval(x, y, 20, 20);
                    g3.setFont(font(Font.BOLD, 10));
                    g3.setColor(Color.WHITE);
                    g3.drawString(count, x + 10 - g3.getFontMetrics().stringWidth(count) / 2, y + 13);
                    g3.dispose();
                }
            }
        };
        item.setOpaque(false);
        item.setContentAreaFilled(false);
        item.setBorderPainted(false);
        item.setFocusPainted(false);
        item.setPreferredSize(new Dimension(196, height));
        item.setMaximumSize(new Dimension(196, height));
        item.setAlignmentX(Component.LEFT_ALIGNMENT);
        item.setHorizontalAlignment(SwingConstants.LEFT);
        item.setIconTextGap(12);
        item.setFont(font(selected ? Font.BOLD : Font.PLAIN, fontSize));
        item.setForeground(selected || !isOwner ? Color.WHITE : new Color(0xD6E0EC));
        item.setBorder(BorderFactory.createEmptyBorder(0, 14, 0, 14));
        item.setIcon(loadIcon(iconPath, iconSize, iconSize));
        item.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return item;
    }

    private int fetchPendingCount() {
        if (conn == null || userId == null || userId.trim().isEmpty()) {
            return 0;
        }
        String sql = "SELECT COUNT(*) FROM BOOKING b " +
                "INNER JOIN Vehicle v ON b.vehicle_id = v.Vehicle_ID " +
                "WHERE v.owner_id = ? AND b.booking_status = 'Pending'";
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

    private JPanel createLogout() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);

        JButton logout = new RoundedButton("Logout", null, new Color(0x3A5170), new Color(0xFF9A9A));
        logout.setFont(font(Font.BOLD, 14));
        logout.setPreferredSize(new Dimension(0, 40));
        logout.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        logout.addActionListener(e -> {
            int answer = JOptionPane.showConfirmDialog(ProfilePanel.this,
                    "Do you want to logout?", "Logout", JOptionPane.YES_NO_OPTION);
            if (answer == JOptionPane.YES_OPTION) {
                App.open(new LoginPanel(conn, ""));
            }
        });

        panel.add(logout, BorderLayout.CENTER);
        return panel;
    }

    private JPanel createMainPanel() {
        JPanel background = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Theme.BACKGROUND);
                if (isOwner) {
                    g2.fillRect(0, 0, getWidth(), getHeight());
                } else {
                    int r = 28;
                    Path2D path = new Path2D.Double();
                    path.moveTo(0, r);
                    path.quadTo(0, 0, r, 0);
                    path.lineTo(getWidth(), 0);
                    path.lineTo(getWidth(), getHeight());
                    path.lineTo(0, getHeight());
                    path.closePath();
                    g2.fill(path);
                }
                g2.dispose();
            }
        };
        background.setOpaque(false);
        background.setBorder(BorderFactory.createEmptyBorder(22, 26, 26, 26));

        JPanel heading = new JPanel();
        heading.setOpaque(false);
        heading.setLayout(new BoxLayout(heading, BoxLayout.Y_AXIS));
        heading.add(createTextLabel(isOwner ? "Owner Profile" : "My Profile",
                Theme.NAVY, Font.BOLD, 28));
        heading.add(Box.createVerticalStrut(6));
        heading.add(createTextLabel(isOwner
                ? "Your details, your earnings and how your cars are doing."
                : "Your details, and every booking you have made.",
                Theme.SUBTITLE, Font.PLAIN, 13));
        heading.add(Box.createVerticalStrut(22));

        JPanel content = new JPanel(new BorderLayout(18, 0));
        content.setOpaque(false);
        content.add(createProfileCard(), BorderLayout.WEST);
        content.add(isOwner ? new OwnerDashboardPanel(conn, userId)
                : new UserSidePanel(conn, userId), BorderLayout.CENTER);

        background.add(heading, BorderLayout.NORTH);
        background.add(content, BorderLayout.CENTER);
        return background;
    }

    private JPanel createProfileCard() {
        JPanel card = new RoundedCard();
        card.setLayout(new BorderLayout());
        card.setPreferredSize(new Dimension(232, 0));
        card.setBorder(BorderFactory.createEmptyBorder(14, 14, 14, 14));

        JPanel top = new JPanel();
        top.setOpaque(false);
        top.setLayout(new BoxLayout(top, BoxLayout.Y_AXIS));
        JLabel avatar = new CircleAvatar(initials(), 78, 25);
        avatar.setAlignmentX(Component.CENTER_ALIGNMENT);
        top.add(avatar);
        top.add(Box.createVerticalStrut(14));
        top.add(centeredLabel(fullName(), Theme.NAVY, Font.BOLD, 18));
        top.add(Box.createVerticalStrut(5));
        top.add(centeredLabel(isOwner ? "Owner account" : "User account",
                Theme.SUBTITLE, Font.PLAIN, 13));
        top.add(Box.createVerticalStrut(20));

        JPanel line = new JPanel();
        line.setBackground(Theme.CARD_BORDER);
        line.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        line.setPreferredSize(new Dimension(0, 1));
        top.add(line);
        top.add(Box.createVerticalStrut(18));

        JPanel fields = new JPanel();
        fields.setOpaque(false);
        fields.setLayout(new BoxLayout(fields, BoxLayout.Y_AXIS));
        fields.add(createInfoRow("Email", email));
        fields.add(createInfoRow("Phone", phone));
        fields.add(createInfoRow(isOwner ? "City" : "Member since", cityOrMemberSince));

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setOpaque(false);
        bottom.setBorder(BorderFactory.createEmptyBorder(14, 0, 0, 0));
        bottom.add(button("Edit profile", Theme.SELECTED, 0, 34, e -> openEditDialog()));

        card.add(top, BorderLayout.NORTH);
        card.add(fields, BorderLayout.CENTER);
        card.add(bottom, BorderLayout.SOUTH);
        return card;
    }

    private JLabel centeredLabel(String text, Color color, int style, int size) {
        JLabel label = createTextLabel(text, color, style, size);
        label.setHorizontalAlignment(SwingConstants.CENTER);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        label.setMaximumSize(new Dimension(Integer.MAX_VALUE, 26));
        return label;
    }

    private JLabel createTextLabel(String text, Color color, int style, int size) {
        JLabel label = new JLabel(text);
        label.setForeground(color);
        label.setFont(font(style, size));
        return label;
    }

    private JPanel createInfoRow(String title, String value) {
        JPanel row = new JPanel(new BorderLayout());
        row.setOpaque(false);
        row.setAlignmentX(Component.LEFT_ALIGNMENT);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
        row.setBorder(BorderFactory.createEmptyBorder(0, 0, 14, 0));
        row.add(createTextLabel(title, Theme.SUBTITLE, Font.PLAIN, 12), BorderLayout.NORTH);
        row.add(createTextLabel(value, Theme.NAVY, Font.PLAIN, 14), BorderLayout.CENTER);
        return row;
    }

    private JButton button(String text, Color fill, int width, int height, ActionListener action) {
        JButton b;
        if (fill == null) {
            b = new JButton(text);
            b.setBackground(Color.WHITE);
            b.setForeground(Theme.NAVY);
            b.setFocusPainted(false);
            b.setBorder(BorderFactory.createLineBorder(Theme.CARD_BORDER));
            b.setFont(font(Font.PLAIN, 13));
        } else {
            b = new RoundedButton(text, fill, null, Color.WHITE);
            b.setFont(font(Font.BOLD, 13));
        }
        b.setPreferredSize(new Dimension(width, height));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.addActionListener(action);
        return b;
    }

    private void openEditDialog() {
        JDialog dialog = new JDialog(SwingUtilities.getWindowAncestor(this),
                "Edit Profile", Dialog.ModalityType.APPLICATION_MODAL);
        dialog.setContentPane(editForm(dialog));
        dialog.setSize(440, isOwner ? 540 : 480);
        dialog.setResizable(false);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    private JPanel editForm(JDialog dialog) {
        JPanel page = new JPanel(new BorderLayout());
        page.setBackground(Theme.BACKGROUND);
        page.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));

        JPanel card = new RoundedCard();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createEmptyBorder(24, 24, 20, 24));

        JLabel title = createTextLabel("Edit Profile Details", Theme.NAVY, Font.BOLD, 19);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel subtitle = createTextLabel("Update your account information.", Theme.SUBTITLE, Font.PLAIN, 12);
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JTextField first = createInput(firstName), last = createInput(lastName);
        JTextField emailField = createInput(email), phoneField = createInput(phone);
        JTextField city = createInput(isOwner ? cityOrMemberSince : "");

        card.add(title);
        card.add(Box.createVerticalStrut(4));
        card.add(subtitle);
        card.add(Box.createVerticalStrut(20));
        card.add(createInputRow("First Name", first));
        card.add(createInputRow("Last Name", last));
        card.add(createInputRow("Email", emailField));
        card.add(createInputRow("Phone", phoneField));
        if (isOwner) {
            card.add(createInputRow("City", city));
        }
        card.add(Box.createVerticalGlue());

        JButton save = button("Save Changes", Theme.SELECTED, 150, 38, e -> {
            String f = first.getText().trim();
            String l = last.getText().trim();
            String em = emailField.getText().trim();
            String ph = phoneField.getText().trim();
            String ct = city.getText().trim();
            if (f.isEmpty() || l.isEmpty() || em.isEmpty()) {
                JOptionPane.showMessageDialog(ProfilePanel.this,
                        "Please fill First Name, Last Name, and Email.");
                return;
            }
            if (saveProfile(f, l, em, ph, ct)) {
                JOptionPane.showMessageDialog(ProfilePanel.this,
                        "Profile updated successfully.");
                dialog.dispose();
                App.open(new ProfilePanel(conn, userId));
            }
        });

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttons.setOpaque(false);
        buttons.setAlignmentX(Component.LEFT_ALIGNMENT);
        buttons.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        buttons.add(button("Cancel", null, 96, 38, e -> dialog.dispose()));
        buttons.add(save);

        card.add(buttons);
        page.add(card, BorderLayout.CENTER);
        return page;
    }

    private JTextField createInput(String text) {
        JTextField field = new JTextField(cleanField(text));
        field.setFont(font(Font.PLAIN, 13));
        field.setForeground(Theme.NAVY);
        field.setBackground(Color.WHITE);
        field.setCaretColor(Theme.SELECTED);
        field.setPreferredSize(new Dimension(0, 36));
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.CARD_BORDER),
                BorderFactory.createEmptyBorder(4, 10, 4, 10)));
        return field;
    }

    private JPanel createInputRow(String title, JTextField field) {
        JPanel row = new JPanel(new BorderLayout());
        row.setOpaque(false);
        row.setAlignmentX(Component.LEFT_ALIGNMENT);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 62));
        row.setBorder(BorderFactory.createEmptyBorder(0, 0, 14, 0));
        row.add(createTextLabel(title, Theme.SUBTITLE, Font.PLAIN, 11), BorderLayout.NORTH);
        row.add(field, BorderLayout.CENTER);
        return row;
    }

    private boolean saveProfile(String first, String last, String email,
                                String phone, String city) {
        if (conn == null || userId == null) {
            JOptionPane.showMessageDialog(this, "No active database connection.");
            return false;
        }

        String table = isOwner ? "Owner" : "[User]";
        String idColumn = isOwner ? "Owner_ID" : "User_ID";
        String sql = "UPDATE " + table
                + " SET First_Name = ?, Last_Name = ?, Email = ?"
                + (isOwner ? ", City = ?" : "")
                + " WHERE " + idColumn + " = ?";

        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, first);
            ps.setString(2, last);
            ps.setString(3, email);
            if (isOwner) {
                ps.setString(4, city);
                ps.setString(5, userId);
            } else {
                ps.setString(4, userId);
            }
            ps.executeUpdate();
            ps.close();
            savePhone(phone, idColumn);
            return true;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Failed to update profile: " + e.getMessage());
            return false;
        }
    }

    private void savePhone(String phone, String idColumn) {
        String table = isOwner ? "Owner_Phone" : "User_Phone";
        try {
            PreparedStatement ps = conn.prepareStatement(
                    "SELECT TOP 1 Phone_Number FROM " + table + " WHERE " + idColumn + " = ?");
            ps.setString(1, userId);
            ResultSet rs = ps.executeQuery();
            boolean exists = rs.next();
            rs.close();
            ps.close();

            if (!exists && phone.isEmpty()) {
                return;
            }
            String sql = exists
                    ? "UPDATE " + table + " SET Phone_Number = ? WHERE " + idColumn + " = ?"
                    : "INSERT INTO " + table + " (" + idColumn + ", Phone_Number) VALUES (?, ?)";
            ps = conn.prepareStatement(sql);
            ps.setString(1, exists ? phone : userId);
            ps.setString(2, exists ? userId : phone);
            ps.executeUpdate();
            ps.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Profile saved, but the phone number was not: " + e.getMessage());
        }
    }

    private void loadProfile() {
        if (conn == null || userId == null) {
            return;
        }

        String table = isOwner ? "Owner" : "[User]";
        String idColumn = isOwner ? "Owner_ID" : "User_ID";
        String extraColumn = isOwner ? "City" : "CONVERT(VARCHAR(7), Created_At, 126)";
        String phoneTable = isOwner ? "Owner_Phone" : "User_Phone";

        try {
            PreparedStatement ps = conn.prepareStatement("SELECT First_Name, Last_Name, Email, "
                    + extraColumn + " FROM " + table + " WHERE " + idColumn + " = ?");
            ps.setString(1, userId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                firstName = safeText(rs.getString(1), "");
                lastName = safeText(rs.getString(2), "");
                email = safeText(rs.getString(3), "-");
                cityOrMemberSince = safeText(rs.getString(4), "-");
            }
            rs.close();
            ps.close();

            ps = conn.prepareStatement(
                    "SELECT TOP 1 Phone_Number FROM " + phoneTable + " WHERE " + idColumn + " = ?");
            ps.setString(1, userId);
            rs = ps.executeQuery();
            if (rs.next()) {
                phone = safeText(rs.getString(1), "-");
            }
            rs.close();
            ps.close();
        } catch (Exception ignored) {
        }
    }

    private class RoundedCard extends JPanel {
        RoundedCard() {
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(Color.WHITE);
            g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 16, 16);
            g2.setColor(Theme.CARD_BORDER);
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 16, 16);
            super.paintComponent(g);
        }
    }

    private class RoundedButton extends JButton {
        private final Color fill;
        private final Color line;

        RoundedButton(String text, Color fill, Color line, Color textColor) {
            super(text);
            this.fill = fill;
            this.line = line;
            setForeground(textColor);
            setContentAreaFilled(false);
            setBorderPainted(false);
            setFocusPainted(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            if (fill != null) {
                g2.setColor(fill);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
            }
            if (line != null) {
                g2.setColor(line);
                g2.setStroke(new BasicStroke(1.4f));
                g2.drawRoundRect(0, 0, getWidth() - 2, getHeight() - 2, 12, 12);
            }
            super.paintComponent(g);
        }
    }

    private class CircleAvatar extends JLabel {
        CircleAvatar(String text, int size, int fontSize) {
            super(text, SwingConstants.CENTER);
            setForeground(Color.WHITE);
            setFont(font(Font.BOLD, fontSize));
            setPreferredSize(new Dimension(size, size));
            setMaximumSize(new Dimension(size, size));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(new Color(0xE8EFFA));
            g2.fillOval(0, 0, getWidth(), getHeight());
            g2.setColor(Theme.SELECTED);
            g2.fillOval(5, 5, getWidth() - 10, getHeight() - 10);
            super.paintComponent(g);
        }
    }

    private JLabel loadIconLabel(String path, int w, int h) {
        JLabel label = new JLabel();
        label.setIcon(loadIcon(path, w, h));
        return label;
    }

    private Icon loadIcon(String path, int w, int h) {
        File f = new File(path);
        if (!f.exists()) {
            return null;
        }
        ImageIcon icon = new ImageIcon(path);
        Image scaled = icon.getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
        return new ImageIcon(scaled);
    }

    private String safeText(String text, String fallback) {
        return text == null || text.trim().isEmpty() ? fallback : text.trim();
    }

    private String cleanField(String text) {
        return text == null || "-".equals(text) ? "" : text;
    }

    private String initials() {
        String first = cleanField(firstName);
        String last = cleanField(lastName);
        String a = first.isEmpty() ? "?" : first.substring(0, 1);
        String b = last.isEmpty() ? "" : last.substring(0, 1);
        return (a + b).toUpperCase();
    }

    private String fullName() {
        String first = cleanField(firstName);
        String last = cleanField(lastName);
        String name = (first + " " + last).trim();
        return name.isEmpty() ? "User" : name;
    }
}
