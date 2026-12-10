package com.ibik.pbo.Pembelajaran;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.WindowConstants;

public class RegisterFrame extends JFrame implements ActionListener {

    private JTextField txtFullname, txtEmail, txtPhone;
    private JRadioButton rbFemale, rbMale;
    private JComboBox<String> cbCitizenship;
    private JButton btnSubmit;

    public RegisterFrame() {
        setTitle("Register");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(7, 2, 8, 8));

        txtFullname = new JTextField();
        txtEmail = new JTextField();
        txtPhone = new JTextField();

        rbFemale = new JRadioButton("Female");
        rbMale = new JRadioButton("Male", true);
        ButtonGroup group = new ButtonGroup();
        group.add(rbFemale);
        group.add(rbMale);
        JPanel pnlGender = new JPanel();
        pnlGender.add(rbFemale);
        pnlGender.add(rbMale);

        cbCitizenship = new JComboBox<>(new String[]{
                "Indonesia", "Malaysia", "Singapore", "Thailand", "Other"});
        btnSubmit = new JButton("Submit");
        btnSubmit.addActionListener(this);

        add(new JLabel("  Fullname"));
        add(txtFullname);
        add(new JLabel("  Email"));
        add(txtEmail);
        add(new JLabel("  Phone"));
        add(txtPhone);
        add(new JLabel("  Gender"));
        add(pnlGender);
        add(new JLabel("  Citizenship"));
        add(cbCitizenship);
        add(new JLabel(""));
        add(btnSubmit);
        add(new JLabel(""));
        add(new JLabel("copyright IBIK @ 2022"));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() != btnSubmit) {
            return;
        }
        if (txtFullname.getText().isBlank() || txtEmail.getText().isBlank()
                || txtPhone.getText().isBlank()) {
            JOptionPane.showMessageDialog(this, "Semua field wajib diisi",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String gender = rbMale.isSelected() ? "Male" : "Female";
        String msg = "Data anda adalah:\n"
                + "Fullname: " + txtFullname.getText() + "\n"
                + "Email: " + txtEmail.getText() + "\n"
                + "Phone: " + txtPhone.getText() + "\n"
                + "Gender: " + gender + "\n"
                + "Citizenship: " + cbCitizenship.getSelectedItem();

        JOptionPane.showMessageDialog(this, msg, "Berhasil ditambahkan",
                JOptionPane.INFORMATION_MESSAGE);

        // kembali ke Login, email terisi otomatis
        new LoginFrame(txtEmail.getText()).setVisible(true);
        dispose();
    }
}
