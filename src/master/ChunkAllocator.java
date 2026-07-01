package master;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ChunkAllocator {

    private final NodeManager nodeManager;

    public ChunkAllocator(NodeManager nodeManager) {
        this.nodeManager = nodeManager;
    }

    // allocate nodes for chunk
    public List<String> allocateNodes(int replicationFactor) {

        List<String> selectedNodes = new ArrayList<>();

        Map<String, Long> activeNodes =
                nodeManager.getActiveNodes();

        for (String nodeId : activeNodes.keySet()) {

            selectedNodes.add(nodeId);

            if (selectedNodes.size()
                    == replicationFactor) {
                break;
            }
        }

        return selectedNodes;
    }
}