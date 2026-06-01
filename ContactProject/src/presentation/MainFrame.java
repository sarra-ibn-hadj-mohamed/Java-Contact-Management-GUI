package presentation;

import metier.AuthService;
import metier.ContactService;
import entities.Contact;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class MainFrame extends JFrame {

    private JPanel cards;
    private CardLayout cardLayout;

    private AuthService auth;
    private ContactService contactService;

    private JPanel contactsContainer;
    private JLabel lblTotalContacts;
    private JTextField txtSearch;

    public MainFrame() {
        setTitle("Gestion Contacts");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        auth = new AuthService();
        contactService = new ContactService();

        cardLayout = new CardLayout();
        cards = new JPanel(cardLayout);

        cards.add(buildLoginPanel(), "login");
        cards.add(buildRegisterPanel(), "register");
        cards.add(buildContactPanel(), "contacts");

        add(cards);
        cardLayout.show(cards, "login");
        setVisible(true);
    }

    // ---------- PANEL LOGIN ----------
    private JPanel buildLoginPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel welcome = new JLabel("Bienvenue dans mon contact personnel", SwingConstants.CENTER);
        welcome.setFont(new Font("Arial", Font.BOLD, 16));
        welcome.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(welcome);
        panel.add(Box.createVerticalStrut(20));

        JLabel loginTitle = new JLabel("Connexion", SwingConstants.CENTER);
        loginTitle.setFont(new Font("Arial", Font.BOLD, 18));
        loginTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(loginTitle);

        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(3, 5, 3, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblEmail = new JLabel("Email :");
        JLabel lblPass = new JLabel("Mot de passe :");
        JTextField email = new JTextField(20);
        JPasswordField pass = new JPasswordField(20);

        gbc.gridx = 0; gbc.gridy = 0;
        form.add(lblEmail, gbc);
        gbc.gridx = 1;
        form.add(email, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        form.add(lblPass, gbc);
        gbc.gridx = 1;
        form.add(pass, gbc);

        form.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(form);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        JButton btnLogin = new JButton("Se connecter");
        JButton btnRegister = new JButton("S'inscrire");
        btnPanel.add(btnLogin);
        btnPanel.add(btnRegister);
        btnPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(btnPanel);

        btnLogin.addActionListener(e -> {
            if(auth.login(email.getText(), new String(pass.getPassword()))) {
                refreshContacts();
                cardLayout.show(cards, "contacts");
            } else {
                JOptionPane.showMessageDialog(this, "Email ou mot de passe incorrect !");
            }
        });

        btnRegister.addActionListener(e -> cardLayout.show(cards, "register"));

        return panel;
    }

    // ---------- PANEL REGISTER ----------
    private JPanel buildRegisterPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel welcome = new JLabel("Bienvenue dans mon contact personnel", SwingConstants.CENTER);
        welcome.setFont(new Font("Arial", Font.BOLD, 16));
        welcome.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(welcome);
        panel.add(Box.createVerticalStrut(20));

        JLabel registerTitle = new JLabel("Inscription", SwingConstants.CENTER);
        registerTitle.setFont(new Font("Arial", Font.BOLD, 18));
        registerTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(registerTitle);

        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(3, 5, 3, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblEmail = new JLabel("Email :");
        JLabel lblPass = new JLabel("Mot de passe :");
        JTextField email = new JTextField(20);
        JPasswordField pass = new JPasswordField(20);

        gbc.gridx = 0; gbc.gridy = 0;
        form.add(lblEmail, gbc);
        gbc.gridx = 1;
        form.add(email, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        form.add(lblPass, gbc);
        gbc.gridx = 1;
        form.add(pass, gbc);

        form.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(form);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        JButton btnRegister = new JButton("Créer le compte");
        JButton btnRetour = new JButton("Retour");
        btnPanel.add(btnRegister);
        btnPanel.add(btnRetour);
        btnPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(btnPanel);

        btnRegister.addActionListener(e -> {
            String em = email.getText();
            String pw = new String(pass.getPassword());

            if(em.isEmpty() || pw.isEmpty()) {
                JOptionPane.showMessageDialog(this,"Veuillez remplir tous les champs !");
                return;
            }

            auth.register(em, pw);
            JOptionPane.showMessageDialog(this,"Compte créé avec succès !");
            refreshContacts();
            cardLayout.show(cards, "contacts");
        });

        btnRetour.addActionListener(e -> cardLayout.show(cards, "login"));

        return panel;
    }

    // ---------- PANEL CONTACTS ----------
    private JPanel buildContactPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));
        JLabel title = new JLabel("Contacts");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel welcome = new JLabel("Bienvenue dans mon contact personnel");
        welcome.setFont(new Font("Arial", Font.PLAIN, 16));
        welcome.setAlignmentX(Component.CENTER_ALIGNMENT);

        topPanel.add(Box.createVerticalStrut(10));
        topPanel.add(title);
        topPanel.add(Box.createVerticalStrut(5));
        topPanel.add(welcome);
        topPanel.add(Box.createVerticalStrut(10));

        // --- Recherche et total ---
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 5));
        txtSearch = new JTextField(15);
        JButton btnSearch = new JButton("Rechercher");
        lblTotalContacts = new JLabel("Total contacts: 0");

        searchPanel.add(new JLabel("Rechercher par nom :"));
        searchPanel.add(txtSearch);
        searchPanel.add(btnSearch);
        searchPanel.add(Box.createHorizontalStrut(20));
        searchPanel.add(lblTotalContacts);

        topPanel.add(searchPanel);
        panel.add(topPanel, BorderLayout.NORTH);

        contactsContainer = new JPanel();
        contactsContainer.setLayout(new BoxLayout(contactsContainer, BoxLayout.Y_AXIS));
        JScrollPane scrollPane = new JScrollPane(contactsContainer);
        panel.add(scrollPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnAddContact = new JButton("Ajouter un nouveau contact");
        JButton btnLogout = new JButton("Déconnexion");
        bottomPanel.add(btnAddContact);
        bottomPanel.add(btnLogout);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        btnLogout.addActionListener(e -> cardLayout.show(cards, "login"));
        btnAddContact.addActionListener(e -> ajouterContactDialog());
        btnSearch.addActionListener(e -> refreshContacts());

        return panel;
    }

    private void ajouterContactDialog() {
        JTextField nom = new JTextField();
        JTextField prenom = new JTextField();
        JTextField email = new JTextField();
        JTextField numtel = new JTextField();
        JTextField address = new JTextField();

        Object[] message = {
                "Nom :", nom,
                "Prénom :", prenom,
                "Email :", email,
                "Numéro de téléphone :", numtel,
                "Adresse :", address
        };

        int option = JOptionPane.showConfirmDialog(this, message, "Ajouter Contact", JOptionPane.OK_CANCEL_OPTION);
        if(option == JOptionPane.OK_OPTION){
            Contact c = new Contact(nom.getText(), prenom.getText(), email.getText(), numtel.getText(), address.getText());
            contactService.ajouterContact(c);
            refreshContacts();
        }
    }

    private void refreshContacts() {
        contactsContainer.removeAll();

        String recherche = txtSearch != null ? txtSearch.getText().trim() : "";
        List<Contact> contacts;

        if(recherche.isEmpty()){
            contacts = contactService.getTousLesContacts();
        } else {
            contacts = contactService.rechercherParNom(recherche);
        }

        lblTotalContacts.setText("Total contacts: " + contacts.size());

        for(Contact c : contacts){
            JPanel contactPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 2));
            contactPanel.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY));

            JLabel lbl = new JLabel(c.getNom() + " " + c.getPrenom());
            JButton btnDetail = new JButton("Détails");
            JButton btnEdit = new JButton("Modifier");
            JButton btnDelete = new JButton("Supprimer");

            btnDetail.addActionListener(e -> JOptionPane.showMessageDialog(this,
                    "Nom : " + c.getNom() +
                    "\nPrénom : " + c.getPrenom() +
                    "\nEmail : " + c.getEmail() +
                    "\nNuméro : " + c.getNumtel() +
                    "\nAdresse : " + c.getAddress(),
                    "Détails du contact", JOptionPane.INFORMATION_MESSAGE));

            btnEdit.addActionListener(e -> {
                JTextField nom = new JTextField(c.getNom());
                JTextField prenom = new JTextField(c.getPrenom());
                JTextField email = new JTextField(c.getEmail());
                JTextField numtel = new JTextField(c.getNumtel());
                JTextField address = new JTextField(c.getAddress());

                Object[] message = {
                        "Nom :", nom,
                        "Prénom :", prenom,
                        "Email :", email,
                        "Numéro de téléphone :", numtel,
                        "Adresse :", address
                };

                int option = JOptionPane.showConfirmDialog(this, message, "Modifier Contact", JOptionPane.OK_CANCEL_OPTION); 
                if(option == JOptionPane.OK_OPTION){
                    c.setNom(nom.getText());
                    c.setPrenom(prenom.getText());
                    c.setEmail(email.getText());
                    c.setNumtel(numtel.getText());
                    c.setAddress(address.getText());
                    contactService.updateContact(c);
                    refreshContacts();
                }
            });

            btnDelete.addActionListener(e -> {
                int confirm = JOptionPane.showConfirmDialog(this,
                        "Voulez-vous vraiment supprimer ce contact ?", "Confirmer suppression",
                        JOptionPane.YES_NO_OPTION);
                if(confirm == JOptionPane.YES_OPTION){
                    contactService.deleteContact(c);
                    refreshContacts();
                }
            });

            contactPanel.add(lbl);
            contactPanel.add(btnDetail);
            contactPanel.add(btnEdit);
            contactPanel.add(btnDelete);

            contactsContainer.add(contactPanel);
        }

        contactsContainer.revalidate(); //recalcul des layout
        contactsContainer.repaint(); //redessine le conteneur
    }

    public static void main(String[] args) {
        new MainFrame();
    }
}
