package node;

import common.*;

import java.net.Socket;

public class NodeHeartbeat implements Runnable {

    private final String masterHost;
    private final int masterPort;
    private final String nodeId;

    public NodeHeartbeat(String masterHost,
                         int masterPort,
                         String nodeId) {

        this.masterHost = masterHost;
        this.masterPort = masterPort;
        this.nodeId = nodeId;
    }

    @Override
    public void run() {

        while (true) {

            try {

                Socket socket =
                        new Socket(masterHost,
                                masterPort);

                Message heartbeat =
                        new Message(
                                MessageType.HEARTBEAT,
                                nodeId);

                Serializer.sendObject(
                        socket.getOutputStream(),
                        heartbeat);

                socket.close();

                Thread.sleep(5000);

            } catch (Exception e) {

                System.out.println(
                        "⚠ Heartbeat Failed");

                e.printStackTrace();
            }
        }
    }
}