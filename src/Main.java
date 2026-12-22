import db.DBConnection;
import ui.App;
import ui.screens.LoginPanel;

import javax.swing.*;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                try {
                    UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                } catch (Exception ignored) {
                }

                Connection conn = null;
                try {
                    conn = DBConnection.getConnection();
                } catch (Exception ex) {
                    System.err.println("No database connection. The login page still opens; "
                            + "check DBConnection (README, section 4).");
                }

                if (conn != null) {
                    syncStatuses(conn);
                }

                App.open(new LoginPanel(conn, ""));
            }
        });
    }

    // keeps booking, payment and availability statuses in step with the dates
    private static void syncStatuses(Connection conn) {
        String[] statements = {
                "UPDATE Booking SET booking_status = 'Cancelled' "
                        + "WHERE booking_status = 'Pending' AND end_datetime < GETDATE()",

                "UPDATE Booking SET booking_status = 'Completed' "
                        + "WHERE booking_status IN ('Confirmed', 'Active') AND end_datetime < GETDATE()",

                "UPDATE Booking SET booking_status = 'Active' "
                        + "WHERE booking_status = 'Confirmed' "
                        + "AND start_datetime <= GETDATE() AND end_datetime >= GETDATE()",

                "UPDATE Payment SET payment_status = 'Paid' "
                        + "WHERE payment_method = 'Cash' AND payment_status = 'Pending' "
                        + "AND Booking_ID IN (SELECT Booking_ID FROM Booking "
                        + "WHERE booking_status IN ('Confirmed', 'Active', 'Completed') "
                        + "AND DATEADD(DAY, 1, start_datetime) <= GETDATE())",

                "UPDATE v SET Availability = CASE "
                        + "WHEN v.Availability = 'Maintenance' THEN 'Maintenance' "
                        + "WHEN EXISTS (SELECT 1 FROM Booking b WHERE b.vehicle_id = v.Vehicle_ID "
                        + "AND b.booking_status IN ('Active', 'Confirmed') "
                        + "AND b.start_datetime <= GETDATE() AND b.end_datetime >= GETDATE()) "
                        + "THEN 'Rented' "
                        + "ELSE 'Available' END "
                        + "FROM Vehicle v"
        };

        try (Statement st = conn.createStatement()) {
            for (String sql : statements) {
                try {
                    st.executeUpdate(sql);
                } catch (SQLException ex) {
                    System.err.println("Status sync skipped: " + ex.getMessage());
                }
            }
        } catch (SQLException ex) {
            System.err.println("Status sync failed: " + ex.getMessage());
        }
    }
}

