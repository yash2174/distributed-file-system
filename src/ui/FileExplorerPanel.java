package ui;

import javax.swing.*;
import java.awt.*;

public class FileExplorerPanel extends JPanel {

    private static DefaultListModel<String>
            model;

    public FileExplorerPanel() {

        setLayout(new BorderLayout());

        setBackground(
                new Color(35,35,35));

        JLabel title =
                new JLabel("Distributed Files");

        title.setForeground(Color.WHITE);

        title.setFont(
                new Font("Segoe UI",
                        Font.BOLD,
                        22));

        model =
                new DefaultListModel<>();

        JList<String> fileList =
                new JList<>(model);

        fileList.setBackground(
                new Color(18,18,18));

        fileList.setForeground(
                Color.WHITE);

        fileList.setFont(
                new Font("Segoe UI",
                        Font.PLAIN,
                        16));

        JScrollPane scrollPane =
                new JScrollPane(fileList);

        add(title, BorderLayout.NORTH);

        add(scrollPane, BorderLayout.CENTER);
    }

    // REAL-TIME ADDITION
    public static void addFile(String fileName,
                               int chunks,
                               long size) {

        String display =
                "📄 " + fileName +
                " | Chunks: " + chunks +
                " | Size: " + size / 1024 + " KB";

        model.addElement(display);
    }
}