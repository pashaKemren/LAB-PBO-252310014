package com.ibik.pbo.Pembelajaran;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class LoginFrame extends JFrame implements ActionListener {

    private static final String VALID_EMAIL = "asdos.pbo@ibik.ac.id";
    private static final String VALID_PASSWORD = "123456";

    private JTextField txtEmail;
    private JPasswordField txtPassword;
    private JCheckBox chkRemember;
    private JButton btnRegister, btnLogin;

    public LoginFrame() {
        this("");
    }

    public LoginFrame(String email) {
        setTitle("Login");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setSize(380, 220);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(5, 2, 8, 8));

        txtEmail = new JTextField(email);
        txtPassword = new JPasswordField();
        chkRemember = new JCheckBox("Remember password ?");
        btnRegister = new JButton("Register");
        btnLogin = new JButton("Login");

        add(new JLabel("  Email"));
        add(txtEmail);
        add(new JLabel("  Password"));
        add(txtPassword);
        add(new JLabel(""));
        add(chkRemember);
        add(btnRegister);
        add(btnLogin);
        add(new JLabel(""));
        add(new JLabel("copyright IBIK @ 2022"));

        btnLogin.addActionListener(this);

        
        btnRegister.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new RegisterFrame().setVisible(true);
                dispose();
            }
        });
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnLogin) {
            String email = txtEmail.getText().trim();
            String pass = new String(txtPassword.getPassword());

            if (email.equals(VALID_EMAIL) && pass.equals(VALID_PASSWORD)) {
                JOptionPane.showMessageDialog(this,
                        "Selamat datang Asisten Dosen PBO",
                        "Data ditemukan", JOptionPane.INFORMATION_MESSAGE);
                new FormPenilaianFrame().setVisible(true);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Email atau password salah",
                        "Login gagal", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}
