package common;

import java.io.Serializable;

public class Chunk implements Serializable {

    private static final long serialVersionUID = 1L;

    private String chunkId;
    private String fileName;
    private int chunkNumber;
    private byte[] data;

    public Chunk(String chunkId, String fileName,
                 int chunkNumber, byte[] data) {

        this.chunkId = chunkId;
        this.fileName = fileName;
        this.chunkNumber = chunkNumber;
        this.data = data;
    }

    public String getChunkId() {
        return chunkId;
    }

    public String getFileName() {
        return fileName;
    }

    public int getChunkNumber() {
        return chunkNumber;
    }

    public byte[] getData() {
        return data;
    }

    @Override
    public String toString() {
        return "Chunk{" +
                "chunkId='" + chunkId + '\'' +
                ", fileName='" + fileName + '\'' +
                ", chunkNumber=" + chunkNumber +
                '}';
    }
}