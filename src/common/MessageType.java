package common;

public enum MessageType {

    // file operations
    UPLOAD,
    DOWNLOAD,

    // chunk operations
    STORE_CHUNK,
    GET_CHUNK,

    // node communication
    REGISTER_NODE,
    HEARTBEAT,

    // metadata
    METADATA_REQUEST,
    METADATA_RESPONSE,

    // replication
    REPLICATE_CHUNK,

    // system
    SUCCESS,
    ERROR
}