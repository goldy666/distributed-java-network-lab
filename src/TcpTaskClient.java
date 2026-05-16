import java.io.*;
import java.net.*;
import java.util.Scanner;

public class TcpTaskClient {

    private static final String HOST = "localhost";
    private static final int PORT = 6000;

    public static void main(String[] args) {
        try (
                Socket socket = new Socket(HOST, PORT);
                ObjectOutputStream output = new ObjectOutputStream(socket.getOutputStream());
                ObjectInputStream input = new ObjectInputStream(socket.getInputStream());
                Scanner scanner = new Scanner(System.in)
        ) {
            System.out.print("Enter number for factorial: ");
            int number = scanner.nextInt();

            FactorialTask task = new FactorialTask(number);

            output.writeObject(task);
            output.flush();

            TaskResult result = (TaskResult) input.readObject();

            System.out.println("Task sent: " + task);
            System.out.println("Result: " + result.getResult());
            System.out.println("Execution time: " + result.getExecutionTimeMillis() + " ms");

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}