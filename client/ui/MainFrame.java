package client.ui;

import client.net.ClientConnection;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    private ClientConnection connection;
    private UserListPanel userList;
    private ChatPanel chatPanel;

    public MainFrame(String login) {
        setTitle("Messenger — " + login);
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        connection = new ClientConnection();

        try {
            connection.connect("localhost", 10001);

            HiPacket hi = new HiPacket();
            hi.login = login;
            connection.send(hi);

            connection.send(new ListPacket());

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Ошибка подключения");
            System.exit(0);
        }

        userList = new UserListPanel(this);
        chatPanel = new ChatPanel(this);

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, userList, chatPanel);
        split.setDividerLocation(250);
        split.setDividerSize(1);

        add(split);
        setVisible(true);

        startReader();
    }

    private void startReader() {
        new Thread(() -> {
            while (true) {
                Packet p = connection.read();
                if (p == null) break;

                if (p instanceof ListPacket lp) {
                    userList.update(lp);
                }

                if (p instanceof MessagePacket mp) {
                    chatPanel.receive(mp);
                }
            }
        }).start();
    }

    public void sendMessage(int targetId, String text) {
        MessagePacket p = new MessagePacket();
        p.correspondentId = targetId;
        p.text = text;
        connection.send(p);
    }
}
