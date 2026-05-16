import java.io.*;
import java.net.*;

public class TcpTaskServer {

    private static final int PORT = 6000;

    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {

            System.out.println("TCP Task Server started on port " + PORT);

            while (true) {
                Socket socket = serverSocket.accept();
                System.out.println("Client connected");

                new Thread(() -> handleClient(socket)).start();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void handleClient(Socket socket) {
        try (
                ObjectInputStream input = new ObjectInputStream(socket.getInputStream());
                ObjectOutputStream output = new ObjectOutputStream(socket.getOutputStream())
        ) {
            Object object = input.readObject();

            if (object instanceof Task) {
                Task task = (Task) object;

                System.out.println("Received task: " + task);

                long startTime = System.nanoTime();
                Object result = task.execute();
                long endTime = System.nanoTime();

                long executionTime = endTime - startTime;

                TaskResult taskResult = new TaskResult(result, executionTime);

                output.writeObject(taskResult);
                output.flush();

                System.out.println("Task completed");
            } else {
                output.writeObject(new TaskResult("Unknown task", 0));
                output.flush();
            }

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}