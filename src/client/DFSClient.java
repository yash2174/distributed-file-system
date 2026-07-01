package client;

public class DFSClient {

    private final String masterHost;
    private final int masterPort;

    public DFSClient(String masterHost,
                     int masterPort) {

        this.masterHost = masterHost;
        this.masterPort = masterPort;
    }

    // upload file
    public void upload(String filePath)
            throws Exception {

        FileUploader uploader =
                new FileUploader(
                        masterHost,
                        masterPort);

        uploader.uploadFile(filePath);
    }

    // download file
    public void download(String fileName,
                         String outputPath)
            throws Exception {

        FileDownloader downloader =
                new FileDownloader(
                        masterHost,
                        masterPort);

        downloader.downloadFile(
                fileName,
                outputPath);
    }
}