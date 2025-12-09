package task1_Calculator;

import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class CalculatorTCPClient {

    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 9090)) {

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            Scanner scanner = new Scanner(System.in);

            while (true) {
                System.out.print("Enter expression (num op num) or 'close' to exit: ");
                String input = scanner.nextLine();

                out.println(input);

                if (input.equalsIgnoreCase("close")) {
                    break;
                }

                String response = in.readLine();
                System.out.println(input + " = " + response);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}