package common;

import java.io.Serializable;
import java.util.*;

public class FileMetadata implements Serializable {

    private static final long serialVersionUID = 1L;

    private String fileName;

    private int totalChunks;

    // chunkId -> nodes
    private Map<String, List<String>>
            chunkLocations;

    // chunk order
    private List<String> chunkOrder;

    public FileMetadata(String fileName,
                        int totalChunks) {

        this.fileName = fileName;

        this.totalChunks = totalChunks;

        this.chunkLocations =
                new HashMap<>();

        this.chunkOrder =
                new ArrayList<>();
    }

    public String getFileName() {
        return fileName;
    }

    public int getTotalChunks() {
        return totalChunks;
    }

    public void addChunk(
            String chunkId,
            List<String> nodes) {

        chunkLocations.put(chunkId, nodes);

        chunkOrder.add(chunkId);
    }

    public Map<String,
            List<String>> getChunkLocations() {

        return chunkLocations;
    }

    public List<String> getChunkOrder() {
        return chunkOrder;
    }

    @Override
    public String toString() {

        return "\nFileMetadata{" +
                "\nfileName='" + fileName + '\'' +
                "\ntotalChunks=" + totalChunks +
                "\nchunkLocations=" + chunkLocations +
                "\n}";
    }
}