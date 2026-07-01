package ui;

import javax.swing.*;
import java.awt.*;

public class ClusterPanel extends JPanel {

    private static JTextArea clusterArea;

    public ClusterPanel() {

        setLayout(new BorderLayout());

        setBackground(
                new Color(25,25,25));

        JLabel title =
                new JLabel("Cluster Monitoring");

        title.setForeground(Color.WHITE);

        title.setFont(
                new Font("Segoe UI",
                        Font.BOLD,
                        22));

        clusterArea =
                new JTextArea();

        clusterArea.setEditable(false);

        clusterArea.setBackground(
                new Color(12,12,12));

        clusterArea.setForeground(
                new Color(0,255,150));

        clusterArea.setFont(
                new Font("Consolas",
                        Font.PLAIN,
                        14));

        JScrollPane scrollPane =
                new JScrollPane(clusterArea);

        add(title, BorderLayout.NORTH);

        add(scrollPane, BorderLayout.CENTER);

        updateCluster(
                "🟢 Node1 ONLINE | Port 6001");

        updateCluster(
                "🟢 Node2 ONLINE | Port 6002");

        updateCluster(
                "🟢 Node3 ONLINE | Port 6003");
    }

    public static void updateCluster(
            String status) {

        clusterArea.append(status + "\n");
    }
}