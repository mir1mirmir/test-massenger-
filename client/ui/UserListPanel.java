package client.ui;

import client.model.UserItem;

import javax.swing.*;
import java.awt.*;

public class UserListPanel extends JPanel {

    private DefaultListModel<UserItem> model;
    private JList<UserItem> list;
    private MainFrame frame;

    public UserListPanel(MainFrame frame) {
        this.frame = frame;
        setLayout(new BorderLayout());

        model = new DefaultListModel<>();
        list = new JList<>(model);
        list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        add(new JScrollPane(list), BorderLayout.CENTER);
    }

    public void update(ListPacket packet) {
        SwingUtilities.invokeLater(() -> {
            model.clear();
            for (var item : packet.items) {
                model.addElement(new UserItem(item.id, item.login));
            }
        });
    }

    public UserItem getSelected() {
        return list.getSelectedValue();
    }
}
