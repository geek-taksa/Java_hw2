package task2_Quotes;

import java.net.*;
import java.util.Random;

public class QuoteUDPServer {

    public static void main(String[] args) {
        System.out.println("UDP Quote Server running on port 8080...");

        String[] quotes = {
                "You can't spell America without Erica",
                "The week is long. The silver cat feeds when blue meets yellow in the west",
                "Mike! I found the chocolate pudding!!!",
                "Your mom is not going to be able to find us if we are DEAD in a Russian ELEVATOR",
                "If anyone asks - I left the country!"
        };

        Random random = new Random();

        try (DatagramSocket serverSocket = new DatagramSocket(8080)) {

            byte[] buffer = new byte[1024];

            while (true) {
                DatagramPacket request = new DatagramPacket(buffer, buffer.length);
                serverSocket.receive(request);

                String message = new String(request.getData(), 0, request.getLength());
                System.out.println("Received request: " + message);

                if (message.equalsIgnoreCase("exit")) {
                    System.out.println("Server shutting down.");
                    break;
                }

                String quote = quotes[random.nextInt(quotes.length)];

                byte[] responseData = quote.getBytes();

                DatagramPacket response = new DatagramPacket(
                        responseData,
                        responseData.length,
                        request.getAddress(),
                        request.getPort()
                );

                serverSocket.send(response);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
