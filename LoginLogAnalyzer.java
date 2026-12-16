import java.io.*;
import java.util.*;

public class LoginLogAnalyzer {

    public static void main(String[] args) {

        HashMap<String, Integer> failedAttempts = new HashMap<>();

        int totalAttempts = 0;
        int successfulLogins = 0;
        int failedLogins = 0;

        try {
            File file = new File("login_logs.txt");
            Scanner sc = new Scanner(file);

            while (sc.hasNextLine()) {

                String line = sc.nextLine();
                String[] data = line.split(" ");

                if (data.length != 2) {
                    continue;
                }

                String ip = data[0];
                String status = data[1];

                totalAttempts++;

                if (status.equals("LOGIN_SUCCESS")) {
                    successfulLogins++;
                }

                else if (status.equals("LOGIN_FAILED")) {

                    failedLogins++;

                    failedAttempts.put(
                        ip,
                        failedAttempts.getOrDefault(ip, 0) + 1
                    );
                }
            }

            sc.close();

            System.out.println("===== LOGIN SECURITY REPORT =====");

            System.out.println("Total Attempts: " + totalAttempts);
            System.out.println("Successful Logins: " + successfulLogins);
            System.out.println("Failed Logins: " + failedLogins);

            System.out.println("\nSuspicious IP Addresses:");

            for (String ip : failedAttempts.keySet()) {

                int count = failedAttempts.get(ip);

                if (count >= 3) {
                    System.out.println(
                        ip + " - " + count + " failed attempts"
                    );
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("Login log file not found!");
        }
    }
}


