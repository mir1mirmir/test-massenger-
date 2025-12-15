package client.ui;

import javax.swing.*;
import java.awt.*;

public class ChatPanel extends JPanel {

    private JTextArea messages;
    private JTextField input;
    private MainFrame frame;
    private int currentUserId = -1;

    public ChatPanel(MainFrame frame) {
        this.frame = frame;
        setLayout(new BorderLayout());

        messages = new JTextArea();
        messages.setEditable(false);
        messages.setLineWrap(true);

        input = new JTextField();
        input.addActionListener(e -> send());

        add(new JScrollPane(messages), BorderLayout.CENTER);
        add(input, BorderLayout.SOUTH);
    }

    private void send() {
        if (currentUserId == -1) return;

        String text = input.getText().trim();
        if (text.isEmpty()) return;

        frame.sendMessage(currentUserId, text);
        messages.append("Я: " + text + "\n");
        input.setText("");
    }

    public void receive(MessagePacket p) {
        SwingUtilities.invokeLater(() -> {
            messages.append("Он: " + p.text + "\n");
        });
    }
}
