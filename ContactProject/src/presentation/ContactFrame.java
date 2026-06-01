package presentation;

import entities.Contact;
import metier.ContactService;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class ContactFrame extends JFrame {

    public ContactFrame() {
        setTitle("Contacts");
        setSize(400,400);
        setLayout(new BorderLayout());

        JTextArea area = new JTextArea();
        area.setEditable(false); 
        add(new JScrollPane(area), BorderLayout.CENTER);

        JButton btnLogout = new JButton("Déconnexion");
        add(btnLogout, BorderLayout.SOUTH);

        ContactService service = new ContactService();
        List<Contact> contacts = service.getTousLesContacts();

        contacts.stream()
                .forEach(c -> area.append(c.getNom()+" - "+c.getPrenom()+"\n"));

        btnLogout.addActionListener(e -> {
            new LoginFrame();
            dispose();
        });

        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
