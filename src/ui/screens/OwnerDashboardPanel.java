package ui.screens;

import ui.*;
import javax.swing.*;
import java.awt.*;
import java.awt.geom.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.time.format.*;
import java.util.*;
import java.util.List;

public class OwnerDashboardPanel extends JPanel {

    private final Connection conn;
    private final String userId;

    private double totalEarnings;
    private double thisMonth;
    private double thisYear;
    private int vehicleCount;
    private double rating;
    private final Map<YearMonth, Double> monthly = new LinkedHashMap<>();
    private final List<Payout> payouts = new ArrayList<>();

    public OwnerDashboardPanel(Connection conn, String userId) {
        this.conn = conn;
        this.userId = userId;

        setOpaque(false);
        setLayout(new BorderLayout(0, 17));

        load();

        add(createStatsRow(), BorderLayout.NORTH);
        add(createLowerRow(), BorderLayout.CENTER);
    }

    private static final String PAID = " FROM Payment p "
            + "JOIN BOOKING b ON b.Booking_ID = p.Booking_ID "
            + "JOIN Vehicle v ON v.Vehicle_ID = b.vehicle_id "
            + "WHERE v.owner_id = ? AND p.payment_status = 'Paid'";

    private Font font(int style, int size) {
        return new Font(Theme.FAMILY, style, size);
    }

    private JLabel text(String value, Color color, int style, int size) {
        JLabel label = new JLabel(value);
        label.setForeground(color);
        label.setFont(font(style, size));
        return label;
    }

    private JLabel emptyLabel(String value) {
        JLabel label = text(value, Theme.SUBTITLE, Font.PLAIN, 12);
        label.setHorizontalAlignment(SwingConstants.CENTER);
        return label;
    }

    // the four numbers on top
    private JPanel createStatsRow() {
        JPanel row = new JPanel(new GridLayout(1, 4, 14, 0));
        row.setOpaque(false);
        row.setPreferredSize(new Dimension(0, 84));

        row.add(createStatCard("Total earnings", money(totalEarnings), new WalletIcon()));
        row.add(createStatCard("This month", money(thisMonth), new CalendarIcon()));
        row.add(createStatCard("Vehicles", String.valueOf(vehicleCount), new CarIcon()));
        row.add(createStatCard("Rating", rating > 0 ? String.format(Locale.US, "%.1f", rating) : "-",
                new StarIcon()));
        return row;
    }

    private JPanel createStatCard(String label, String value, Icon icon) {
        RoundedCard card = new RoundedCard();
        card.setLayout(new BorderLayout());
        card.setBorder(BorderFactory.createEmptyBorder(12, 13, 12, 13));

        JPanel iconRow = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        iconRow.setOpaque(false);
        iconRow.add(new JLabel(icon));

        JPanel text = new JPanel();
        text.setOpaque(false);
        text.setLayout(new BoxLayout(text, BoxLayout.Y_AXIS));

        JPanel valueRow = new JPanel();
        valueRow.setOpaque(false);
        valueRow.setLayout(new BoxLayout(valueRow, BoxLayout.X_AXIS));
        JLabel number = text(value, Theme.NAVY, Font.BOLD, 17);
        JLabel suffix = text(label.toLowerCase().contains("earning") || label.toLowerCase().contains("month")
                ? " EGP" : "", Theme.SUBTITLE, Font.PLAIN, 9);
        valueRow.add(number);
        valueRow.add(suffix);
        valueRow.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel caption = text(label, Theme.SUBTITLE, Font.PLAIN, 11);
        caption.setBorder(BorderFactory.createEmptyBorder(2, 0, 0, 0));
        caption.setAlignmentX(Component.LEFT_ALIGNMENT);

        text.add(valueRow);
        text.add(caption);

        card.add(iconRow, BorderLayout.NORTH);
        card.add(text, BorderLayout.SOUTH);
        return card;
    }

    // earnings chart and recent payouts
    private JPanel createLowerRow() {
        JPanel row = new JPanel(new GridLayout(1, 2, 17, 0));
        row.setOpaque(false);

        RoundedCard earnings = new RoundedCard();
        earnings.setLayout(new BorderLayout());
        earnings.setBorder(BorderFactory.createEmptyBorder(14, 14, 12, 14));
        earnings.add(heading("Earnings", "Last six months, in EGP"), BorderLayout.NORTH);
        String empty = monthly.isEmpty() ? "No payouts yet."
                : !hasRecentPayout() ? "Nothing in the last six months." : null;
        if (empty == null) {
            earnings.add(new BarChart(lastSixMonths()), BorderLayout.CENTER);
        } else {
            earnings.add(emptyLabel(empty), BorderLayout.CENTER);
        }

        row.add(earnings);
        row.add(createPayoutsCard());
        return row;
    }

    private JPanel heading(String title, String subtitle) {
        JPanel box = new JPanel();
        box.setOpaque(false);
        box.setLayout(new BoxLayout(box, BoxLayout.Y_AXIS));
        box.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));

        JLabel t = text(title, Theme.NAVY, Font.BOLD, 16);
        JLabel s = text(subtitle, Theme.SUBTITLE, Font.PLAIN, 11);
        s.setBorder(BorderFactory.createEmptyBorder(3, 0, 0, 0));

        box.add(t);
        box.add(s);
        return box;
    }

    private JPanel createPayoutsCard() {
        RoundedCard card = new RoundedCard();
        card.setLayout(new BorderLayout());
        card.setBorder(BorderFactory.createEmptyBorder(14, 14, 12, 14));

        card.add(heading("Recent payouts", "Every payout, newest first."), BorderLayout.NORTH);

        JPanel list = new JPanel();
        list.setOpaque(false);
        list.setLayout(new BoxLayout(list, BoxLayout.Y_AXIS));

        if (payouts.isEmpty()) {
            JLabel empty = emptyLabel("No payouts yet.");
            empty.setBorder(BorderFactory.createEmptyBorder(14, 0, 0, 0));
            list.add(empty);
        } else {
            for (Payout p : payouts) {
                list.add(createPayoutRow(p));
                list.add(Box.createVerticalStrut(9));
            }
            list.add(Box.createVerticalGlue());
        }

        JLabel note = text("Paid out on the 1st of each month.", Theme.SUBTITLE, Font.PLAIN, 11);
        note.setBorder(BorderFactory.createEmptyBorder(2, 0, 10, 0));

        JPanel total = new JPanel(new BorderLayout());
        total.setOpaque(false);
        total.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
        JLabel totalLabel = text("Paid out in " + YearMonth.now().getYear(),
                Theme.SUBTITLE, Font.PLAIN, 11);
        JLabel totalValue = text(money(thisYear) + " EGP", Theme.NAVY, Font.BOLD, 14);
        total.add(totalLabel, BorderLayout.WEST);
        total.add(totalValue, BorderLayout.EAST);

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setOpaque(false);
        bottom.add(note, BorderLayout.NORTH);
        bottom.add(total, BorderLayout.SOUTH);

        JScrollPane scroll = new JScrollPane(list);
        scroll.setBorder(null);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        scroll.getVerticalScrollBar().setPreferredSize(new Dimension(6, 0));
        scroll.getVerticalScrollBar().setUI(new SlimScroll());

        card.add(scroll, BorderLayout.CENTER);
        card.add(bottom, BorderLayout.SOUTH);
        return card;
    }

    private JPanel createPayoutRow(Payout p) {
        JPanel row = new JPanel(new BorderLayout());
        row.setOpaque(false);
        row.setAlignmentX(Component.LEFT_ALIGNMENT);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 34));
        row.setBorder(BorderFactory.createEmptyBorder(0, 0, 6, 0));

        JLabel car = text(p.car, Theme.NAVY, Font.BOLD, 13);
        JLabel date = text(p.date, Theme.SUBTITLE, Font.PLAIN, 10);
        date.setBorder(BorderFactory.createEmptyBorder(0, 7, 0, 6));
        JLabel amount = text(money(p.amount), Theme.NAVY, Font.BOLD, 13);

        JPanel line = new JPanel();
        line.setBackground(Theme.CARD_BORDER);
        line.setPreferredSize(new Dimension(0, 1));

        JPanel box = new JPanel(new BorderLayout());
        box.setOpaque(false);
        box.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        box.setAlignmentX(Component.LEFT_ALIGNMENT);
        box.add(row, BorderLayout.CENTER);
        box.add(line, BorderLayout.SOUTH);

        row.add(car, BorderLayout.WEST);
        row.add(date, BorderLayout.CENTER);
        row.add(amount, BorderLayout.EAST);
        return box;
    }

    // reading the numbers from the database
    private void load() {
        if (conn == null || userId == null) {
            sampleData();
            return;
        }
        String total = "SELECT COALESCE(SUM(p.amount), 0)" + PAID;
        totalEarnings = sum(total);
        thisMonth = sum(total + " AND YEAR(p.payment_date) = YEAR(GETDATE())"
                + " AND MONTH(p.payment_date) = MONTH(GETDATE())");
        thisYear = sum(total + " AND YEAR(p.payment_date) = YEAR(GETDATE())");
        vehicleCount = (int) sum("SELECT COUNT(*) FROM Vehicle WHERE owner_id = ?");
        rating = sum("SELECT COALESCE(AVG(CAST(r.rating AS FLOAT)), 0) FROM Review r "
                + "JOIN Vehicle v ON v.Vehicle_ID = r.vehicle_id WHERE v.owner_id = ?");

        loadMonthly();
        loadPayouts();
    }

    private double sum(String sql) {
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getDouble(1);
                }
            }
        } catch (Exception ignored) {
        }
        return 0;
    }

    private void loadMonthly() {
        String sql = "SELECT YEAR(p.payment_date) AS y, MONTH(p.payment_date) AS m, SUM(p.amount) AS total"
                + PAID + " GROUP BY YEAR(p.payment_date), MONTH(p.payment_date)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    monthly.put(YearMonth.of(rs.getInt("y"), rs.getInt("m")), rs.getDouble("total"));
                }
            }
        } catch (Exception ignored) {
        }
    }

    private void loadPayouts() {
        String sql = "SELECT v.Brand, v.Model, p.payment_date, p.amount" + PAID
                + " ORDER BY p.payment_date DESC";
        SimpleDateFormat format = new SimpleDateFormat("d MMMM yyyy", Locale.ENGLISH);
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    payouts.add(new Payout(shortName(rs.getString("Brand"), rs.getString("Model")),
                            format.format(rs.getTimestamp("payment_date")),
                            rs.getDouble("amount")));
                }
            }
        } catch (Exception ignored) {
        }
    }

    private String shortName(String brand, String model) {
        if (model == null) {
            return brand == null ? "-" : brand;
        }
        if (!model.isEmpty() && Character.isDigit(model.charAt(0))) {
            return brand + " " + model;
        }
        return model;
    }

    private void sampleData() {
        totalEarnings = 1400;
        thisMonth = 320;
        thisYear = 1400;
        vehicleCount = 3;
        rating = 4.8;
        YearMonth now = YearMonth.now();
        double[] values = {120, 260, 180, 240, 280, 320};
        for (int i = 0; i < values.length; i++) {
            monthly.put(now.minusMonths(values.length - 1 - i), values[i]);
        }
        payouts.add(new Payout("Corolla", "15 December 2026", 150));
        payouts.add(new Payout("BMW 320i", "21 November 2026", 80));
        payouts.add(new Payout("C-Class", "4 November 2026", 180));
        payouts.add(new Payout("Corolla", "19 October 2026", 50));
    }

    private List<YearMonth> lastSixMonths() {
        List<YearMonth> months = new ArrayList<>();
        YearMonth now = YearMonth.now();
        for (int i = 5; i >= 0; i--) {
            months.add(now.minusMonths(i));
        }
        return months;
    }

    private boolean hasRecentPayout() {
        for (YearMonth month : lastSixMonths()) {
            if (monthly.getOrDefault(month, 0.0) > 0) {
                return true;
            }
        }
        return false;
    }

    private String money(double value) {
        return String.format(Locale.US, "%,.0f", value);
    }

    // the six bars
    private class BarChart extends JPanel {

        private final List<YearMonth> months;

        BarChart(List<YearMonth> months) {
            this.months = months;
            setOpaque(false);
        }

        protected void paintComponent(Graphics graphics) {
            super.paintComponent(graphics);
            Graphics2D g = (Graphics2D) graphics.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

            int width = getWidth();
            int height = getHeight();
            int labelHeight = 18;
            int valueHeight = 15;
            int baseline = height - labelHeight;
            int top = valueHeight;

            double max = 1;
            int highlight = -1;
            for (int i = 0; i < months.size(); i++) {
                double value = monthly.getOrDefault(months.get(i), 0.0);
                max = Math.max(max, value);
                if (value > 0) {
                    highlight = i;
                }
            }

            int inset = 8;
            int usable = width - inset * 2;
            int barWidth = (usable - 5 * (months.size() - 1)) / months.size();
            barWidth = Math.max(10, Math.min(barWidth, 40));
            int gap = 0;
            if (months.size() > 1) {
                gap = (usable - barWidth * months.size()) / (months.size() - 1);
            }
            boolean showYear = months.get(months.size() - 1).getYear() != YearMonth.now().getYear();

            g.setFont(new Font(Theme.FAMILY, Font.BOLD, 10));
            for (int i = 0; i < months.size(); i++) {
                YearMonth month = months.get(i);
                double value = monthly.getOrDefault(month, 0.0);
                int barHeight = (int) Math.round((baseline - top) * (value / max));
                int x = inset + i * (barWidth + gap);
                int y = baseline - barHeight;

                if (value > 0) {
                    g.setColor(i == highlight ? Theme.SELECTED : new Color(0xD3E1F2));
                    g.fillRoundRect(x, y, barWidth, Math.max(barHeight, 3), 6, 6);
                }

                if (value > 0) {
                    g.setColor(Theme.NAVY);
                    String valueText = money(value);
                    int valueWidth = g.getFontMetrics().stringWidth(valueText);
                    g.drawString(valueText, x + (barWidth - valueWidth) / 2, y - 5);
                }

                g.setColor(Theme.SUBTITLE);
                g.setFont(new Font(Theme.FAMILY, Font.PLAIN, 11));
                String monthText = month.getMonth().getDisplayName(TextStyle.SHORT, Locale.ENGLISH);
                if (showYear) {
                    monthText = monthText + " " + String.valueOf(month.getYear()).substring(2);
                }
                int monthWidth = g.getFontMetrics().stringWidth(monthText);
                g.drawString(monthText, x + (barWidth - monthWidth) / 2, baseline + 13);
                g.setFont(new Font(Theme.FAMILY, Font.BOLD, 10));
            }

            g.setColor(Theme.CARD_BORDER);
            g.drawLine(inset, baseline, width - inset, baseline);
            g.dispose();
        }
    }

    // rounded card and the four icons
    private static class RoundedCard extends JPanel {
        RoundedCard() {
            setOpaque(false);
        }

        protected void paintComponent(Graphics graphics) {
            Graphics2D g = (Graphics2D) graphics.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g.setColor(new Color(0, 0, 0, 8));
            g.fillRoundRect(1, 2, getWidth() - 2, getHeight() - 3, 16, 16);
            g.setColor(Color.WHITE);
            g.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 2, 16, 16);
            g.setColor(Theme.CARD_BORDER);
            g.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 2, 16, 16);
            g.dispose();
            super.paintComponent(graphics);
        }
    }

    private abstract static class Glyph implements Icon {
        public int getIconWidth() {
            return 26;
        }

        public int getIconHeight() {
            return 26;
        }

        public void paintIcon(Component c, Graphics graphics, int x, int y) {
            Graphics2D g = (Graphics2D) graphics.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g.translate(x, y);
            g.setColor(new Color(0xEAF1FB));
            g.fillOval(0, 0, 26, 26);
            g.setColor(new Color(0x2A6FC4));
            g.setStroke(new BasicStroke(1.6f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            draw(g);
            g.dispose();
        }

        abstract void draw(Graphics2D g);
    }

    private static class WalletIcon extends Glyph {
        void draw(Graphics2D g) {
            g.drawRoundRect(6, 9, 14, 9, 3, 3);
            g.drawLine(6, 12, 20, 12);
            g.fillOval(15, 13, 3, 3);
        }
    }

    private static class CalendarIcon extends Glyph {
        void draw(Graphics2D g) {
            g.drawRoundRect(6, 8, 14, 11, 3, 3);
            g.drawLine(6, 12, 20, 12);
            g.drawLine(10, 6, 10, 9);
            g.drawLine(16, 6, 16, 9);
        }
    }

    private static class CarIcon extends Glyph {
        void draw(Graphics2D g) {
            Path2D body = new Path2D.Double();
            body.moveTo(6, 16);
            body.lineTo(7.5, 12);
            body.lineTo(11, 10);
            body.lineTo(15, 10);
            body.lineTo(18.5, 12);
            body.lineTo(20, 16);
            g.draw(body);
            g.drawLine(6, 16, 20, 16);
            g.fillOval(8, 16, 3, 3);
            g.fillOval(15, 16, 3, 3);
        }
    }

    private static class StarIcon extends Glyph {
        void draw(Graphics2D g) {
            Path2D star = new Path2D.Double();
            double cx = 13, cy = 13.5, outer = 6.5, inner = 2.9;
            for (int i = 0; i < 10; i++) {
                double angle = -Math.PI / 2 + i * Math.PI / 5;
                double r = i % 2 == 0 ? outer : inner;
                double px = cx + Math.cos(angle) * r;
                double py = cy + Math.sin(angle) * r;
                if (i == 0) {
                    star.moveTo(px, py);
                } else {
                    star.lineTo(px, py);
                }
            }
            star.closePath();
            g.draw(star);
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

    private static class Payout {
        final String car;
        final String date;
        final double amount;

        Payout(String car, String date, double amount) {
            this.car = car;
            this.date = date;
            this.amount = amount;
        }
    }

}
