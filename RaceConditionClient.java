import java.io.*;
import java.net.*;
import java.util.Scanner;

public class RaceConditionClient {
    public static void main(String[] args) {
        try {
            Socket socket = new Socket("127.0.0.1", 5000);

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            Scanner scan = new Scanner(System.in);

            System.out.println("Server: " + in.readLine());

            String input;
            while (true) {
                System.out.print("Masukkan perintah (DEPOSIT x / WITHDRAW x / BALANCE / EXIT): ");
                input = scan.nextLine();
                out.println(input);

                if (input.equalsIgnoreCase("EXIT")) break;

                String response = in.readLine();
                System.out.println("Server: " + response);
            }

            socket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
