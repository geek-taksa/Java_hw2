package task2_Quotes;

import java.net.*;
import java.util.Scanner;

public class QuoteUDPClient {

    public static void main(String[] args) {
        try (DatagramSocket socket = new DatagramSocket()) {

            Scanner scanner = new Scanner(System.in);
            InetAddress serverAddress = InetAddress.getByName("localhost");

            while (true) {
                System.out.print("Press ENTER for quote or type exit: ");
                String input = scanner.nextLine();

                String message = input.equalsIgnoreCase("exit") ? "exit" : "GET";
                byte[] sendData = message.getBytes();

                DatagramPacket packet = new DatagramPacket(
                        sendData,
                        sendData.length,
                        serverAddress,
                        8080
                );

                socket.send(packet);

                if (message.equals("exit")) {
                    System.out.println("Client exited.");
                    break;
                }

                byte[] buffer = new byte[1024];
                DatagramPacket response = new DatagramPacket(buffer, buffer.length);

                socket.receive(response);

                String quote = new String(response.getData(), 0, response.getLength());
                System.out.println("Quote: " + quote);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}