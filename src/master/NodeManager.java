package master;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class NodeManager {

    // nodeId -> last heartbeat time
    private final Map<String, Long> activeNodes;

    public NodeManager() {
        activeNodes = new ConcurrentHashMap<>();
    }

    // register node
    public void registerNode(String nodeId) {

        activeNodes.put(nodeId,
                System.currentTimeMillis());

        System.out.println("Node Registered: " + nodeId);
    }

    // heartbeat update
    public void updateHeartbeat(String nodeId) {

        activeNodes.put(nodeId,
                System.currentTimeMillis());
    }

    // get active nodes
    public Map<String, Long> getActiveNodes() {
        return activeNodes;
    }

    // remove dead node
    public void removeNode(String nodeId) {

        activeNodes.remove(nodeId);

        System.out.println("Node Removed: " + nodeId);
    }

    // detect dead nodes
    public void checkNodeHealth() {

        long currentTime = System.currentTimeMillis();

        activeNodes.forEach((nodeId, heartbeat) -> {

            // 15 sec timeout
            if (currentTime - heartbeat > 15000) {

                System.out.println(
                        "⚠ Node Failure Detected: " + nodeId);

                removeNode(nodeId);
            }
        });
    }
}