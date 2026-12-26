package ui.screens;

import java.awt.*;
import java.awt.geom.Path2D;
import java.io.File;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.Calendar;
import java.util.Date;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import ui.App;
import ui.Theme;

public class VehicleDetailsPanel extends JPanel {
    private Connection conn;
    private String userId;
    private String vehicleId;
    private String vehicleName="Vehicle";
    private String vehicleImagePath="";
    private double pricePerDay=0;
    private double avgRating=0.0;
    private int reviewCount=0;
    private JSpinner pickupSpinner;
    private JSpinner dropoffSpinner;
    private JLabel summaryDaysLabel;
    private JLabel totalCostLabel;

    public VehicleDetailsPanel(Connection conn, String vehicleId, String userId) {
        this.conn = conn;
        this.userId = userId;
        this.vehicleId = vehicleId;
        setLayout(new BorderLayout());
        setBackground(Theme.BACKGROUND);
        add(Navbar(), BorderLayout.NORTH);
        add(Sidebar(), BorderLayout.WEST);
        loadVehicleData();
        add(ContentArea(), BorderLayout.CENTER);
    }

    private JPanel Navbar() {
        JPanel navbar = new JPanel(new BorderLayout());
        navbar.setBackground(Theme.NAVY);
        navbar.setPreferredSize(new Dimension(0, 70));

        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        left.setOpaque(false);
        left.setBorder(new EmptyBorder(18, 20, 0, 0));
        JLabel logo = loadIconLabel("images/icons/car.png", 26, 20);
        JLabel wordmark = new JLabel("DriveNow");
        wordmark.setForeground(Color.WHITE);
        wordmark.setFont(new Font(Theme.FAMILY, Font.BOLD, 21));
        left.add(logo);
        left.add(wordmark);

        JPanel right = new JPanel(new GridBagLayout());
        right.setOpaque(false);
        right.setBorder(new EmptyBorder(0, 0, 0, 20));
        JButton avatarBtn = createCircleIconButton("images/icons/person.png", 34);
        avatarBtn.setToolTipText("Profile");
        avatarBtn.addActionListener(e -> App.open(new ProfilePanel(conn, userId)));
        right.add(avatarBtn);

        navbar.add(left, BorderLayout.WEST);
        navbar.add(right, BorderLayout.EAST);
        return navbar;
    }

    private JLabel loadIconLabel(String path, int w, int h) {
        ImageIcon icon = loadIcon(path, w, h);
        return new JLabel(icon);
    }

    private ImageIcon loadIcon(String path, int w, int h) {
        if (path == null || path.isBlank()) return null;
        File f = new File(path);
        if (!f.exists()) return null;
        return new ImageIcon(new ImageIcon(f.getAbsolutePath()).getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH));
    }

    private JButton createCircleIconButton(String path, int size) {
        ImageIcon icon = loadIcon(path, 16, 16);
        JButton btn = new JButton() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Theme.DARK_GRAY);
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

    private JPanel Sidebar() {
        JPanel sidebar = new JPanel(new BorderLayout());
        sidebar.setBackground(Theme.NAVY);
        sidebar.setPreferredSize(new Dimension(220, 0));
        sidebar.setBorder(new EmptyBorder(18, 12, 16, 12));

        JPanel topBox = new JPanel();
        topBox.setLayout(new BoxLayout(topBox, BoxLayout.Y_AXIS));
        topBox.setOpaque(false);

        JLabel menuLabel = new JLabel("MENU");
        menuLabel.setFont(new Font(Theme.FAMILY, Font.BOLD, 10));
        menuLabel.setForeground(Theme.MUTED);
        menuLabel.setBorder(new EmptyBorder(0, 12, 10, 0));
        menuLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        topBox.add(menuLabel);

        topBox.add(createSidebarButton("Browse Vehicles", "images/icons/car.png", true, null));
        topBox.add(Box.createVerticalStrut(8));
        topBox.add(createSidebarButton("My Profile", "images/icons/person.png", false, () -> App.open(new ProfilePanel(conn, userId))));
        topBox.add(Box.createVerticalStrut(8));
        topBox.add(createSidebarButton("Payment and Reviews", "images/icons/card.png", false, () -> App.open(new PaymentPanel(conn, userId))));

        sidebar.add(topBox, BorderLayout.NORTH);
        String[] userInfo = loadCurrentUserInfo();
        sidebar.add(buildSidebarFooter(userInfo[0], userInfo[1]), BorderLayout.SOUTH);
        return sidebar;
    }

    private JButton createSidebarButton(String text, String iconPath, boolean active, Runnable onClick) {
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
        btn.setFont(new Font(Theme.FAMILY, active ? Font.BOLD : Font.PLAIN, 13));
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

    private JPanel buildSidebarFooter(String name, String role) {
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        footer.setOpaque(false);
        footer.setBorder(new EmptyBorder(10, 4, 0, 0));

        String initials = getInitials(name);
        JLabel badge = new JLabel(initials, SwingConstants.CENTER) {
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
        badge.setFont(new Font(Theme.FAMILY, Font.BOLD, 11));
        JPanel textBox = new JPanel();
        textBox.setLayout(new BoxLayout(textBox, BoxLayout.Y_AXIS));
        textBox.setOpaque(false);
        JLabel nameLbl = new JLabel(name);
        nameLbl.setForeground(Color.WHITE);
        nameLbl.setFont(new Font(Theme.FAMILY, Font.BOLD, 12));
        JLabel roleLbl = new JLabel(role);
        roleLbl.setForeground(Theme.MUTED);
        roleLbl.setFont(new Font(Theme.FAMILY, Font.PLAIN, 10));
        textBox.add(nameLbl);
        textBox.add(roleLbl);
        footer.add(badge);
        footer.add(textBox);
        return footer;
    }

    private String[] loadCurrentUserInfo() {
        String defaultName = "User";
        String defaultRole = "User account";
        if (conn == null || userId == null || userId.isBlank()) {
            return new String[]{defaultName, defaultRole};
        }
        String id = userId.trim();
        String userSql = "SELECT First_Name, Last_Name FROM [User] WHERE User_ID = ?";
        try (PreparedStatement ps = conn.prepareStatement(userSql)) {
            ps.setString(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String name = formatFullName(rs.getString("First_Name"), rs.getString("Last_Name"));
                    if (!name.isEmpty()) {
                        return new String[]{name, "User account"};
                    }
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return new String[]{defaultName, defaultRole};
    }

    private String formatFullName(String first, String last) {
        String f = first != null ? first.trim() : "";
        String l = last != null ? last.trim() : "";
        return (f + " " + l).trim();
    }

    private String getInitials(String name) {
        if (name == null || name.isBlank()) return "U";
        String[] parts = name.trim().split("\\s+");
        if (parts.length >= 2) {
            return ("" + parts[0].charAt(0) + parts[1].charAt(0)).toUpperCase();
        }
        return parts[0].substring(0, Math.min(2, parts[0].length())).toUpperCase();
    }
  
    private void loadVehicleData() {
        if (conn == null || vehicleId == null || vehicleId.isBlank()) return;
        String sql = "SELECT v.Brand, v.Model, v.Price_Per_Day, v.Image_Path, "
                   + "ISNULL(AVG(CAST(r.rating AS FLOAT)), 0) AS AvgRating, "
                   + "COUNT(r.Review_ID) AS ReviewCount "
                   + "FROM Vehicle v "
                   + "LEFT JOIN Review r ON v.Vehicle_ID = r.vehicle_id "
                   + "WHERE v.Vehicle_ID = ? "
                   + "GROUP BY v.Brand, v.Model, v.Price_Per_Day, v.Image_Path";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, vehicleId.trim());
            try (ResultSet rs=ps.executeQuery()) {
                if (rs.next()) {
                    String brand=rs.getString("Brand");
                    String model=rs.getString("Model");
                    vehicleName=((brand != null ? brand : "") + " " + (model != null ? model : "")).trim();
                    pricePerDay=rs.getDouble("Price_Per_Day");
                    vehicleImagePath=rs.getString("Image_Path");
                    avgRating=rs.getDouble("AvgRating");
                    reviewCount=rs.getInt("ReviewCount");
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
    private JPanel ContentArea() {
        JPanel outer = new JPanel(new BorderLayout());
        outer.setBackground(Theme.NAVY);
        JPanel sheet = new JPanel(new BorderLayout(0, 18)) {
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
        sheet.setBorder(new EmptyBorder(24, 30, 26, 30));
        sheet.add(buildHeader(), BorderLayout.NORTH);
        JPanel cardsGrid = new JPanel(new GridLayout(1, 2, 22, 0));
        cardsGrid.setOpaque(false);
        cardsGrid.add(buildVehicleCard());
        cardsGrid.add(buildBookingCard());
        sheet.add(cardsGrid, BorderLayout.CENTER);
        outer.add(sheet, BorderLayout.CENTER);
        return outer;
    }

    private JPanel buildHeader() {
        JPanel header=new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setOpaque(false);
   
        JButton backBtn=new JButton("< Back to Browse Vehicles");
        backBtn.setFont(new Font(Theme.FAMILY, Font.BOLD, 12));
        backBtn.setForeground(new Color(0x1E63B5));
        backBtn.setContentAreaFilled(false);
        backBtn.setBorderPainted(false);
        backBtn.setFocusPainted(false);
        backBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
        backBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        backBtn.addActionListener(e->App.open(new BrowseVehiclesPanel(conn, userId)));
        header.add(backBtn);
        header.add(Box.createVerticalStrut(8));

        JPanel titleRow=new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        titleRow.setOpaque(false);
        titleRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel carIcon=loadIconLabel("images/icons/calendar.png", 26, 26);
        if (carIcon.getIcon() != null) titleRow.add(carIcon);
        JLabel title=new JLabel("Book a vehicle");
        title.setFont(new Font(Theme.FAMILY, Font.BOLD, 28));
        title.setForeground(Theme.NAVY);
        titleRow.add(title);
        header.add(titleRow);
        return header;
    }
    private JPanel createRoundedCard() {
        JPanel card=new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2=(Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Color.WHITE);
                g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 18, 18);
                g2.setColor(new Color(0xE3E8F0));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 18, 18);
                g2.dispose();
            }
        };
        card.setOpaque(false);
        card.setBorder(new EmptyBorder(20, 20, 20 ,20));
        return card;
    }
    private JPanel buildVehicleCard() {
        JPanel card=createRoundedCard();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        JLabel imgLabel = new JLabel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Shape clip = new java.awt.geom.RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 14, 14);
                g2.setClip(clip);
                g2.setColor(new Color(0xF1F5F9));
                g2.fillRect(0, 0, getWidth(), getHeight());
                super.paintComponent(g2);
                g2.dispose();
            }
        };
        imgLabel.setPreferredSize(new Dimension(320, 210));
        imgLabel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 220));
        imgLabel.setHorizontalAlignment(SwingConstants.CENTER);
        imgLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        ImageIcon carImg=loadIcon(vehicleImagePath, 380, 220);
        if (carImg != null) imgLabel.setIcon(carImg);
        else {
            imgLabel.setText("No Image");
            imgLabel.setForeground(Theme.MUTED);
        }
        card.add(imgLabel);
        card.add(Box.createVerticalStrut(16));
        JLabel nameLbl=new JLabel(vehicleName);
        nameLbl.setFont(new Font(Theme.FAMILY, Font.BOLD, 21));
        nameLbl.setForeground(Theme.NAVY);
        nameLbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(nameLbl);
        card.add(Box.createVerticalStrut(8));

        JLabel priceLbl = new JLabel(formatPrice(pricePerDay)+" EGP" + " /day");
        priceLbl.setFont(new Font(Theme.FAMILY, Font.BOLD, 15));
        priceLbl.setForeground(new Color(0x1E63B5));
        priceLbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(priceLbl);
        card.add(Box.createVerticalStrut(16));

        JPanel ratingRow=new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        ratingRow.setOpaque(false);
        ratingRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        int filledStars=(int) Math.round(avgRating);
        for (int i=1;i<=5;i++) {
            JLabel star=new JLabel("★");
            star.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
            star.setForeground(i<=filledStars?new Color(0xF5B942):new Color(0xCBD5E1));
            ratingRow.add(star);
        }
        JLabel revLbl=new JLabel("  (" + reviewCount + " reviews)");
        revLbl.setFont(new Font(Theme.FAMILY, Font.PLAIN, 12));
        revLbl.setForeground(new Color(0x64748B));
        ratingRow.add(revLbl);
        card.add(ratingRow);
        
        card.add(Box.createVerticalGlue());
        return card;
    }
    private JPanel buildBookingCard() {
        JPanel card=createRoundedCard();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        Calendar cal=Calendar.getInstance();
        Date today=cal.getTime();
        cal.add(Calendar.DAY_OF_MONTH, 3);
        Date plusThree=cal.getTime();
        pickupSpinner=createDateSpinner(today);
        dropoffSpinner=createDateSpinner(plusThree);
        card.add(buildDateFieldLabel("Pick-up Date"));
        card.add(Box.createVerticalStrut(6));
        card.add(pickupSpinner);
        card.add(Box.createVerticalStrut(16));
        card.add(buildDateFieldLabel("Drop-off Date"));
        card.add(Box.createVerticalStrut(6));
        card.add(dropoffSpinner);
        card.add(Box.createVerticalStrut(12));
        summaryDaysLabel = new JLabel("3 days - " + formatPrice(pricePerDay) + " EGP per day");
        summaryDaysLabel.setFont(new Font(Theme.FAMILY, Font.PLAIN, 12));
        summaryDaysLabel.setForeground(new Color(0x64748B));
        summaryDaysLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(summaryDaysLabel);
        card.add(Box.createVerticalStrut(24));

        JPanel totalBox=new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(0xEAF0F6));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                g2.dispose();
            }
        };
        totalBox.setOpaque(false);
        totalBox.setBorder(new EmptyBorder(14, 18, 14, 18));
        totalBox.setMaximumSize(new Dimension(Integer.MAX_VALUE, 58));
        totalBox.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel totalTitle=new JLabel("Total Cost:");
        totalTitle.setFont(new Font(Theme.FAMILY, Font.BOLD, 14));
        totalTitle.setForeground(Theme.NAVY);
        totalCostLabel=new JLabel("0 EGP");
        totalCostLabel.setFont(new Font(Theme.FAMILY, Font.BOLD, 24));
        totalCostLabel.setForeground(Theme.NAVY);
        totalBox.add(totalTitle, BorderLayout.WEST);
        totalBox.add(totalCostLabel, BorderLayout.EAST);
        card.add(totalBox);
        card.add(Box.createVerticalStrut(18));

        JButton confirmBtn=new JButton("Confirm Booking") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2=(Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Theme.NAVY);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        confirmBtn.setFont(new Font(Theme.FAMILY, Font.BOLD, 15));
        confirmBtn.setForeground(Color.WHITE);
        confirmBtn.setContentAreaFilled(false);
        confirmBtn.setBorderPainted(false);
        confirmBtn.setFocusPainted(false);
        confirmBtn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));
        confirmBtn.setPreferredSize(new Dimension(0, 48));
        confirmBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
        confirmBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        confirmBtn.addActionListener(e->confirmBooking());
        card.add(confirmBtn);
        card.add(Box.createVerticalGlue());
        pickupSpinner.addChangeListener(e->updateCost());
        dropoffSpinner.addChangeListener(e->updateCost());
        updateCost();
        return card;
    }
    private JPanel buildDateFieldLabel(String text) {
        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT,4, 0));
        row.setOpaque(false);
        row.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel icon=new JLabel("\uD83D\uDCC5");
        icon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 10));
        row.add(icon);
        JLabel lbl=new JLabel(text);
        lbl.setFont(new Font(Theme.FAMILY, Font.BOLD, 13));
        lbl.setForeground(Theme.NAVY);
        row.add(lbl);
        return row;
    }

    private JSpinner createDateSpinner(Date initialDate) {
        SpinnerDateModel model=new SpinnerDateModel(initialDate, null, null, Calendar.DAY_OF_MONTH);
        JSpinner spinner=new JSpinner(model);
        JSpinner.DateEditor editor=new JSpinner.DateEditor(spinner, "dd/MM/yyyy");
        spinner.setEditor(editor);
        spinner.setFont(new Font(Theme.FAMILY, Font.PLAIN, 13));
        spinner.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        spinner.setPreferredSize(new Dimension(0, 40));
        spinner.setAlignmentX(Component.LEFT_ALIGNMENT);
        return spinner;
    }
    private long getDaysBetween() {
        Date start=(Date)pickupSpinner.getValue();
        Date end=(Date)dropoffSpinner.getValue();
        LocalDate startDate=start.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        LocalDate endDate=end.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        return ChronoUnit.DAYS.between(startDate, endDate);
    }
    private void updateCost() {
        long days=getDaysBetween();
        if (days<=0) {
            summaryDaysLabel.setText("Invalid date range - Drop-off must be after Pick-up");
            summaryDaysLabel.setForeground(new Color(0xDC2626));
            totalCostLabel.setText("0 EGP");
        } else {
            double total=days*pricePerDay;
            summaryDaysLabel.setText(days+(days==1?" day" : " days") + " - " + formatPrice(pricePerDay)+" EGP per day");
            summaryDaysLabel.setForeground(new Color(0x64748B));
            totalCostLabel.setText(formatPrice(total)+" EGP");
        }
    }
    private void confirmBooking() {
        long days=getDaysBetween();
        if (days<=0) {
            JOptionPane.showMessageDialog(this,"Drop-off date must be after Pick-up date.", "Invalid Dates", JOptionPane.WARNING_MESSAGE);
            return;
        }
        BigDecimal total=BigDecimal.valueOf(days*pricePerDay);
        String paymentMethod=promptPaymentMethod(days, total);
        if(paymentMethod==null) return;
        Timestamp startTs=new Timestamp(((Date) pickupSpinner.getValue()).getTime());
        Timestamp endTs=new Timestamp(((Date) dropoffSpinner.getValue()).getTime());
        String insertBookingSql = "INSERT INTO BOOKING (user_id, vehicle_id, start_datetime, end_datetime, booking_status, total_cost) "
                                + "OUTPUT INSERTED.Booking_ID VALUES (?, ?, ?, ?, 'Pending', ?)";
        String insertPaymentSql = "INSERT INTO Payment (Booking_ID, amount, payment_method, payment_status) "
                                + "VALUES (?, ?, ?, 'Pending')";

        try {
            conn.setAutoCommit(false);
            String newBookingId = null;
            try (PreparedStatement ps = conn.prepareStatement(insertBookingSql)) {
                ps.setString(1, userId.trim());
                ps.setString(2, vehicleId.trim());
                ps.setTimestamp(3, startTs);
                ps.setTimestamp(4, endTs);
                ps.setBigDecimal(5, total);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) newBookingId = rs.getString(1);
                }
            }
            if(newBookingId!=null) {
                try (PreparedStatement psPay = conn.prepareStatement(insertPaymentSql)) {
                    psPay.setString(1, newBookingId);
                    psPay.setBigDecimal(2, total);
                    psPay.setString(3, paymentMethod);
                    psPay.executeUpdate();
                }
            }
            conn.commit();
            showBookingSuccessDialog(newBookingId, paymentMethod, total);
        } catch (SQLException ex) {
            try {
                conn.rollback();
            } catch (SQLException ignored) {}
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Could not send booking request: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            try {
                conn.setAutoCommit(true);
            } catch (SQLException ignored) {}
        }
    }
    private String formatPrice(double value) {
        if (value==Math.floor(value)) return String.valueOf((long)value);
        return String.format("%.2f", value);
    }
    private String promptPaymentMethod(long days, BigDecimal total) {
    Window owner = SwingUtilities.getWindowAncestor(this);
    JDialog dialog = new JDialog(owner, "Select Payment Method", Dialog.ModalityType.APPLICATION_MODAL);
    dialog.setSize(420, 300);
    dialog.setLocationRelativeTo(this);
    dialog.setLayout(new BorderLayout());
    dialog.getContentPane().setBackground(Color.WHITE);
    final String[] selectedMethod = {null};

    JPanel header = new JPanel(new BorderLayout(0, 4));
    header.setBackground(Theme.NAVY);
    header.setBorder(new EmptyBorder(12, 20, 12, 20));
    JLabel title = new JLabel("Choose Payment Method");
    title.setForeground(Color.WHITE);
    title.setFont(new Font(Theme.FAMILY, Font.BOLD, 17));
    JLabel sub = new JLabel(days + (days == 1 ? " day" : " days") + "  •  Total: " + formatPrice(total.doubleValue()) + " EGP");
    sub.setForeground(new Color(0xCBD5E1));
    sub.setFont(new Font(Theme.FAMILY, Font.PLAIN, 12));
    header.add(title, BorderLayout.NORTH);
    header.add(sub, BorderLayout.SOUTH);
    dialog.add(header, BorderLayout.NORTH);
    JPanel body = new JPanel();
    body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
    body.setBackground(Color.WHITE);
    body.setBorder(new EmptyBorder(18, 20, 12, 20));
    String[] methods = {"Cash", "Credit / Debit Card", "InstaPay / Wallet"};
    ButtonGroup group = new ButtonGroup();
    JRadioButton[] radios = new JRadioButton[methods.length];
    for (int i = 0; i < methods.length; i++) {
        radios[i] = new JRadioButton(methods[i]);
        radios[i].setFont(new Font(Theme.FAMILY, Font.PLAIN, 14));
        radios[i].setForeground(Theme.NAVY);
        radios[i].setBackground(Color.WHITE);
        radios[i].setFocusPainted(false);
        radios[i].setAlignmentX(Component.LEFT_ALIGNMENT);
        radios[i].setBorder(new EmptyBorder(7, 4, 7, 4));
        if (i == 0) radios[i].setSelected(true);
        group.add(radios[i]);
        body.add(radios[i]);
    }
    dialog.add(body, BorderLayout.CENTER);
    JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 12));
    actions.setBackground(new Color(0xF8FAFC));
    JButton cancelBtn = new JButton("Cancel");
    JButton continueBtn = new JButton("Continue");
    continueBtn.setUI(new javax.swing.plaf.basic.BasicButtonUI());
    continueBtn.setOpaque(true);
    continueBtn.setContentAreaFilled(true);
    continueBtn.setBackground(Theme.NAVY);
    continueBtn.setForeground(Color.WHITE);
    continueBtn.setFocusPainted(false);
    cancelBtn.addActionListener(e -> dialog.dispose());
    continueBtn.addActionListener(e -> {
        for (int i = 0; i < radios.length; i++) {
            if (radios[i].isSelected()) {
                selectedMethod[0] = methods[i];
                break;
            }
        }
        dialog.dispose();
    });
    dialog.getRootPane().setDefaultButton(continueBtn);
    actions.add(cancelBtn);
    actions.add(continueBtn);
    dialog.add(actions, BorderLayout.SOUTH);
    dialog.setVisible(true);
    return selectedMethod[0];
  }
  private void showBookingSuccessDialog(String bookingId, String paymentMethod, BigDecimal total) {
        Window owner = SwingUtilities.getWindowAncestor(this);
        JDialog dialog = new JDialog(owner, "Booking Request Sent", Dialog.ModalityType.APPLICATION_MODAL);
        dialog.setSize(420, 275);
        dialog.setLocationRelativeTo(this);
        dialog.setResizable(false);
        dialog.setLayout(new BorderLayout());
        dialog.getContentPane().setBackground(Color.WHITE);

        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBackground(Color.WHITE);
        content.setBorder(new EmptyBorder(22, 24, 14, 24));
        JLabel title = new JLabel("Pending: request sent");
        title.setFont(new Font(Theme.FAMILY, Font.BOLD, 20));
        title.setForeground(new Color(0xF5B942));
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel noteLbl = new JLabel("Waiting for the owner's approval before confirming payment.");
        noteLbl.setFont(new Font(Theme.FAMILY, Font.PLAIN, 12));
        noteLbl.setForeground(new Color(0x64748B));
        noteLbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        JPanel infoBox = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(0xF8FAFC));
                g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 12, 12);
                g2.setColor(new Color(0xE2E8F0));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 12, 12);
                g2.dispose();
            }
        };
        infoBox.setLayout(new BoxLayout(infoBox, BoxLayout.Y_AXIS));
        infoBox.setOpaque(false);
        infoBox.setBorder(new EmptyBorder(12, 14, 12, 14));
        infoBox.setAlignmentX(Component.LEFT_ALIGNMENT);
        infoBox.setMaximumSize(new Dimension(Integer.MAX_VALUE, 110));
        JLabel idLbl = new JLabel("Booking ID: " + bookingId);
        idLbl.setFont(new Font(Theme.FAMILY, Font.BOLD, 13));
        idLbl.setForeground(Theme.NAVY);
        idLbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel methodLbl = new JLabel("Payment Method: " + paymentMethod + " (Pending)");
        methodLbl.setFont(new Font(Theme.FAMILY, Font.PLAIN, 13));
        methodLbl.setForeground(new Color(0x475569));
        methodLbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel totalLbl = new JLabel("Total: " + formatPrice(total.doubleValue()) + " EGP");
        totalLbl.setFont(new Font(Theme.FAMILY, Font.PLAIN, 13));
        totalLbl.setForeground(new Color(0x475569));
        totalLbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        infoBox.add(idLbl);
        infoBox.add(Box.createVerticalStrut(6));
        infoBox.add(methodLbl);
        infoBox.add(Box.createVerticalStrut(4));
        infoBox.add(totalLbl);
        content.add(title);
        content.add(Box.createVerticalStrut(4));
        content.add(noteLbl);
        content.add(Box.createVerticalStrut(14));
        content.add(infoBox);
        dialog.add(content, BorderLayout.CENTER);

        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 12));
        footer.setOpaque(false);
        JButton okBtn = new JButton("Go to Payments");
        okBtn.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        okBtn.setOpaque(true);
        okBtn.setContentAreaFilled(true);
        okBtn.setBackground(Theme.NAVY);
        okBtn.setForeground(Color.WHITE);
        okBtn.setFocusPainted(false);
        okBtn.addActionListener(e -> {
            dialog.dispose();
            App.open(new PaymentPanel(conn, userId));
        });
        footer.add(okBtn);
        dialog.add(footer, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }
}