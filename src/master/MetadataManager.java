package master;

import common.FileMetadata;

import java.io.*;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class MetadataManager {

    private static final String
            METADATA_FILE =
            "metadata.db";

    private final Map<String,
            FileMetadata> metadataMap;

    public MetadataManager() {

        metadataMap =
                new ConcurrentHashMap<>();

        loadMetadata();
    }

    // add metadata
    public synchronized void addMetadata(
            FileMetadata metadata) {

        metadataMap.put(
                metadata.getFileName(),
                metadata);

        saveMetadata();
    }

    // get metadata
    public FileMetadata getMetadata(
            String fileName) {

        return metadataMap.get(fileName);
    }

    // save to disk
    private void saveMetadata() {

        try {

            ObjectOutputStream oos =
                    new ObjectOutputStream(

                            new FileOutputStream(
                                    METADATA_FILE));

            oos.writeObject(metadataMap);

            oos.close();

            System.out.println(
                    "💾 Metadata Saved");

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // load metadata
    private void loadMetadata() {

        try {

            File file =
                    new File(METADATA_FILE);

            if (!file.exists()) return;

            ObjectInputStream ois =
                    new ObjectInputStream(

                            new FileInputStream(file));

            Map<String, FileMetadata> loaded =
                    (Map<String, FileMetadata>)
                            ois.readObject();

            metadataMap.putAll(loaded);

            ois.close();

            System.out.println(
                    "📂 Metadata Loaded");

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // print metadata
    public void printMetadata() {

        metadataMap.forEach(
                (file, metadata) -> {

                    System.out.println(metadata);
                });
    }
}