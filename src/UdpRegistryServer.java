import java.net.*;
import java.util.*;

public class UdpRegistryServer {

    private static final int PORT = 7000;
    private static final int BUFFER_SIZE = 1024;

    private static Set<String> clients = new LinkedHashSet<>();

    public static void main(String[] args) {
        try (DatagramSocket socket = new DatagramSocket(PORT)) {

            System.out.println("UDP Registry Server started on port " + PORT);

            byte[] buffer = new byte[BUFFER_SIZE];

            while (true) {
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
                socket.receive(packet);

                String message = new String(packet.getData(), 0, packet.getLength());

                InetAddress clientAddress = packet.getAddress();
                int clientPort = packet.getPort();

                if (message.equalsIgnoreCase("REGISTER")) {
                    String clientInfo = clientAddress.getHostAddress() + ":" + clientPort;
                    clients.add(clientInfo);

                    String response = "Registered clients:\n" + String.join("\n", clients);

                    byte[] responseBytes = response.getBytes();

                    DatagramPacket responsePacket = new DatagramPacket(
                            responseBytes,
                            responseBytes.length,
                            clientAddress,
                            clientPort
                    );

                    socket.send(responsePacket);

                    System.out.println("Registered: " + clientInfo);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}