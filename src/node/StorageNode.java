package node;

import common.*;

import java.net.ServerSocket;
import java.net.Socket;

public class StorageNode {

    private final String nodeId;

    private final String masterHost;

    private final int masterPort;

    private final int nodePort;

    private final ChunkStorage storage;

    public StorageNode(String nodeId,
                       String masterHost,
                       int masterPort,
                       int nodePort,
                       String storagePath) {

        this.nodeId = nodeId;

        this.masterHost = masterHost;

        this.masterPort = masterPort;

        this.nodePort = nodePort;

        this.storage =
                new ChunkStorage(storagePath);
    }

    // start node
    public void start() {

        try {

            registerWithMaster();

            startHeartbeat();

            ServerSocket serverSocket =
                    new ServerSocket(nodePort);

            System.out.println(
                    "Storage Node Running: "
                            + nodeId +
                            " on Port " + nodePort);

            while (true) {

                Socket socket =
                        serverSocket.accept();

                new Thread(
                        new FileChunkHandler(
                                socket,
                                storage))
                        .start();
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // register node
    private void registerWithMaster()
            throws Exception {

        Socket socket =
                new Socket(masterHost,
                        masterPort);

        Message registerMessage =
                new Message(
                        MessageType.REGISTER_NODE,
                        nodeId);

        Serializer.sendObject(
                socket.getOutputStream(),
                registerMessage);

        socket.close();

        System.out.println(
                "Registered with Master");
    }

    // heartbeat thread
    private void startHeartbeat() {

        Thread heartbeatThread =
                new Thread(

                        new NodeHeartbeat(
                                masterHost,
                                masterPort,
                                nodeId));

        heartbeatThread.setDaemon(true);

        heartbeatThread.start();
    }
}