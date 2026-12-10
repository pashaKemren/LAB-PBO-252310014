package com.ibik.pbo.Pembelajaran;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.BufferedImage;
import javax.swing.*;

public class KeyMoveFrame extends JFrame implements KeyListener {

    private static final int STEP = 10;
    private static final int W = 100, H = 50;

    private final JPanel canvas = new JPanel(null);
    private final JLabel lblObject = new JLabel();
    private final ImageIcon imgRight = new ImageIcon(createRocket(true));
    private final ImageIcon imgLeft = new ImageIcon(createRocket(false));

    public KeyMoveFrame() {
        setTitle("Contoh Key Listener");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setSize(600, 300);
        setLocationRelativeTo(null);

        canvas.setBackground(Color.BLUE);
        lblObject.setIcon(imgRight);
        lblObject.setBounds(250, 120, W, H);
        canvas.add(lblObject);
        setContentPane(canvas);

        canvas.setFocusable(true);
        canvas.addKeyListener(this);
        addKeyListener(this);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int x = lblObject.getX();
        int y = lblObject.getY();
        int maxX = canvas.getWidth() - W;
        int maxY = canvas.getHeight() - H;

        switch (e.getKeyCode()) {
            case KeyEvent.VK_A:
            case KeyEvent.VK_LEFT:
                x -= STEP;
                break;
            case KeyEvent.VK_D:
            case KeyEvent.VK_RIGHT:
                x += STEP;
                break;
            case KeyEvent.VK_W:
            case KeyEvent.VK_UP:
                y -= STEP;
                break;
            case KeyEvent.VK_S:
            case KeyEvent.VK_DOWN:
                y += STEP;
                break;
            default:
                return;
        }

        // batas frame + ganti objek gambar saat menyentuh ujung
        if (x <= 0) {
            x = 0;
            lblObject.setIcon(imgRight);
        } else if (x >= maxX) {
            x = maxX;
            lblObject.setIcon(imgLeft);
        }
        y = Math.max(0, Math.min(y, maxY));

        lblObject.setLocation(x, y);
    }

    @Override public void keyTyped(KeyEvent e) { }
    @Override public void keyReleased(KeyEvent e) { }

    /** Menggambar roket sederhana (menghadap kanan atau kiri). */
    private static BufferedImage createRocket(boolean facingRight) {
        BufferedImage img = new BufferedImage(W, H, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = img.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        if (!facingRight) {
            g.translate(W, 0);
            g.scale(-1, 1);
        }
        g.setColor(Color.RED);                       // api
        g.fillPolygon(new int[]{0, 22, 22}, new int[]{25, 12, 38}, 3);
        g.setColor(Color.DARK_GRAY);                 // badan belakang
        g.fillRoundRect(18, 8, 24, 34, 8, 8);
        g.setColor(Color.WHITE);                     // badan utama
        g.fillOval(38, 4, 60, 42);
        g.setColor(Color.BLACK);                     // jendela
        g.setStroke(new BasicStroke(2f));
        g.drawOval(38, 4, 60, 42);
        g.fillOval(62, 18, 14, 14);
        g.dispose();
        return img;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            KeyMoveFrame f = new KeyMoveFrame();
            f.setVisible(true);
            f.canvas.requestFocusInWindow();
        });
    }
}
