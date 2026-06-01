package presentation;

import metier.AuthService;
import javax.swing.*;

public class LoginFrame extends JFrame {

    public LoginFrame() {
        setTitle("Connexion");
        setSize(350,300);
        setLayout(null);

        JLabel lblEmail = new JLabel("Email :");
        JLabel lblPass = new JLabel("Mot de passe :");

        JTextField email = new JTextField();
        JPasswordField pass = new JPasswordField();

        JButton btnLogin = new JButton("Se connecter");
        JButton btnRegister = new JButton("S'inscrire");
        
        lblEmail.setBounds(50,30,100,25);
        email.setBounds(150,30,150,25);

        lblPass.setBounds(50,70,100,25);
        pass.setBounds(150,70,150,25);

        btnLogin.setBounds(50,120,120,30);
        btnRegister.setBounds(180,120,120,30);

        add(lblEmail); add(email);
        add(lblPass); add(pass);
        add(btnLogin); add(btnRegister);

        AuthService auth = new AuthService();

        btnLogin.addActionListener(e -> {
            if(auth.login(email.getText(), new String(pass.getPassword()))) {
                new ContactFrame();
                dispose();
            } else {
                JOptionPane.showMessageDialog(this,"Erreur ! Email ou mot de passe incorrect.");
            }
        });

        btnRegister.addActionListener(e -> {
            new RegisterFrame(auth);
        });

        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
