package task1_Calculator;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class CalculatorTCPServer {

    public static void main(String[] args) {
        System.out.println("Server is running and listening on port 9090...");

        try (ServerSocket serverSocket = new ServerSocket(9090)) {

            Socket clientSocket = serverSocket.accept();
            System.out.println("Client connected!");

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(clientSocket.getInputStream()));
            PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);

            while (true) {
                String line = in.readLine();

                if (line == null || line.equalsIgnoreCase("exit")) {
                    System.out.println("Client disconnected.");
                    break;
                }

                System.out.println("Received expression: " + line);

                String response = calculateExpression(line);
                out.println(response);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static String calculateExpression(String expr) {
        try {
            String[] parts = expr.split(" ");

            if (parts.length != 3)
                return "Error: Invalid expression";

            double num1 = Double.parseDouble(parts[0]);
            String operator = parts[1];
            double num2 = Double.parseDouble(parts[2]);

            switch (operator) {
                case "+":
                    return String.valueOf(num1 + num2);
                case "-":
                    return String.valueOf(num1 - num2);
                case "*":
                    return String.valueOf(num1 * num2);
                case "/":
                    if (num2 == 0) return "Error: Division by zero";
                    return String.valueOf(num1 / num2);
                default:
                    return "Error: Invalid operator";
            }

        } catch (Exception e) {
            return "Error: Invalid expression";
        }
    }
}
