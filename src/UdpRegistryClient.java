import java.net.*;

public class UdpRegistryClient {

    private static final String SERVER_HOST = "localhost";
    private static final int SERVER_PORT = 7000;
    private static final int BUFFER_SIZE = 1024;

    public static void main(String[] args) {
        try (DatagramSocket socket = new DatagramSocket()) {

            String message = "REGISTER";
            byte[] data = message.getBytes();

            InetAddress serverAddress = InetAddress.getByName(SERVER_HOST);

            DatagramPacket packet = new DatagramPacket(
                    data,
                    data.length,
                    serverAddress,
                    SERVER_PORT
            );

            socket.send(packet);

            byte[] buffer = new byte[BUFFER_SIZE];

            DatagramPacket responsePacket = new DatagramPacket(buffer, buffer.length);
            socket.receive(responsePacket);

            String response = new String(
                    responsePacket.getData(),
                    0,
                    responsePacket.getLength()
            );

            System.out.println(response);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}