package suit.com;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class GameSuit extends JFrame implements ActionListener {

    private static final String[] PILIHAN = {"batu", "gunting", "kertas"};

    private JLabel lblSkor, lblNilaiSkor, lblPlayer, lblComputer;
    private JLabel lblPilihanPlayer, lblPilihanComputer;
    private JButton btnBatu, btnGunting, btnKertas;

    private int skorPlayer = 0;
    private int skorComputer = 0;
    private final Random random = new Random();

    public GameSuit() {
        initComponents();
    }

    private void initComponents() {

        setTitle("Batu Gunting Kertas");
        setSize(520, 380);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);

        Font fontBold = new Font("Tahoma", Font.BOLD, 12);

        lblSkor = new JLabel("SKOR", SwingConstants.CENTER);
        lblSkor.setFont(fontBold);
        lblSkor.setBounds(200, 10, 100, 20);
        add(lblSkor);

        lblNilaiSkor = new JLabel("0     -     0", SwingConstants.CENTER);
        lblNilaiSkor.setFont(fontBold);
        lblNilaiSkor.setBounds(200, 30, 100, 20);
        add(lblNilaiSkor);

        lblPlayer = new JLabel("PLAYER");
        lblPlayer.setFont(fontBold);
        lblPlayer.setBounds(30, 50, 100, 20);
        add(lblPlayer);

        lblComputer = new JLabel("COMPUTER");
        lblComputer.setFont(fontBold);
        lblComputer.setBounds(400, 50, 100, 20);
        add(lblComputer);

        btnBatu = buatTombol("BATU", 30, 80);
        btnGunting = buatTombol("GUNTING", 30, 140);
        btnKertas = buatTombol("KERTAS", 30, 202);

        lblPilihanPlayer = new JLabel("");
        lblPilihanPlayer.setFont(fontBold);
        lblPilihanPlayer.setBounds(155, 140, 100, 20);
        add(lblPilihanPlayer);

        lblPilihanComputer = new JLabel("");
        lblPilihanComputer.setFont(fontBold);
        lblPilihanComputer.setBounds(318, 140, 100, 20);
        add(lblPilihanComputer);
    }

    private JButton buatTombol(String teks, int x, int y) {

        JButton tombol = new JButton(teks);
        tombol.setFont(new Font("Tahoma", Font.BOLD, 12));
        tombol.setBounds(x, y, 98, 24);
        tombol.addActionListener(this);
        add(tombol);

        return tombol;
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String pilihanPlayer;

        if (e.getSource() == btnBatu) {
            pilihanPlayer = "batu";
        } else if (e.getSource() == btnGunting) {
            pilihanPlayer = "gunting";
        } else {
            pilihanPlayer = "kertas";
        }

        String pilihanComputer = PILIHAN[random.nextInt(PILIHAN.length)];

        lblPilihanPlayer.setText(pilihanPlayer);
        lblPilihanComputer.setText(pilihanComputer);

        tentukanPemenang(pilihanPlayer, pilihanComputer);
    }

    private void tentukanPemenang(String player, String computer) {

        if (player.equals(computer)) {

            JOptionPane.showMessageDialog(this, "DRAW");

        } else if ((player.equals("batu") && computer.equals("gunting"))
                || (player.equals("gunting") && computer.equals("kertas"))
                || (player.equals("kertas") && computer.equals("batu"))) {

            skorPlayer++;
            JOptionPane.showMessageDialog(this, "PLAYER WINS");

        } else {

            skorComputer++;
            JOptionPane.showMessageDialog(this, "COMPUTER WINS");
        }

        lblNilaiSkor.setText(skorPlayer + "     -     " + skorComputer);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new GameSuit().setVisible(true));

    }
}