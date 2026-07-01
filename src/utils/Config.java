package utils;

public class Config {

    // MASTER SERVER
    public static final String MASTER_HOST =
            "localhost";

    public static final int MASTER_PORT =
            5000;

    // STORAGE NODES
    public static final int NODE1_PORT =
            6001;

    public static final int NODE2_PORT =
            6002;

    public static final int NODE3_PORT =
            6003;

    // CHUNK SETTINGS
    public static final int CHUNK_SIZE =
            1024 * 512; // 512KB

    // REPLICATION
    public static final int REPLICATION_FACTOR =
            2;

    // HEARTBEAT
    public static final int HEARTBEAT_INTERVAL =
            5000;

    // STORAGE PATHS
    public static final String NODE1_STORAGE =
            "storage/node1";

    public static final String NODE2_STORAGE =
            "storage/node2";

    public static final String NODE3_STORAGE =
            "storage/node3";
}