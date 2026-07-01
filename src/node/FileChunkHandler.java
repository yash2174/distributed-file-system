package node;

import common.*;

import java.net.Socket;

public class FileChunkHandler implements Runnable {

    private final Socket socket;
    private final ChunkStorage storage;

    public FileChunkHandler(Socket socket,
                            ChunkStorage storage) {

        this.socket = socket;
        this.storage = storage;
    }

    @Override
    public void run() {

        try {

            Message message =
                    (Message) Serializer.receiveObject(
                            socket.getInputStream());

            switch (message.getType()) {

                // store chunk
                case STORE_CHUNK:

                    Chunk chunk =
                            (Chunk) message.getPayload();

                    storage.storeChunk(chunk);

                    Serializer.sendObject(
                            socket.getOutputStream(),

                            new Message(
                                    MessageType.SUCCESS,
                                    "Chunk Stored"));

                    break;

                // retrieve chunk
                case GET_CHUNK:

                    String chunkId =
                            (String) message.getPayload();

                    Chunk retrievedChunk =
                            storage.retrieveChunk(
                                    chunkId,
                                    "unknown",
                                    0);

                    Serializer.sendObject(
                            socket.getOutputStream(),

                            new Message(
                                    MessageType.SUCCESS,
                                    retrievedChunk));

                    break;

                default:

                    Serializer.sendObject(
                            socket.getOutputStream(),

                            new Message(
                                    MessageType.ERROR,
                                    "Invalid Request"));
            }

            socket.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}