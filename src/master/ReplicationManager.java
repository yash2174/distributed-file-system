package master;

import common.FileMetadata;

import java.util.List;

public class ReplicationManager {

    public void replicateChunk(
            FileMetadata metadata,
            String chunkId,
            List<String> nodes) {

        System.out.println(
                "\n🔁 Replicating Chunk: "
                        + chunkId);

        metadata.addChunk(
                chunkId,
                nodes);

        for (String node : nodes) {

            System.out.println(
                    "✅ Chunk " +
                            chunkId +
                            " stored at " +
                            node);
        }
    }
}