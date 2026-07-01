package ui;

import client.DFSClient;
import utils.Config;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class UploadPanel extends JPanel {

    private final JProgressBar progressBar;

    private File selectedFile;

    public UploadPanel() {

        setLayout(new BorderLayout());

        setPreferredSize(
                new Dimension(350, 220));

        setBackground(new Color(35,35,35));

        JLabel title =
                new JLabel("Distributed Upload Center");

        title.setForeground(Color.WHITE);

        title.setFont(
                new Font("Segoe UI",
                        Font.BOLD,
                        22));

        JButton chooseButton =
                new JButton("Choose File");

        JButton uploadButton =
                new JButton("Upload To Cluster");

        progressBar =
                new JProgressBar();

        progressBar.setStringPainted(true);

        JPanel buttonPanel =
                new JPanel();

        buttonPanel.setBackground(
                new Color(35,35,35));

        buttonPanel.add(chooseButton);

        buttonPanel.add(uploadButton);

        add(title, BorderLayout.NORTH);

        add(buttonPanel, BorderLayout.CENTER);

        add(progressBar, BorderLayout.SOUTH);

        // FILE CHOOSER
        chooseButton.addActionListener(e -> {

            JFileChooser chooser =
                    new JFileChooser();

            int result =
                    chooser.showOpenDialog(this);

            if (result == JFileChooser.APPROVE_OPTION) {

                selectedFile =
                        chooser.getSelectedFile();

                LogsPanel.log(
                        "📂 Selected File: " +
                                selectedFile.getName());
            }
        });

        // REAL UPLOAD
        uploadButton.addActionListener(e -> {

            if (selectedFile == null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Choose a file first");

                return;
            }

            new Thread(() -> {

                try {

                    progressBar.setValue(0);

                    LogsPanel.log(
                            "🚀 Uploading To Distributed Cluster...");

                    // FAKE VISUAL PROGRESS
                    for (int i = 0; i <= 70; i++) {

                        progressBar.setValue(i);

                        Thread.sleep(20);
                    }

                    DFSClient client =
                            new DFSClient(
                                    Config.MASTER_HOST,
                                    Config.MASTER_PORT);

                    client.upload(
                            selectedFile.getAbsolutePath());

                    for (int i = 71; i <= 100; i++) {

                        progressBar.setValue(i);

                        Thread.sleep(15);
                    }

                    LogsPanel.log(
                            "✅ File Distributed Successfully");

                    JOptionPane.showMessageDialog(
                            this,
                            "Upload Completed Successfully");

                } catch (Exception ex) {

                    ex.printStackTrace();

                    LogsPanel.log(
                            "❌ Upload Failed");
                }

            }).start();
        });
    }
}