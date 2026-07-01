package utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Logger {

    private static final DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern(
                    "yyyy-MM-dd HH:mm:ss");

    // INFO
    public static void info(String message) {

        System.out.println(
                "[" +
                        LocalDateTime.now()
                                .format(formatter)
                        + "] [INFO] "
                        + message);
    }

    // ERROR
    public static void error(String message) {

        System.err.println(
                "[" +
                        LocalDateTime.now()
                                .format(formatter)
                        + "] [ERROR] "
                        + message);
    }

    // WARNING
    public static void warning(String message) {

        System.out.println(
                "[" +
                        LocalDateTime.now()
                                .format(formatter)
                        + "] [WARNING] "
                        + message);
    }
}