package com.basic;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Assessment5_FileIO_Logging {

    public static boolean login(String username, String password) {

        String validUsername = "jhanvi@gmail.com";
        String validPassword = "Jhanvi123";

        if (username.equals(validUsername) && password.equals(validPassword)) {

            return true;

        } else {

            return false;
        }
    }

    public static void writeResult(String username, boolean status)throws IOException {

        FileWriter writer = new FileWriter("results.txt", true);

        LocalDateTime currentTime = LocalDateTime.now();

        DateTimeFormatter formatter =DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        String timestamp = currentTime.format(formatter);

        String result;

        if (status) {
            result = "PASS";
        } else {
            result = "FAIL";
        }

        writer.write(
                "Timestamp: " + timestamp +
                " | Username: " + username +
                " | Status: " + result + System.lineSeparator()
        );

    }

    public static void main(String[] args) {

        try {

            String username1 = "jhanvi@gmail.com";
            String password1 = "Jhanvi123";

            boolean result1 = login(username1, password1);

            writeResult(username1, result1);


            String username2 = "niraj@gmail.com";
            String password2 = "WrongPassword";

            boolean result2 = login(username2, password2);

            writeResult(username2, result2);


            String username3 = "keyur@gmail.com";
            String password3 = "WrongPassword";

            boolean result3 = login(username3, password3);

            writeResult(username3, result3);

            System.out.println("Login results successfully written to results.txt");

        } catch (IOException e) {

            System.out.println("Error while writing file: " + e.getMessage());
        }
    }
}