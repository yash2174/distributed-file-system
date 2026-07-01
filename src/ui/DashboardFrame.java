package ui;

import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {

    public DashboardFrame() {

        setTitle(
                "Distributed File System");

        setSize(1500, 850);

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        getContentPane().setBackground(
                new Color(20,20,20));

        // PANELS
        UploadPanel uploadPanel =
                new UploadPanel();

        DownloadPanel downloadPanel =
                new DownloadPanel();

        ClusterPanel clusterPanel =
                new ClusterPanel();

        LogsPanel logsPanel =
                new LogsPanel();

        FileExplorerPanel explorerPanel =
                new FileExplorerPanel();

        // LEFT SIDE
        JPanel leftPanel =
                new JPanel();

        leftPanel.setLayout(
                new GridLayout(3,1,10,10));

        leftPanel.setBackground(
                new Color(25,25,25));

        leftPanel.add(uploadPanel);

        leftPanel.add(downloadPanel);

        leftPanel.add(clusterPanel);

        // RIGHT SIDE
        JPanel rightPanel =
                new JPanel();

        rightPanel.setLayout(
                new BorderLayout());

        rightPanel.setBackground(
                new Color(30,30,30));

        rightPanel.add(
                explorerPanel,
                BorderLayout.CENTER);

        rightPanel.add(
                logsPanel,
                BorderLayout.SOUTH);

        add(leftPanel, BorderLayout.WEST);

        add(rightPanel, BorderLayout.CENTER);

        setVisible(true);
    }
}