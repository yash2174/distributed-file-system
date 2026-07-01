package common;

import java.io.*;

public class Serializer {

    // send object
    public static void sendObject(OutputStream outputStream,
                                  Object object)
            throws IOException {

        ObjectOutputStream oos =
                new ObjectOutputStream(outputStream);

        oos.writeObject(object);
        oos.flush();
    }

    // receive object
    public static Object receiveObject(InputStream inputStream)
            throws IOException, ClassNotFoundException {

        ObjectInputStream ois =
                new ObjectInputStream(inputStream);

        return ois.readObject();
    }
}