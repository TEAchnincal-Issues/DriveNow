
package ui.screens;

import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

import ui.Theme;
import ui.App;

public class PaymentPanel extends JPanel {

    private Connection conn;
    private String userId, firstName = "", lastName = "", total = "0 EGP";
    private String reviewCar = "", reviewBooking = "", reviewVehicle = "";

    private List<String[]> payments = new ArrayList<>();
    private List<String[]> reviews = new ArrayList<>();

    private boolean canReview = false;
    private int stars = 0;

    private JTextField commentField;
    private JButton[] starBtns = new JButton[5];

    private static final Color GREEN = new Color(0x1F8A50);
    private static final Color ORANGE = new Color(0xC08A0B);
    private static final Color GOLD = new Color(0xF0B429);
    private static final Color HINT = new Color(0x6B7A90);
    private static final Color GREY = new Color(0x6B7A90);

    public PaymentPanel(Connection conn, String userId) {
        this.conn = conn;
        this.userId = userId;

        setLayout(new BorderLayout());
        setBackground(Theme.BACKGROUND);

        load();
        rebuild();
    }

    private void load() {
        loadUser();
        loadPayments();
        loadTotal();
        loadReviews();
        loadUnreviewed();
    }

    private void loadUser() {
        if (conn == null) return;

        String sql = "SELECT First_Name, Last_Name FROM [User] WHERE User_ID = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, userId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String first = rs.getString("First_Name");
                    String last = rs.getString("Last_Name");

                    firstName = first == null ? "" : first;
                    lastName = last == null ? "" : last;
                } else {
                    firstName = "";
                    lastName = "";
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    private void loadPayments() {
        if (conn == null) return;

        String sql = "SELECT TOP 5 v.Brand, v.Model, p.amount, p.payment_date, "
                + "p.payment_method, p.payment_status "
                + "FROM Payment p JOIN Booking b ON b.Booking_ID = p.Booking_ID "
                + "JOIN Vehicle v ON v.Vehicle_ID = b.vehicle_id "
                + "WHERE b.user_id = ? ORDER BY p.payment_date DESC";

        List<String[]> rows = new ArrayList<>();

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, userId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    rows.add(new String[]{
                            rs.getString(1) + " " + rs.getString(2),
                            date(rs.getTimestamp(4)) + "  \u00B7  " + rs.getString(5),
                            money(rs.getDouble(3)),
                            rs.getString(6)
                    });
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            return;
        }

        payments = rows;
    }

    private void loadTotal() {
        if (conn == null) return;

        String sql = "SELECT SUM(p.amount) FROM Payment p "
                + "JOIN Booking b ON b.Booking_ID = p.Booking_ID "
                + "WHERE b.user_id = ? AND p.payment_status = 'Paid' "
                + "AND YEAR(p.payment_date) = YEAR(GETDATE())";

        double sum = 0;

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, userId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    sum = rs.getDouble(1);
                    if (rs.wasNull()) sum = 0;
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            return;
        }

        total = money(sum);
    }

    private void loadReviews() {
        if (conn == null) return;

        String sql = "SELECT TOP 2 v.Brand, v.Model, r.rating, r.comment, r.review_date "
                + "FROM Review r JOIN Vehicle v ON v.Vehicle_ID = r.vehicle_id "
                + "WHERE r.user_id = ? ORDER BY r.review_date DESC";

        List<String[]> rows = new ArrayList<>();

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, userId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String comment = rs.getString(4);

                    rows.add(new String[]{
                            rs.getString(1) + " " + rs.getString(2),
                            date(rs.getDate(5)),
                            String.valueOf(rs.getInt(3)),
                            comment == null ? "" : comment
                    });
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            return;
        }

        reviews = rows;
    }

    private void loadUnreviewed() {
        if (conn == null) return;

        String sql = "SELECT TOP 1 b.Booking_ID, b.vehicle_id, v.Brand, v.Model "
                + "FROM Booking b JOIN Vehicle v ON v.Vehicle_ID = b.vehicle_id "
                + "WHERE b.user_id = ? AND b.booking_status = 'Completed' "
                + "AND NOT EXISTS (SELECT 1 FROM Review r WHERE r.booking_id = b.Booking_ID) "
                + "ORDER BY b.end_datetime DESC";

        String booking = "", vehicle = "", car = "";
        boolean found = false;

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, userId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    booking = rs.getString(1);
                    vehicle = rs.getString(2);
                    car = rs.getString(3) + " " + rs.getString(4);
                    found = true;
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            return;
        }

        reviewBooking = booking;
        reviewVehicle = vehicle;
        reviewCar = car;
        canReview = found;
    }

    private String money(double value) {
        return new DecimalFormat("#,##0.##").format(value) + " EGP";
    }

    private String date(java.util.Date d) {
        if (d == null) return "";
        return new SimpleDateFormat("d MMMM yyyy", Locale.ENGLISH).format(d);
    }

    private void rebuild() {
        removeAll();

        add(navbar(), BorderLayout.NORTH);
        add(sidebar(), BorderLayout.WEST);
        add(contentArea(), BorderLayout.CENTER);

        revalidate();
        repaint();
    }

    private JPanel navbar() {
        JPanel navbar = new JPanel(new BorderLayout());
        navbar.setBackground(Theme.NAVY);
        navbar.setPreferredSize(new Dimension(0, 70));

        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        left.setOpaque(false);
        left.setBorder(new EmptyBorder(18, 20, 0, 0));

        JLabel logo = new JLabel(loadIcon("images/icons/car.png", 26, 20));
        JLabel wordmark = new JLabel("DriveNow");

        wordmark.setForeground(Color.WHITE);
        wordmark.setFont(font(Font.BOLD, 21));

        left.add(logo);
        left.add(wordmark);

        JPanel right = new JPanel(new GridBagLayout());
        right.setOpaque(false);
        right.setBorder(new EmptyBorder(0, 0, 0, 20));

        JButton avatar = circleButton("images/icons/person.png", 34);
        avatar.setToolTipText("Profile");
        avatar.addActionListener(e -> App.open(new ProfilePanel(conn, userId)));

        right.add(avatar);
        navbar.add(left, BorderLayout.WEST);
        navbar.add(right, BorderLayout.EAST);

        return navbar;
    }

    private JPanel sidebar() {
        JPanel sidebar = new JPanel(new BorderLayout());
        sidebar.setBackground(Theme.NAVY);
        sidebar.setPreferredSize(new Dimension(220, 0));
        sidebar.setBorder(new EmptyBorder(18, 12, 16, 12));

        JPanel topBox = new JPanel();
        topBox.setLayout(new BoxLayout(topBox, BoxLayout.Y_AXIS));
        topBox.setOpaque(false);

        JLabel menuLabel = new JLabel("MENU");
        menuLabel.setFont(font(Font.BOLD, 10));
        menuLabel.setForeground(Theme.MUTED);
        menuLabel.setBorder(new EmptyBorder(0, 12, 10, 0));
        menuLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        topBox.add(menuLabel);
        topBox.add(sidebarButton("Browse Vehicles", "images/icons/car.png", false,
                () -> App.open(new BrowseVehiclesPanel(conn, userId))));
        topBox.add(Box.createVerticalStrut(8));
        topBox.add(sidebarButton("My Profile", "images/icons/person.png", false,
                () -> App.open(new ProfilePanel(conn, userId))));
        topBox.add(Box.createVerticalStrut(8));
        topBox.add(sidebarButton("Payment and Reviews", "images/icons/card.png", true, null));

        sidebar.add(topBox, BorderLayout.NORTH);
        sidebar.add(userBlock(), BorderLayout.SOUTH);

        return sidebar;
    }

    private JButton sidebarButton(String text, String iconPath, boolean active, Runnable onClick) {
        JButton btn = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                if (active) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setColor(Theme.SELECTED);
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                    g2.dispose();
                }
                super.paintComponent(g);
            }
        };

        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        btn.setPreferredSize(new Dimension(196, 44));
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setIconTextGap(12);
        btn.setFont(font(active ? Font.BOLD : Font.PLAIN, 13));
        btn.setForeground(Color.WHITE);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setOpaque(false);
        btn.setBorder(new EmptyBorder(0, 14, 0, 14));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        ImageIcon icon = loadIcon(iconPath, 18, 18);
        if (icon != null) btn.setIcon(icon);

        if (onClick != null) btn.addActionListener(e -> onClick.run());

        return btn;
    }

    private JPanel userBlock() {
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        footer.setOpaque(false);
        footer.setBorder(new EmptyBorder(10, 4, 0, 0));

        JLabel badge = new JLabel(initials(), SwingConstants.CENTER) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(0x284163));
                g2.fillOval(0, 0, getWidth(), getHeight());
                g2.dispose();
                super.paintComponent(g);
            }
        };

        badge.setPreferredSize(new Dimension(34, 34));
        badge.setForeground(Color.WHITE);
        badge.setOpaque(false);
        badge.setFont(font(Font.BOLD, 11));

        JPanel textBox = new JPanel();
        textBox.setLayout(new BoxLayout(textBox, BoxLayout.Y_AXIS));
        textBox.setOpaque(false);

        JLabel nameLbl = new JLabel((firstName + " " + lastName).trim());
        nameLbl.setForeground(Color.WHITE);
        nameLbl.setFont(font(Font.BOLD, 12));

        JLabel roleLbl = new JLabel("User account");
        roleLbl.setForeground(Theme.MUTED);
        roleLbl.setFont(font(Font.PLAIN, 10));

        textBox.add(nameLbl);
        textBox.add(roleLbl);
        footer.add(badge);
        footer.add(textBox);

        return footer;
    }

    private JPanel contentArea() {
        JPanel outer = new JPanel(new BorderLayout());
        outer.setBackground(Theme.NAVY);

        JPanel sheet = new JPanel(new BorderLayout(0, 16)) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                int r = 28;
                Path2D path = new Path2D.Double();
                path.moveTo(0, r);
                path.quadTo(0, 0, r, 0);
                path.lineTo(getWidth(), 0);
                path.lineTo(getWidth(), getHeight());
                path.lineTo(0, getHeight());
                path.closePath();

                g2.setColor(Color.WHITE);
                g2.fill(path);
                g2.dispose();
            }
        };

        sheet.setOpaque(false);
        sheet.setBorder(new EmptyBorder(26, 28, 24, 24));

        JPanel header = new JPanel();
        header.setOpaque(false);
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Payment and Reviews");
        title.setFont(font(Font.BOLD, 24));
        title.setForeground(Theme.NAVY);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel("What you have paid, and what you thought of the cars.");
        subtitle.setFont(font(Font.PLAIN, 13));
        subtitle.setForeground(Theme.SUBTITLE);
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        header.add(title);
        header.add(Box.createVerticalStrut(4));
        header.add(subtitle);

        JPanel cardsRow = new JPanel(new GridBagLayout());
        cardsRow.setOpaque(false);
        cardsRow.add(paymentCard(), cell(0));
        cardsRow.add(reviewsCard(), cell(1));

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setOpaque(false);
        wrapper.add(cardsRow, BorderLayout.NORTH);

        JScrollPane scroll = new JScrollPane(wrapper);
        scroll.setBorder(null);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.getVerticalScrollBar().setUnitIncrement(16);

        sheet.add(header, BorderLayout.NORTH);
        sheet.add(scroll, BorderLayout.CENTER);
        outer.add(sheet, BorderLayout.CENTER);

        return outer;
    }

    private GridBagConstraints cell(int column) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = column;
        c.weightx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.anchor = GridBagConstraints.NORTH;
        c.insets = new Insets(0, column == 0 ? 0 : 9, 0, column == 0 ? 9 : 0);
        return c;
    }

    private JPanel paymentCard() {
        JPanel card = roundedPanel(16, Color.WHITE, Theme.CARD_BORDER);
        card.setLayout(new BorderLayout(0, 10));
        card.setBorder(new EmptyBorder(14, 16, 16, 16));

        JLabel heading = new JLabel("Payment history");
        heading.setFont(font(Font.BOLD, 14));
        heading.setForeground(Theme.NAVY);

        JPanel rows = new JPanel();
        rows.setLayout(new BoxLayout(rows, BoxLayout.Y_AXIS));
        rows.setOpaque(false);

        for (int i = 0; i < payments.size(); i++) {
            if (i > 0) rows.add(line());
            rows.add(paymentRow(payments.get(i)));
        }

        if (payments.isEmpty()) rows.add(emptyLine("No payments yet."));

        JPanel totalBox = roundedPanel(12, Theme.BACKGROUND, Theme.CARD_BORDER);
        totalBox.setLayout(new BorderLayout());
        totalBox.setBorder(new EmptyBorder(14, 16, 14, 16));

        JLabel totalLabel = new JLabel("Total paid in " + java.time.Year.now().getValue());
        totalLabel.setFont(font(Font.BOLD, 12));
        totalLabel.setForeground(Theme.NAVY);

        JLabel totalValue = new JLabel(total);
        totalValue.setFont(font(Font.BOLD, 15));
        totalValue.setForeground(Theme.NAVY);
        totalValue.setHorizontalAlignment(SwingConstants.RIGHT);

        totalBox.add(totalLabel, BorderLayout.WEST);
        totalBox.add(totalValue, BorderLayout.EAST);
        card.add(heading, BorderLayout.NORTH);
        card.add(rows, BorderLayout.CENTER);
        card.add(totalBox, BorderLayout.SOUTH);

        return card;
    }

    private JLabel emptyLine(String message) {
        JLabel label = new JLabel(message);
        label.setFont(font(Font.PLAIN, 12));
        label.setForeground(Theme.SUBTITLE);
        label.setBorder(new EmptyBorder(10, 0, 10, 0));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }

    private JPanel paymentRow(String[] p) {
        JPanel row = new JPanel(new BorderLayout());
        row.setOpaque(false);
        row.setBorder(new EmptyBorder(9, 0, 9, 0));

        JPanel left = new JPanel();
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
        left.setOpaque(false);

        JLabel car = new JLabel(p[0]);
        car.setFont(font(Font.BOLD, 13));
        car.setForeground(Theme.NAVY);

        JLabel when = new JLabel(p[1]);
        when.setFont(font(Font.PLAIN, 11));
        when.setForeground(Theme.SUBTITLE);

        left.add(car);
        left.add(Box.createVerticalStrut(3));
        left.add(when);

        JPanel right = new JPanel();
        right.setLayout(new BoxLayout(right, BoxLayout.Y_AXIS));
        right.setOpaque(false);

        JLabel amount = new JLabel(p[2]);
        amount.setFont(font(Font.BOLD, 13));
        amount.setForeground(Theme.NAVY);
        amount.setAlignmentX(Component.RIGHT_ALIGNMENT);

        JLabel status = new JLabel(p[3]);
        status.setFont(font(Font.BOLD, 11));
        status.setForeground(statusColor(p[3]));
        status.setAlignmentX(Component.RIGHT_ALIGNMENT);

        right.add(amount);
        right.add(Box.createVerticalStrut(3));
        right.add(status);

        row.add(left, BorderLayout.WEST);
        row.add(right, BorderLayout.EAST);

        return row;
    }

    private Color statusColor(String status) {
        if ("Paid".equals(status)) return GREEN;
        if ("Refunded".equals(status) || "Cancelled".equals(status)) return GREY;
        return ORANGE;
    }

    private JComponent line() {
        JPanel line = new JPanel();
        line.setOpaque(false);
        line.setPreferredSize(new Dimension(0, 1));
        line.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        line.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, Theme.CARD_BORDER));
        return line;
    }

    private JPanel reviewsCard() {
        JPanel card = roundedPanel(16, Color.WHITE, Theme.CARD_BORDER);
        card.setLayout(new BorderLayout(0, 10));
        card.setBorder(new EmptyBorder(14, 16, 16, 16));

        JLabel heading = new JLabel("My Reviews");
        heading.setFont(font(Font.BOLD, 14));
        heading.setForeground(Theme.NAVY);

        JPanel body = new JPanel();
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        body.setOpaque(false);

        if (canReview) {
            body.add(rateBox());
            body.add(Box.createVerticalStrut(10));
        }

        for (int i = 0; i < reviews.size() && i < 2; i++) {
            body.add(reviewBox(reviews.get(i)));
            body.add(Box.createVerticalStrut(10));
        }

        if (!canReview && reviews.isEmpty()) body.add(emptyLine("No reviews yet."));

        card.add(heading, BorderLayout.NORTH);
        card.add(body, BorderLayout.CENTER);

        return card;
    }

    private JPanel rateBox() {
        JPanel box = roundedPanel(12, Theme.BACKGROUND, Theme.CARD_BORDER);
        box.setLayout(new BoxLayout(box, BoxLayout.Y_AXIS));
        box.setBorder(new EmptyBorder(12, 16, 14, 16));

        JLabel label = new JLabel("Rate your last rental");
        label.setFont(font(Font.BOLD, 12));
        label.setForeground(Theme.NAVY);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel starsRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        starsRow.setOpaque(false);
        starsRow.setAlignmentX(Component.LEFT_ALIGNMENT);

        starBtns = new JButton[5];

        for (int i = 0; i < 5; i++) {
            final int value = i + 1;
            JButton btn = new JButton("\u2606");

            btn.setFont(new Font("Segoe UI Symbol", Font.PLAIN, 20));
            btn.setForeground(Theme.MUTED);
            btn.setContentAreaFilled(false);
            btn.setBorderPainted(false);
            btn.setFocusPainted(false);
            btn.setMargin(new Insets(0, 0, 0, 0));
            btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

            btn.addActionListener(e -> {
                stars = value;
                showStars();
            });

            starBtns[i] = btn;
            starsRow.add(btn);
        }

        commentField = new JTextField("Tell us how the car was...");
        commentField.setFont(font(Font.PLAIN, 12));
        commentField.setForeground(HINT);
        commentField.setOpaque(false);
        commentField.setBorder(null);
        commentField.setAlignmentX(Component.LEFT_ALIGNMENT);
        commentField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 26));

        commentField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (commentField.getText().equals("Tell us how the car was...")) {
                    commentField.setText("");
                    commentField.setForeground(Theme.NAVY);
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (commentField.getText().trim().isEmpty()) {
                    commentField.setText("Tell us how the car was...");
                    commentField.setForeground(HINT);
                }
            }
        });

        JButton post = pillButton("Post review", 108, 32);
        post.setAlignmentX(Component.LEFT_ALIGNMENT);
        post.addActionListener(e -> postReview());

        box.add(label);
        box.add(Box.createVerticalStrut(6));
        box.add(starsRow);
        box.add(Box.createVerticalStrut(6));
        box.add(commentField);
        box.add(Box.createVerticalStrut(10));
        box.add(post);

        return box;
    }

    private JPanel reviewBox(String[] r) {
        JPanel box = roundedPanel(12, Theme.BACKGROUND, Theme.CARD_BORDER);
        box.setLayout(new BoxLayout(box, BoxLayout.Y_AXIS));
        box.setBorder(new EmptyBorder(10, 16, 12, 16));

        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);
        top.setAlignmentX(Component.LEFT_ALIGNMENT);
        top.setMaximumSize(new Dimension(Integer.MAX_VALUE, 20));

        JLabel car = new JLabel(r[0]);
        car.setFont(font(Font.BOLD, 12));
        car.setForeground(Theme.NAVY);

        JLabel when = new JLabel(r[1]);
        when.setFont(font(Font.PLAIN, 11));
        when.setForeground(Theme.SUBTITLE);

        top.add(car, BorderLayout.WEST);
        top.add(when, BorderLayout.EAST);

        int rating = 0;
        try {
            rating = Integer.parseInt(r[2]);
        } catch (Exception ignored) {
        }

        JPanel starsRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        starsRow.setOpaque(false);
        starsRow.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel filled = new JLabel(starRow(rating));
        filled.setFont(new Font("Segoe UI Symbol", Font.PLAIN, 11));
        filled.setForeground(GOLD);

        JLabel empty = new JLabel(starRow(5 - rating));
        empty.setFont(new Font("Segoe UI Symbol", Font.PLAIN, 11));
        empty.setForeground(Theme.MUTED);

        starsRow.add(filled);
        starsRow.add(empty);

        JLabel comment = new JLabel(r[3]);
        comment.setFont(font(Font.PLAIN, 11));
        comment.setForeground(Theme.SUBTITLE);
        comment.setAlignmentX(Component.LEFT_ALIGNMENT);

        box.add(top);
        box.add(Box.createVerticalStrut(4));
        box.add(starsRow);
        box.add(Box.createVerticalStrut(4));
        box.add(comment);

        return box;
    }

    private void postReview() {
        if (stars == 0) {
            JOptionPane.showMessageDialog(this, "Please choose a rating from 1 to 5 stars.");
            return;
        }

        String text = commentField.getText().trim();

        if (text.isEmpty() || text.equals("Tell us how the car was...")) {
            JOptionPane.showMessageDialog(this, "Please write a short comment about the car.");
            return;
        }

        if (text.length() > 300) text = text.substring(0, 300);

        if (conn == null) {
            JOptionPane.showMessageDialog(this, "Could not save the review. Check the database connection.");
            return;
        }

        String sql = "INSERT INTO Review (user_id, vehicle_id, booking_id, rating, comment, review_date) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, userId);
            ps.setString(2, reviewVehicle);
            ps.setString(3, reviewBooking);
            ps.setInt(4, stars);
            ps.setString(5, text);
            ps.setDate(6, new java.sql.Date(System.currentTimeMillis()));

            ps.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Could not save the review. Check the database connection.");
            return;
        }

        load();
        rebuild();
    }

    private void showStars() {
        for (int i = 0; i < starBtns.length; i++) {
            boolean on = i < stars;
            starBtns[i].setText(on ? "\u2605" : "\u2606");
            starBtns[i].setForeground(on ? GOLD : Theme.MUTED);
        }
    }

    private String starRow(int count) {
        String s = "";
        for (int i = 0; i < count; i++) s += "\u2605";
        return s;
    }

    private String initials() {
        String a = firstName.isEmpty() ? "" : firstName.substring(0, 1);
        String b = lastName.isEmpty() ? "" : lastName.substring(0, 1);
        String s = (a + b).toUpperCase(Locale.ENGLISH);

        return s.isEmpty() ? "U" : s;
    }

    private Font font(int style, int size) {
        return new Font(Theme.FAMILY, style, size);
    }

    private ImageIcon loadIcon(String path, int w, int h) {
        java.io.File f = new java.io.File(path);
        if (!f.exists()) return null;

        return new ImageIcon(new ImageIcon(f.getAbsolutePath()).getImage()
                .getScaledInstance(w, h, Image.SCALE_SMOOTH));
    }

    private JButton circleButton(String path, int size) {
        ImageIcon icon = loadIcon(path, 16, 16);

        JButton btn = new JButton() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Color.DARK_GRAY);
                g2.fillOval(0, 0, getWidth(), getHeight());
                g2.dispose();
                super.paintComponent(g);
            }
        };

        btn.setIcon(icon);
        btn.setPreferredSize(new Dimension(size, size));
        btn.setMargin(new Insets(0, 0, 0, 0));
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        return btn;
    }

    private JButton pillButton(String text, int w, int h) {
        JButton btn = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Theme.NAVY);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                super.paintComponent(g);
                g2.dispose();
            }
        };

        btn.setPreferredSize(new Dimension(w, h));
        btn.setForeground(Color.WHITE);
        btn.setFont(font(Font.BOLD, 12));
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        return btn;
    }

    private JPanel roundedPanel(int radius, Color fill, Color border) {
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                g2.setColor(fill);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);

                g2.setColor(border);
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);
                g2.dispose();
            }
        };

        panel.setOpaque(false);
        return panel;
    }
}
