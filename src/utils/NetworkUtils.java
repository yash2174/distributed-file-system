package utils;

import common.Message;
import common.Serializer;

import java.net.Socket;

public class NetworkUtils {

    // send message
    public static void sendMessage(
            String host,
            int port,
            Message message)
            throws Exception {

        Socket socket =
                new Socket(host, port);

        Serializer.sendObject(
                socket.getOutputStream(),
                message);

        socket.close();
    }

    // request-response
    public static Message request(
            String host,
            int port,
            Message message)
            throws Exception {

        Socket socket =
                new Socket(host, port);

        Serializer.sendObject(
                socket.getOutputStream(),
                message);

        Message response =
                (Message) Serializer.receiveObject(
                        socket.getInputStream());

        socket.close();

        return response;
    }
}