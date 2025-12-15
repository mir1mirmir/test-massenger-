package client.net;

import java.io.*;
import java.net.Socket;

public class ClientConnection {

    private Socket socket;
    private BufferedReader reader;
    private PrintWriter writer;

    public void connect(String host, int port) throws Exception {
        socket = new Socket(host, port);
        reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        writer = new PrintWriter(socket.getOutputStream(), true);
    }

    public void send(Packet packet) {
        packet.writePacket(writer);
    }

    public Packet read() {
        return Packet.readPacket(reader);
    }

    public void close() {
        try {
            socket.close();
        } catch (Exception ignored) {}
    }
}
