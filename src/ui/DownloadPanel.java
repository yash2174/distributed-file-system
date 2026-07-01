package ui;

import client.DFSClient;
import utils.Config;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class DownloadPanel extends JPanel {

    private final JTextField fileField;

    public DownloadPanel() {

        setLayout(new BorderLayout());

        setPreferredSize(
                new Dimension(350, 220));

        setBackground(
                new Color(35,35,35));

        JLabel title =
                new JLabel(
                        "Distributed File Downloader");

        title.setForeground(Color.WHITE);

        title.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        22));

        // INPUT FIELD
        fileField =
                new JTextField();

        fileField.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        16));

        JButton downloadButton =
                new JButton(
                        "Download & Reconstruct");

        JPanel centerPanel =
                new JPanel(
                        new GridLayout(3,1,10,10));

        centerPanel.setBackground(
                new Color(35,35,35));

        centerPanel.add(
                new JLabel(
                        "Enter Uploaded File Name"));

        centerPanel.add(fileField);

        centerPanel.add(downloadButton);

        add(title, BorderLayout.NORTH);

        add(centerPanel, BorderLayout.CENTER);

        // DOWNLOAD ACTION
        downloadButton.addActionListener(e -> {

            String fileName =
                    fileField.getText().trim();

            if (fileName.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Enter file name");

                return;
            }

            JFileChooser chooser =
                    new JFileChooser();

            chooser.setDialogTitle(
                    "Choose Download Location");

            chooser.setSelectedFile(
                    new File(fileName));

            int result =
                    chooser.showSaveDialog(this);

            if (result != JFileChooser.APPROVE_OPTION) {
                return;
            }

            File outputFile =
                    chooser.getSelectedFile();

            new Thread(() -> {

                try {

                    LogsPanel.log(
                            "⬇ Download Started: "
                                    + fileName);

                    DFSClient client =
                            new DFSClient(
                                    Config.MASTER_HOST,
                                    Config.MASTER_PORT);

                    client.download(
                            fileName,
                            outputFile
                                    .getAbsolutePath());

                    LogsPanel.log(
                            "🧩 Reconstructing Chunks...");

                    Thread.sleep(1000);

                    LogsPanel.log(
                            "✅ File Restored Successfully");

                    JOptionPane.showMessageDialog(
                            this,
                            "File Downloaded Successfully");

                } catch (Exception ex) {

                    ex.printStackTrace();

                    LogsPanel.log(
                            "❌ Download Failed");

                    JOptionPane.showMessageDialog(
                            this,
                            "Download Failed");
                }

            }).start();
        });
    }
}