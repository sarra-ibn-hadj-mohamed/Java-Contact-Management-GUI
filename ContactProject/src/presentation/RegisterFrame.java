package presentation;

import metier.AuthService;
import javax.swing.*;

public class RegisterFrame extends JFrame {

    public RegisterFrame(AuthService auth) {
        setTitle("S'inscrire");
        setSize(350,250);
        setLayout(null);

        JLabel lblEmail = new JLabel("Email :");
        JLabel lblPass = new JLabel("Mot de passe :");
        
        JTextField email = new JTextField();
        JPasswordField pass = new JPasswordField();

        JButton btnRegister = new JButton("Créer le compte");
        JButton btnRetour = new JButton("Retour");

        lblEmail.setBounds(50,30,100,25);
        email.setBounds(150,30,150,25);

        lblPass.setBounds(50,70,100,25);
        pass.setBounds(150,70,150,25);

        btnRegister.setBounds(90,130,150,30);
        btnRetour.setBounds(90,170,150,30); 

        add(lblEmail); add(email);
        add(lblPass); add(pass);
        add(btnRegister); add(btnRetour);

        btnRegister.addActionListener(e -> {
            String em = email.getText();
            String pw = new String(pass.getPassword());

            if(em.isEmpty() || pw.isEmpty()) {
                JOptionPane.showMessageDialog(this,"Veuillez remplir tous les champs !");
                return;
            }

            auth.register(em, pw);
            JOptionPane.showMessageDialog(this,"Compte créé avec succès !");

            if(auth.login(em, pw)) {
                new ContactFrame();
                dispose();
            }
        });

        btnRetour.addActionListener(e -> {
            new LoginFrame(); 
            dispose();
        });

        setVisible(true);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }
}
