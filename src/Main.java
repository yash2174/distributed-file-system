import client.DFSClient;
import master.MasterServer;
import node.StorageNode;
import ui.DashboardFrame;
import utils.Config;
import utils.Logger;

public class Main {

    public static void main(String[] args) {

        if (args.length == 0) {

            System.out.println(
                    "Usage:\n" +
                    "java Main master\n" +
                    "java Main node1\n" +
                    "java Main node2\n" +
                    "java Main node3\n" +
                    "java Main ui\n" +
                    "java Main upload <filepath>\n" +
                    "java Main download <filename> <output>");

            return;
        }

        try {

            switch (args[0]) {

                // MASTER SERVER
                case "master":

                    Logger.info(
                            "Starting Master Server...");

                    MasterServer master =
                            new MasterServer();

                    master.start(
                            Config.MASTER_PORT);

                    break;

                // NODE 1
                case "node1":

                    Logger.info(
                            "Starting Node1...");

                    StorageNode node1 =
                            new StorageNode(
                                    "node1",
                                    Config.MASTER_HOST,
                                    Config.MASTER_PORT,
                                    Config.NODE1_PORT,
                                    Config.NODE1_STORAGE
                            );

                    node1.start();

                    break;

                // NODE 2
                case "node2":

                    Logger.info(
                            "Starting Node2...");

                    StorageNode node2 =
                            new StorageNode(
                                    "node2",
                                    Config.MASTER_HOST,
                                    Config.MASTER_PORT,
                                    Config.NODE2_PORT,
                                    Config.NODE2_STORAGE
                            );

                    node2.start();

                    break;

                // NODE 3
                case "node3":

                    Logger.info(
                            "Starting Node3...");

                    StorageNode node3 =
                            new StorageNode(
                                    "node3",
                                    Config.MASTER_HOST,
                                    Config.MASTER_PORT,
                                    Config.NODE3_PORT,
                                    Config.NODE3_STORAGE
                            );

                    node3.start();

                    break;

                // DASHBOARD UI
                case "ui":

                    Logger.info(
                            "Launching Dashboard...");

                    javax.swing.SwingUtilities
                            .invokeLater(() -> {

                                new DashboardFrame();
                            });

                    break;

                // FILE UPLOAD
                case "upload":

                    if (args.length < 2) {

                        System.out.println(
                                "Provide file path");

                        return;
                    }

                    DFSClient uploadClient =
                            new DFSClient(
                                    Config.MASTER_HOST,
                                    Config.MASTER_PORT);

                    uploadClient.upload(args[1]);

                    break;

                // FILE DOWNLOAD
                case "download":

                    if (args.length < 3) {

                        System.out.println(
                                "Usage: download <filename> <output>");

                        return;
                    }

                    DFSClient downloadClient =
                            new DFSClient(
                                    Config.MASTER_HOST,
                                    Config.MASTER_PORT);

                    downloadClient.download(
                            args[1],
                            args[2]);

                    break;

                default:

                    System.out.println(
                            "Invalid command");
            }

        } catch (Exception e) {

            Logger.error(
                    "System Error: "
                            + e.getMessage());

            e.printStackTrace();
        }
    }
}