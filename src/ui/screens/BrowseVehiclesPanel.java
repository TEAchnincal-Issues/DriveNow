package ui.screens;

import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import ui.Theme;
import ui.App;

public class BrowseVehiclesPanel extends JPanel {
    private Connection conn;
    private String userId;
    private JPanel cardsGrid;
    private JTextField searchField;
    public BrowseVehiclesPanel(Connection conn, String userId) {
        this.conn=conn;
        this.userId=userId;
        setLayout(new BorderLayout());
        setBackground(Theme.BACKGROUND);
        add(Navbar(),BorderLayout.NORTH);
        add(Sidebar(),BorderLayout.WEST);
        add(ContentArea(), BorderLayout.CENTER);
        loadVehicles("");
    }
    private JPanel Navbar(){
        JPanel navbar=new JPanel(new BorderLayout());
        navbar.setBackground(Theme.NAVY);
        navbar.setPreferredSize(new Dimension(0,70));
        
        JPanel left=new JPanel(new FlowLayout(FlowLayout.LEFT,10,0));
        left.setOpaque(false);
        left.setBorder(new EmptyBorder(18,20,0,0));
        JLabel logo = loadIconLabel("images/icons/car.png", 26, 20);
        JLabel wordmark = new JLabel("DriveNow");
        wordmark.setForeground(Color.WHITE);
        wordmark.setFont(new Font(Theme.FAMILY, Font.BOLD, 21));
        left.add(logo);
        left.add(wordmark);
        
        JPanel right=new JPanel(new GridBagLayout());
        right.setOpaque(false);
        right.setBorder(new EmptyBorder(0, 0, 0, 20));
        JButton avatarBtn=createCircleIconButton("images/icons/person.png", 34);
        avatarBtn.setToolTipText("Profile");
        avatarBtn.addActionListener(e -> App.open(new ProfilePanel(conn, userId)));
        right.add(avatarBtn);
        
        navbar.add(left,BorderLayout.WEST);
        navbar.add(right,BorderLayout.EAST);
        return navbar;
    }
    private JLabel loadIconLabel(String path, int w, int h) {
    ImageIcon icon=loadIcon(path, w, h);
    return new JLabel(icon);
    }
    private ImageIcon loadIcon(String path, int w, int h) {
      java.io.File f = new java.io.File(path);
      if (!f.exists()) return null;
      return new ImageIcon(new ImageIcon(f.getAbsolutePath()).getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH));
    }
    private JButton createCircleIconButton(String path, int size) {
    ImageIcon icon=loadIcon(path, 16, 16);
    JButton btn=new JButton() {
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

    JPanel topBox=new JPanel();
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
    topBox.add(createSidebarButton("My Profile", "images/icons/person.png", false, ()->App.open(new ProfilePanel(conn, userId))));
    topBox.add(Box.createVerticalStrut(8));
    topBox.add(createSidebarButton("Payment and Reviews", "images/icons/card.png", false, ()->App.open(new PaymentPanel(conn, userId))));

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
    if (icon!=null) btn.setIcon(icon);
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
    try(PreparedStatement ps=conn.prepareStatement(userSql)) {
        ps.setString(1, id);
        try (ResultSet rs=ps.executeQuery()) {
            if (rs.next()) {
                String name=formatFullName(rs.getString("First_Name"), rs.getString("Last_Name"));
                if (!name.isEmpty()) {
                    return new String[]{name, "User account"};
                }
            }
        }
    } catch(SQLException ex) {
        ex.printStackTrace();
    }
    return new String[]{defaultName, defaultRole};
  }
  private String formatFullName(String first, String last) {
    String f=first != null ? first.trim() : "";
    String l=last != null ? last.trim() : "";
    return (f+" " +l).trim();
  }
  private String getInitials(String name) {
    if (name == null || name.isBlank()) return "U";
    String[] parts = name.trim().split("\\s+");
    if (parts.length >= 2) {
        return ("" + parts[0].charAt(0) + parts[1].charAt(0)).toUpperCase();
    }
    return parts[0].substring(0, Math.min(2, parts[0].length())).toUpperCase();
  }
  
  private JPanel ContentArea() {
    JPanel outer = new JPanel(new BorderLayout());
    outer.setBackground(Theme.NAVY);
    JPanel sheet = new JPanel(new BorderLayout(0, 20)) {
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int r = 28;
            java.awt.geom.Path2D path = new java.awt.geom.Path2D.Double();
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

    JPanel header = new JPanel(new BorderLayout(16, 0));
    header.setOpaque(false);
    JPanel titleBox = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
    titleBox.setOpaque(false);
    JLabel titleIcon = loadIconLabel("images/icons/car-navy.png", 24, 20);
    JLabel title = new JLabel("Browse Vehicles");
    title.setFont(new Font(Theme.FAMILY, Font.BOLD, 24));
    title.setForeground(Theme.NAVY);
    titleBox.add(titleIcon);
    titleBox.add(title);

    JPanel searchBox = new JPanel(new BorderLayout());
    searchBox.setOpaque(false);
    searchBox.setPreferredSize(new Dimension(330, 40));
    searchField=new JTextField();
    searchField.setFont(new Font(Theme.FAMILY, Font.PLAIN, 13));
    searchField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.CARD_BORDER, 1, true),
            new EmptyBorder(0, 12, 0, 12)
    ));
    searchField.setText("Search by brand...");
    searchField.setForeground(Theme.SUBTITLE);
    searchField.addFocusListener(new java.awt.event.FocusAdapter() {
    @Override
    public void focusGained(java.awt.event.FocusEvent e) {
        if (searchField.getText().equals("Search by brand...")) {
            searchField.setText("");
            searchField.setForeground(Theme.NAVY);
        }
    }
    @Override
    public void focusLost(java.awt.event.FocusEvent e) {
        if (searchField.getText().trim().isEmpty()) {
            searchField.setText("Search by brand...");
            searchField.setForeground(Theme.SUBTITLE);
        }
    }
   });
    searchField.addActionListener(e -> loadVehicles(searchField.getText().trim()));
    JButton searchBtn=new JButton() {
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(Theme.SELECTED);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
            super.paintComponent(g);
            g2.dispose();
        }
    };
    searchBtn.setPreferredSize(new Dimension(44, 40));
    searchBtn.setContentAreaFilled(false);
    searchBtn.setBorderPainted(false);
    searchBtn.setFocusPainted(false);
    searchBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    ImageIcon searchIcon = loadIcon("images/icons/search.png", 16, 16);
    searchBtn.setIcon(searchIcon);
    searchBtn.addActionListener(e -> loadVehicles(searchField.getText().trim()));
    searchBox.add(searchField, BorderLayout.CENTER);
    searchBox.add(searchBtn, BorderLayout.EAST);
    header.add(titleBox, BorderLayout.WEST);
    header.add(searchBox, BorderLayout.EAST);

    cardsGrid = new JPanel(new GridLayout(0, 3, 20, 20));
    cardsGrid.setOpaque(false);
    cardsGrid.setBorder(new EmptyBorder(4, 4, 12, 4));
    JPanel gridWrapper = new JPanel(new BorderLayout());
    gridWrapper.setOpaque(false);
    gridWrapper.add(cardsGrid, BorderLayout.NORTH);
    JScrollPane scroll = new JScrollPane(gridWrapper);
    scroll.setBorder(null);
    scroll.setOpaque(false);
    scroll.getViewport().setOpaque(false);
    scroll.getVerticalScrollBar().setUnitIncrement(16);

    sheet.add(header, BorderLayout.NORTH);
    sheet.add(scroll, BorderLayout.CENTER);
    outer.add(sheet, BorderLayout.CENTER);
    return outer;
}
  private void loadVehicles(String brandQuery) {
    cardsGrid.removeAll();
    String query = brandQuery==null?"":brandQuery.trim();
    if (query.equals("Search by brand...")) query = "";
   String sql = "SELECT v.Vehicle_ID, v.Brand, v.Model, v.Price_Per_Day, v.Image_Path, o.City "
           + "FROM Vehicle v "
           + "LEFT JOIN Owner o ON v.owner_id = o.Owner_ID "
           + "WHERE v.Availability = 'Available' "
           + (query.isEmpty() ? "" : "AND v.Brand LIKE ? ")
           + "ORDER BY v.Vehicle_Number ASC";
    try(PreparedStatement ps=conn.prepareStatement(sql)) {
        if (!query.isEmpty())  ps.setString(1, "%" + query + "%");
    try(ResultSet rs=ps.executeQuery()) {
        boolean any = false;
        while (rs.next()) {
            any = true;
            String id = rs.getString("Vehicle_ID");
            String brand = rs.getString("Brand");
            String model = rs.getString("Model");
            int price = rs.getInt("Price_Per_Day");
            String imagePath = rs.getString("Image_Path");
            String city = rs.getString("City");
            cardsGrid.add(createVehicleCard(id, brand, model, price, imagePath, city));
        }
        if (!any) {
            JLabel empty = new JLabel("No matching vehicles found.");
            empty.setFont(new Font(Theme.FAMILY, Font.PLAIN, 14));
            empty.setForeground(Theme.SUBTITLE);
            cardsGrid.add(empty);
        }
    }
   }catch(SQLException ex) {
        ex.printStackTrace();
        JLabel err= new JLabel("Failed to load vehicles.");
        err.setFont(new Font(Theme.FAMILY, Font.PLAIN, 14));
        err.setForeground(Theme.SUBTITLE);
        cardsGrid.add(err);
    }
    refreshCardsGrid();
  }
  private void refreshCardsGrid() {
    cardsGrid.revalidate();
    cardsGrid.repaint();
  }
  private JPanel createVehicleCard(String vehicleId, String brand, String model, int price, String imagePath, String city) {
    JPanel card=new JPanel(new BorderLayout(0, 12)) {
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(Color.WHITE);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 16, 16);
            g2.setColor(Theme.CARD_BORDER);
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 16, 16);
            g2.dispose();
        }
    };
    card.setOpaque(false);
    card.setBorder(new EmptyBorder(14, 14, 14, 14));
    ImageIcon img=loadVehicleImage(imagePath);
    JLabel imgLbl= new JLabel("",SwingConstants.CENTER);
    if(img!=null)imgLbl.setIcon(img);
    else{
        imgLbl.setText("No Image");
        imgLbl.setForeground(Theme.SUBTITLE);
    }
    imgLbl.setPreferredSize(new Dimension(0, 145));
    JPanel info=new JPanel();
    info.setLayout(new BoxLayout(info, BoxLayout.Y_AXIS));
    info.setOpaque(false);
    JPanel name_city=new JPanel(new BorderLayout());
    JLabel nameLbl = new JLabel(brand + " " + model);
    nameLbl.setFont(new Font(Theme.FAMILY, Font.BOLD, 15));
    nameLbl.setForeground(Theme.NAVY);
    String displayCity = (city != null && !city.isBlank()) ? city.trim() : "Location not specified";
    JLabel cityLbl = new JLabel(displayCity);
    cityLbl.setFont(new Font(Theme.FAMILY, Font.PLAIN, 12));
    cityLbl.setForeground(Theme.SUBTITLE);
    cityLbl.setAlignmentX(Component.LEFT_ALIGNMENT);
     cityLbl.setBorder(new EmptyBorder(2, 0, 2, 0));
    JPanel priceRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 4));
    priceRow.setOpaque(false);
    priceRow.setAlignmentX(Component.LEFT_ALIGNMENT);
    JLabel priceLbl=new JLabel(price + " EGP");
    priceLbl.setFont(new Font(Theme.FAMILY, Font.BOLD, 16));
    priceLbl.setForeground(Theme.NAVY);
    JLabel perDayLbl = new JLabel("/ day");
    perDayLbl.setFont(new Font(Theme.FAMILY, Font.PLAIN, 12));
    perDayLbl.setForeground(Theme.SUBTITLE);
    priceRow.add(priceLbl);
    priceRow.add(perDayLbl);
    name_city.setAlignmentX(Component.LEFT_ALIGNMENT);
    name_city.setOpaque(false);
    name_city.add(nameLbl,BorderLayout.WEST);
    name_city.add(cityLbl,BorderLayout.EAST);
    info.add(name_city);
    info.add(priceRow);
      
    JButton detailsBtn = new JButton("View Details") {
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
    detailsBtn.addActionListener(e->App.open(new VehicleDetailsPanel(conn, vehicleId, userId)));
    detailsBtn.setPreferredSize(new Dimension(0, 38));
    detailsBtn.setForeground(Color.WHITE);
    detailsBtn.setFont(new Font(Theme.FAMILY, Font.BOLD, 13));
    detailsBtn.setContentAreaFilled(false);
    detailsBtn.setBorderPainted(false);
    detailsBtn.setFocusPainted(false);
    detailsBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    card.add(imgLbl, BorderLayout.NORTH);
    card.add(info, BorderLayout.CENTER);
    card.add(detailsBtn, BorderLayout.SOUTH);
    return card;
  }
  private ImageIcon loadVehicleImage(String imagePath) {
    if (imagePath==null||imagePath.isBlank()) return null;
    String normalized=imagePath.trim();
    return loadIcon(normalized, 260, 145);
  }
}
