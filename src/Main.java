import db.DBConnection;
import ui.App;
import ui.screens.LoginPanel;

import javax.swing.UIManager;
import javax.swing.SwingUtilities;
import java.sql.Connection;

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
                App.open(new LoginPanel(conn, ""));
            }
        });
    }
}
