package ui;

import javax.swing.*;
import java.awt.*;

public class LogsPanel extends JPanel {

    private static JTextArea logsArea;

    public LogsPanel() {

        setLayout(new BorderLayout());

        setPreferredSize(
                new Dimension(700, 250));

        setBackground(new Color(20,20,20));

        JLabel title =
                new JLabel("System Logs");

        title.setForeground(Color.WHITE);

        title.setFont(
                new Font("Segoe UI",
                        Font.BOLD,
                        22));

        logsArea = new JTextArea();

        logsArea.setEditable(false);

        logsArea.setBackground(
                new Color(10,10,10));

        logsArea.setForeground(
                new Color(0,255,120));

        logsArea.setFont(
                new Font("Consolas",
                        Font.PLAIN,
                        14));

        JScrollPane scrollPane =
                new JScrollPane(logsArea);

        add(title, BorderLayout.NORTH);

        add(scrollPane, BorderLayout.CENTER);
    }

    public static void log(String message) {

        if (logsArea != null) {

            logsArea.append(
                    "[SYSTEM] " +
                            message +
                            "\n");
        }
    }
}