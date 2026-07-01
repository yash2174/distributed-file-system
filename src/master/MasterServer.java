package master;

import common.*;

import java.net.ServerSocket;
import java.net.Socket;

public class MasterServer {

    private final MetadataManager metadataManager;
    private final NodeManager nodeManager;
    private final ChunkAllocator allocator;
    private final ReplicationManager replicationManager;

    public MasterServer() {

        metadataManager = new MetadataManager();

        nodeManager = new NodeManager();

        allocator = new ChunkAllocator(nodeManager);

        replicationManager =
                new ReplicationManager();
    }

    public void start(int port) {

        try {

            ServerSocket serverSocket =
                    new ServerSocket(port);

            System.out.println(
                    "Master Server Running on Port "
                            + port);

            // node health monitoring thread
            startHealthMonitor();

            while (true) {

                Socket socket =
                        serverSocket.accept();

                new Thread(() ->
                        handleClient(socket)).start();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void handleClient(Socket socket) {

        try {

            Message message =
                    (Message) Serializer.receiveObject(
                            socket.getInputStream());

            switch (message.getType()) {

                case REGISTER_NODE:

                    String nodeId =
                            (String) message.getPayload();

                    nodeManager.registerNode(nodeId);

                    break;

                case HEARTBEAT:

                    String heartbeatNode =
                            (String) message.getPayload();

                    nodeManager
                            .updateHeartbeat(
                                    heartbeatNode);

                    break;

                case METADATA_REQUEST:

                    String fileName =
                            (String) message.getPayload();

                    FileMetadata metadata =
                            metadataManager
                                    .getMetadata(fileName);

                    Serializer.sendObject(
                            socket.getOutputStream(),
                            new Message(
                                    MessageType.METADATA_RESPONSE,
                                    metadata));

                    break;

                default:

                    System.out.println(
                            "⚠ Unknown Message Type");
            }

            socket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // monitor dead nodes
    private void startHealthMonitor() {

        Thread monitorThread = new Thread(() -> {

            while (true) {

                nodeManager.checkNodeHealth();

                try {
                    Thread.sleep(5000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        monitorThread.setDaemon(true);

        monitorThread.start();
    }

    public MetadataManager getMetadataManager() {
        return metadataManager;
    }

    public NodeManager getNodeManager() {
        return nodeManager;
    }

    public ChunkAllocator getAllocator() {
        return allocator;
    }

    public ReplicationManager getReplicationManager() {
        return replicationManager;
    }
}