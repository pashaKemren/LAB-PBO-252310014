package com.ibik.pbo.pembelajaran;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.WindowConstants;

public class Latihan01 extends JFrame{

    Latihan01() {
        setVisible(true);
        setSize(350, 150);
        setTitle("Latihan 01");
        setLocationRelativeTo(null);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());
        GenerateUI(this);
    }

    public static void main(String[] args) {
        new Latihan01();
    }

    private void GenerateUI(Latihan01 frame) {
        JButton btnHello = new JButton("ハロー");
        JButton btnEveryone = new JButton("ทุกคน");
        JButton btnIbik = new JButton("IBIK");

        btnHello.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String label = btnHello.getText();
                JOptionPane.showMessageDialog(
                    null,
                    label + " is a word for 'Hello'",
                    "You just click " + label,
                    JOptionPane.INFORMATION_MESSAGE
                );
            }
        });

        btnEveryone.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String label = btnEveryone.getText();
                JOptionPane.showMessageDialog(
                    null,
                    label + " is a word for 'Everyone'",
                    "You just click " + label,
                    JOptionPane.INFORMATION_MESSAGE
                );
            }
        });

        btnIbik.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String label = btnIbik.getText();
                JOptionPane.showMessageDialog(
                    null,
                    label + " is an acronym for 'Institute Bisnis dan Informatika Kesatuan'",
                    "You just click " + label,
                    JOptionPane.INFORMATION_MESSAGE
                );
            }
        });

        frame.add(btnHello);
        frame.add(btnEveryone);
        frame.add(btnIbik);
    }
}
