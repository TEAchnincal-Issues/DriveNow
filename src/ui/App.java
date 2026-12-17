package ui;

import javax.swing.*;
import java.awt.*;

public class App {

    private static JFrame frame;

    public static void open(JPanel page) {
        if (frame == null) {
            frame = new JFrame("DriveNow");
            frame.setSize(1000, 600);
            frame.setLocationRelativeTo(null);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        }
        frame.setContentPane(page);
        frame.revalidate();
        frame.repaint();
        frame.setVisible(true);
    }
}
