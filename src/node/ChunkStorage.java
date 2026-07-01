package node;

import common.Chunk;

import java.io.*;

public class ChunkStorage {

    private final String storagePath;

    public ChunkStorage(String storagePath) {
        this.storagePath = storagePath;

        File folder = new File(storagePath);

        if (!folder.exists()) {
            folder.mkdirs();
        }
    }

    // store chunk
    public void storeChunk(Chunk chunk)
            throws IOException {

        String filePath =
                storagePath + "/" + chunk.getChunkId();

        FileOutputStream fos =
                new FileOutputStream(filePath);

        fos.write(chunk.getData());

        fos.close();

        System.out.println(
                "Chunk Stored: "
                        + chunk.getChunkId());
    }

    // retrieve chunk
    public Chunk retrieveChunk(String chunkId,
                               String fileName,
                               int chunkNumber)
            throws IOException {

        String filePath =
                storagePath + "/" + chunkId;

        File file = new File(filePath);

        byte[] data =
                new byte[(int) file.length()];

        FileInputStream fis =
                new FileInputStream(file);

        fis.read(data);

        fis.close();

        return new Chunk(
                chunkId,
                fileName,
                chunkNumber,
                data);
    }

    // delete chunk
    public void deleteChunk(String chunkId) {

        File file =
                new File(storagePath + "/" + chunkId);

        if (file.exists()) {

            file.delete();

            System.out.println(
                    "Chunk Deleted: " + chunkId);
        }
    }
}