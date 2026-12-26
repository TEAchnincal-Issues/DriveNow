package ui.screens;

import ui.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.text.*;
import java.time.temporal.*;
import java.util.*;
import java.util.List;

public class UserSidePanel extends JPanel {

    private final Connection conn;
    private final String userId;
    private final List<String[]> data = new ArrayList<>();
    private String filter = "All";
    private JPanel list;
    private JPanel chips;

    private Font font(int style, int size) {
        return new Font(Theme.FAMILY, style, size);
    }

    private JLabel text(String value, Color color, int style, int size) {
        JLabel label = new JLabel(value);
        label.setForeground(color);
        label.setFont(font(style, size));
        return label;
    }

    public UserSidePanel(Connection conn, String userId) {
        this.conn = conn;
        this.userId = userId;
        setOpaque(false);
        setLayout(new BorderLayout());

        Round card = new Round(Color.WHITE, Theme.CARD_BORDER, 16);
        card.setLayout(new BorderLayout());
        card.setBorder(BorderFactory.createEmptyBorder(14, 14, 14, 14));

        list = new ListPanel();
        list.setOpaque(false);
        list.setLayout(new BoxLayout(list, BoxLayout.Y_AXIS));

        JScrollPane scroll = new JScrollPane(list);
        scroll.setBorder(null);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scroll.getVerticalScrollBar().setUnitIncrement(18);
        scroll.getVerticalScrollBar().setPreferredSize(new Dimension(8, 0));
        scroll.getVerticalScrollBar().setUI(new SlimScroll());

        card.add(header(), BorderLayout.NORTH);
        card.add(scroll, BorderLayout.CENTER);
        add(card, BorderLayout.CENTER);

        loadBookings();
        rebuild();
    }

    // the card title and the filter chips
    private JPanel header() {
        JPanel head = new JPanel(new BorderLayout());
        head.setOpaque(false);
        head.setBorder(BorderFactory.createEmptyBorder(0, 0, 14, 0));

        JLabel title = text("My Bookings", Theme.NAVY, Font.BOLD, 19);

        chips = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        chips.setOpaque(false);
        chips.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));

        head.add(title, BorderLayout.NORTH);
        head.add(chips, BorderLayout.SOUTH);
        return head;
    }

    private JComponent chip(String text) {
        boolean on = filter.equals(text);
        Round r = new Round(on ? Theme.SELECTED : Color.WHITE,
                on ? Theme.SELECTED : Theme.CARD_BORDER, 10);
        r.setLayout(new FlowLayout(FlowLayout.CENTER, 14, 6));
        r.setCursor(new Cursor(Cursor.HAND_CURSOR));

        r.add(text(text, on ? Color.WHITE : Theme.NAVY, Font.PLAIN, 13));

        r.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                filter = text;
                rebuild();
            }
        });
        return r;
    }

    // one booking row
    private JPanel bookingRow(String name, String dates, String price, String status, String path, String contact) {
        Round row = new Round(Color.WHITE, Theme.CARD_BORDER, 12);
        row.setLayout(new BorderLayout(12, 0));
        row.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 68));

        JLabel thumb = new JLabel();
        thumb.setPreferredSize(new Dimension(62, 42));
        thumb.setOpaque(false);
        thumb.setIcon(carImage(path));
        row.add(thumb, BorderLayout.WEST);

        JPanel mid = new JPanel();
        mid.setOpaque(false);
        mid.setLayout(new BoxLayout(mid, BoxLayout.Y_AXIS));
        JLabel n = text(name, Theme.NAVY, Font.BOLD, 15);
        JLabel d = text(dates, Theme.SUBTITLE, Font.PLAIN, 13);
        mid.add(n);
        mid.add(Box.createVerticalStrut(4));
        mid.add(d);
        if (!contact.isEmpty()) {
            mid.add(Box.createVerticalStrut(2));
            mid.add(text(contact, Theme.SUBTITLE, Font.PLAIN, 13));
        }
        row.add(mid, BorderLayout.CENTER);

        JPanel right = new JPanel();
        right.setOpaque(false);
        right.setLayout(new BoxLayout(right, BoxLayout.Y_AXIS));
        JLabel p = text(price, Theme.NAVY, Font.BOLD, 15);
        p.setAlignmentX(RIGHT_ALIGNMENT);
        JPanel pill = pill(status);
        pill.setAlignmentX(RIGHT_ALIGNMENT);
        right.add(p);
        right.add(Box.createVerticalStrut(6));
        right.add(pill);
        row.add(right, BorderLayout.EAST);

        JPanel wrap = new JPanel(new BorderLayout());
        wrap.setOpaque(false);
        wrap.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        wrap.add(row, BorderLayout.CENTER);
        return wrap;
    }

    private ImageIcon carImage(String path) {
        if (path == null || path.trim().isEmpty()) {
            return null;
        }
        ImageIcon icon = new ImageIcon(path.trim());
        if (icon.getIconWidth() <= 0) {
            java.net.URL url = getClass().getResource("/" + path.trim());
            if (url != null) {
                icon = new ImageIcon(url);
            }
        }
        if (icon.getIconWidth() <= 0) {
            return null;
        }
        return new ImageIcon(icon.getImage().getScaledInstance(62, 42, Image.SCALE_SMOOTH));
    }

    private JPanel pill(String status) {
        Color bg = new Color(0xE7F7EE);
        Color fg = new Color(0x1F9D55);
        if (status.equals("Pending")) {
            bg = new Color(0xFFF4E0);
            fg = new Color(0xB26A00);
        } else if (status.equals("Cancelled")) {
            bg = new Color(0xFDECEC);
            fg = new Color(0xC0392B);
        }

        Round r = new Round(bg, null, 10);
        r.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 2));
        r.add(text(status, fg, Font.BOLD, 12));
        return r;
    }

    private boolean matches(String status) {
        if (filter.equals("All")) {
            return true;
        }
        if (filter.equals("Paid")) {
            return !status.equals("Pending") && !status.equals("Cancelled");
        }
        return filter.equals(status);
    }

    // drawing the list again after a filter change
    private void rebuild() {
        chips.removeAll();
        for (String f : new String[]{"All", "Paid", "Pending", "Cancelled"}) {
            chips.add(chip(f));
        }

        list.removeAll();
        boolean any = false;
        for (String[] r : data) {
            if (matches(r[3])) {
                list.add(bookingRow(r[0], r[1], r[2], r[3], r[4], r[5]));
                any = true;
            }
        }
        if (!any) {
            JLabel empty = text("No bookings yet", Theme.SUBTITLE, Font.PLAIN, 13);
            empty.setBorder(BorderFactory.createEmptyBorder(18, 4, 0, 0));
            list.add(empty);
        }
        chips.revalidate();
        chips.repaint();
        list.revalidate();
        list.repaint();
    }

    private void addRow(String name, String dates, String price, String status, String path, String contact) {
        data.add(new String[]{name, dates, price, status, path, contact});
    }

    // reading the bookings from the database
    private void loadBookings() {
        if (conn == null) {
            return;
        }
        String sql = "SELECT v.Brand + ' ' + v.Model, b.start_datetime, b.end_datetime, "
                + "b.total_cost, b.booking_status, v.Image_Path, "
                + "o.City, o.Street, o.Building_No, p.Phone_Number "
                + "FROM Booking b JOIN Vehicle v ON v.Vehicle_ID = b.vehicle_id "
                + "LEFT JOIN Owner o ON o.Owner_ID = v.owner_id "
                + "LEFT JOIN (SELECT Owner_ID, MIN(Phone_Number) AS Phone_Number "
                + "FROM Owner_Phone GROUP BY Owner_ID) p ON p.Owner_ID = o.Owner_ID "
                + "WHERE b.user_id = ? ORDER BY b.start_datetime DESC";
        SimpleDateFormat f = new SimpleDateFormat("d MMM");
        SimpleDateFormat y = new SimpleDateFormat("yyyy");
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Timestamp s = rs.getTimestamp(2);
                Timestamp e = rs.getTimestamp(3);
                long days = ChronoUnit.DAYS.between(s.toLocalDateTime().toLocalDate(),
                        e.toLocalDateTime().toLocalDate()) + 1;
                String dates = f.format(s) + " - " + f.format(e) + " " + y.format(e)
                        + " \u00b7 " + days + " days";
                String status = rs.getString(5);
                String contact = "";
                if ("Confirmed".equals(status) || "Active".equals(status) || "Completed".equals(status)) {
                    contact = ownerContact(rs.getString(7), rs.getString(8), rs.getObject(9), rs.getString(10));
                }
                addRow(rs.getString(1), dates, String.format("%,d EGP", rs.getInt(4)), status, rs.getString(6), contact);
            }
        } catch (Exception ex) {
            addRow("No bookings yet", "-", "-", "-", "", "");
        }
    }

    // the owner's phone and address, shown only once a booking is approved
    private String ownerContact(String city, String street, Object building, String phone) {
        String where = "";
        if (city != null && !city.trim().isEmpty()) {
            where = city.trim();
        }
        if (street != null && !street.trim().isEmpty()) {
            where = where.isEmpty() ? street.trim() : where + ", " + street.trim();
        }
        if (building != null && !building.toString().trim().isEmpty()) {
            String no = building.toString().trim();
            where = where.isEmpty() ? "Bldg " + no : where + ", Bldg " + no;
        }
        boolean hasPhone = phone != null && !phone.trim().isEmpty();
        if (hasPhone && !where.isEmpty()) {
            return phone.trim() + " \u00b7 " + where;
        }
        if (hasPhone) {
            return phone.trim();
        }
        return where;
    }

    private class ListPanel extends JPanel implements Scrollable {
        public Dimension getPreferredScrollableViewportSize() {
            return getPreferredSize();
        }

        public int getScrollableUnitIncrement(Rectangle visible, int orientation, int direction) {
            return 18;
        }

        public int getScrollableBlockIncrement(Rectangle visible, int orientation, int direction) {
            return visible.height;
        }

        public boolean getScrollableTracksViewportWidth() {
            return true;
        }

        public boolean getScrollableTracksViewportHeight() {
            return false;
        }
    }


    // rounded panel used for the card, the rows and the pills
    private class Round extends JPanel {
        private final Color fill;
        private final Color line;
        private final int radius;

        Round(Color fill, Color line, int radius) {
            this.fill = fill;
            this.line = line;
            this.radius = radius;
            setOpaque(false);
        }

        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(fill);
            g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);
            if (line != null) {
                g2.setColor(line);
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);
            }
            super.paintComponent(g);
        }
    }

    // the thin scrollbar
    private class SlimScroll extends javax.swing.plaf.basic.BasicScrollBarUI {
        @Override
        protected void configureScrollBarColors() {
            thumbColor = new Color(0xD8DEE9);
            trackColor = Color.WHITE;
        }

        @Override
        protected JButton createDecreaseButton(int orientation) {
            return empty();
        }

        @Override
        protected JButton createIncreaseButton(int orientation) {
            return empty();
        }

        private JButton empty() {
            JButton b = new JButton();
            b.setPreferredSize(new Dimension(0, 0));
            return b;
        }

        @Override
        protected void paintTrack(Graphics g, JComponent c, Rectangle r) {
        }

        @Override
        protected void paintThumb(Graphics g, JComponent c, Rectangle r) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(thumbColor);
            g2.fillRoundRect(r.x + 1, r.y, r.width - 2, r.height, 8, 8);
        }
    }
}
