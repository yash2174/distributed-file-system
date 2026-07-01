package client;

import common.*;
import master.MetadataManager;
import ui.FileExplorerPanel;
import ui.LogsPanel;
import utils.Config;

import java.io.File;
import java.io.FileInputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class FileUploader {

    private final String masterHost;

    private final int masterPort;

    public FileUploader(String masterHost,
                        int masterPort) {

        this.masterHost = masterHost;

        this.masterPort = masterPort;
    }

    public void uploadFile(String filePath)
            throws Exception {

        File file = new File(filePath);

        FileInputStream fis =
                new FileInputStream(file);

        byte[] buffer =
                new byte[Config.CHUNK_SIZE];

        int bytesRead;

        int chunkNumber = 0;

        FileMetadata metadata =
                new FileMetadata(
                        file.getName(),
                        0);

        LogsPanel.log(
                "🚀 Upload Started: "
                        + file.getName());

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

            String chunkId =
                    UUID.randomUUID().toString();

            Chunk chunk =
                    new Chunk(
                            chunkId,
                            file.getName(),
                            chunkNumber,
                            chunkData);

            // upload chunk to node
            uploadChunk(
                    "localhost",
                    Config.NODE1_PORT,
                    chunk);

            // metadata tracking
            List<String> nodes =
                    new ArrayList<>();

            nodes.add("node1");

            metadata.addChunk(
                    chunkId,
                    nodes);

            LogsPanel.log(
                    "📦 Chunk Stored -> "
                            + chunkId
                            + " on node1");

            chunkNumber++;
        }

        fis.close();

        // save metadata
        MetadataManager manager =
                new MetadataManager();

        manager.addMetadata(metadata);

        manager.printMetadata();

        // dashboard update
        FileExplorerPanel.addFile(
                file.getName(),
                chunkNumber,
                file.length());

        LogsPanel.log(
                "✅ Upload Completed: "
                        + file.getName());

        LogsPanel.log(
                "📊 Total Chunks: "
                        + chunkNumber);

        LogsPanel.log(
                "💾 Metadata Saved");
    }

    // upload chunk to storage node
    private void uploadChunk(
            String host,
            int port,
            Chunk chunk)
            throws Exception {

        Socket socket =
                new Socket(host, port);

        Message message =
                new Message(
                        MessageType.STORE_CHUNK,
                        chunk);

        Serializer.sendObject(
                socket.getOutputStream(),
                message);

        Serializer.receiveObject(
                socket.getInputStream());

        socket.close();
    }
}