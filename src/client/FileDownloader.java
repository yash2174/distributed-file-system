package client;

import common.*;
import master.MetadataManager;
import utils.FileUtils;

import java.util.ArrayList;
import java.util.List;
import java.net.Socket;

public class FileDownloader {

    private final String masterHost;

    private final int masterPort;

    public FileDownloader(String masterHost,
                          int masterPort) {

        this.masterHost = masterHost;

        this.masterPort = masterPort;
    }

    public void downloadFile(
            String fileName,
            String outputPath)
            throws Exception {

        MetadataManager manager =
                new MetadataManager();

        FileMetadata metadata =
                manager.getMetadata(fileName);

        if (metadata == null) {

            System.out.println(
                    "❌ File Not Found");

            return;
        }

        List<Chunk> chunks =
                new ArrayList<>();

        for (String chunkId :
                metadata.getChunkOrder()) {

            Chunk chunk =
                    requestChunk(
                            "localhost",
                            6001,
                            chunkId);

            chunks.add(chunk);
        }

        FileUtils.mergeChunks(
                chunks,
                outputPath);

        System.out.println(
                "✅ File Reconstructed");
    }

    // request chunk
    private Chunk requestChunk(
            String host,
            int port,
            String chunkId)
            throws Exception {

        Socket socket =
                new Socket(host, port);

        Message request =
                new Message(
                        MessageType.GET_CHUNK,
                        chunkId);

        Serializer.sendObject(
                socket.getOutputStream(),
                request);

        Message response =
                (Message) Serializer.receiveObject(
                        socket.getInputStream());

        socket.close();

        return (Chunk)
                response.getPayload();
    }
}