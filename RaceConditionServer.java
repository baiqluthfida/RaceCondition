import java.io.*;
import java.net.*;

public class RaceConditionServer {

    private static int balance = 10000; 
    public static void main(String[] args) {
        try {
            ServerSocket server = new ServerSocket(5000);
            System.out.println("Server berjalan di port 5000 ...");

            while (true) {
                Socket client = server.accept();
                System.out.println("Client terhubung!");
                new ClientHandler(client).start(); 
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Thread untuk menangani setiap client
    static class ClientHandler extends Thread {
        private Socket socket;

        public ClientHandler(Socket socket) {
            this.socket = socket;
        }

        public void run() {
            try {
                BufferedReader in = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()));
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

                out.println("Selamat datang di Bank Pacar Ipi!");

                String command;
                while ((command = in.readLine()) != null) {

                    if (command.startsWith("DEPOSIT")) {
                        int amount = Integer.parseInt(command.split(" ")[1]);

                        // RACE CONDITION terjadi di sini
                        int temp = balance;
                        Thread.sleep(100); // sengaja diperlambat
                        balance = temp + amount;

                        out.println("Deposit sukses! Saldo sekarang: " + balance);
                    }

                    else if (command.startsWith("WITHDRAW")) {
                        int amount = Integer.parseInt(command.split(" ")[1]);

                        // RACE CONDITION
                        int temp = balance;
                        Thread.sleep(100);
                        balance = temp - amount;

                        out.println("Withdraw sukses! Saldo sekarang: " + balance);
                    }

                    else if (command.equals("BALANCE")) {
                        out.println("Saldo saat ini: " + balance);
                    }

                    else if (command.equals("EXIT")) {
                        out.println("Terima kasih!");
                        break;
                    }

                }

                socket.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
