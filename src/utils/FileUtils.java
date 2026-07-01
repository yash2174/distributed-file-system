package utils;

import common.Chunk;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class FileUtils {

    // split file into chunks
    public static List<Chunk> splitFile(
            File file,
            int chunkSize)
            throws IOException {

        List<Chunk> chunks =
                new ArrayList<>();

        FileInputStream fis =
                new FileInputStream(file);

        byte[] buffer =
                new byte[chunkSize];

        int bytesRead;

        int chunkNumber = 0;

        while ((bytesRead = fis.read(buffer))
                != -1) {

            byte[] chunkData =
                    new byte[bytesRead];

            System.arraycopy(
                    buffer,
                    0,
                    chunkData,
                    0,
                    bytesRead);

            Chunk chunk =
                    new Chunk(
                            UUID.randomUUID()
                                    .toString(),

                            file.getName(),

                            chunkNumber,

                            chunkData);

            chunks.add(chunk);

            chunkNumber++;
        }

        fis.close();

        return chunks;
    }

    // merge chunks into file
    public static void mergeChunks(
            List<Chunk> chunks,
            String outputPath)
            throws IOException {

        FileOutputStream fos =
                new FileOutputStream(outputPath);

        for (Chunk chunk : chunks) {

            fos.write(chunk.getData());
        }

        fos.close();
    }
}