package com.ibik.pbo.Pembelajaran;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.MouseEvent;
import javax.swing.*;
import javax.swing.event.MouseInputListener;

public class TicTacToeFrame extends JFrame implements MouseInputListener {

    private final JButton[] cells = new JButton[9];
    private final JLabel lblScore = new JLabel("Score X:0 O:0", SwingConstants.CENTER);
    private String turn = "X";
    private int scoreX = 0, scoreO = 0;

    private static final int[][] WIN = {
            {0, 1, 2}, {3, 4, 5}, {6, 7, 8},
            {0, 3, 6}, {1, 4, 7}, {2, 5, 8},
            {0, 4, 8}, {2, 4, 6}
    };

    public TicTacToeFrame() {
        setTitle("Tic Tac Toe");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setSize(300, 330);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        add(lblScore, BorderLayout.NORTH);

        JPanel board = new JPanel(new GridLayout(3, 3, 4, 4));
        for (int i = 0; i < 9; i++) {
            cells[i] = new JButton("");
            cells[i].setFont(new Font("SansSerif", Font.BOLD, 28));
            cells[i].addMouseListener(this);   // MouseListener pada tiap kotak
            board.add(cells[i]);
        }
        add(board, BorderLayout.CENTER);
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        JButton cell = (JButton) e.getSource();
        if (!cell.getText().isEmpty()) {
            return;                            // kotak sudah terisi
        }
        cell.setText(turn);

        if (isWinner(turn)) {
            if (turn.equals("X")) {
                scoreX++;
            } else {
                scoreO++;
            }
            lblScore.setText("Score X:" + scoreX + " O:" + scoreO);
            JOptionPane.showMessageDialog(this,
                    turn + " got point " + (turn.equals("X") ? scoreX : scoreO));
            resetBoard();
        } else if (isFull()) {
            JOptionPane.showMessageDialog(this, "Draw, tidak ada pemenang");
            resetBoard();
        } else {
            turn = turn.equals("X") ? "O" : "X";
        }
    }

    private boolean isWinner(String p) {
        for (int[] w : WIN) {
            if (cells[w[0]].getText().equals(p)
                    && cells[w[1]].getText().equals(p)
                    && cells[w[2]].getText().equals(p)) {
                return true;
            }
        }
        return false;
    }

    private boolean isFull() {
        for (JButton c : cells) {
            if (c.getText().isEmpty()) {
                return false;
            }
        }
        return true;
    }

    private void resetBoard() {
        for (JButton c : cells) {
            c.setText("");
        }
        turn = "X";
    }

    @Override public void mousePressed(MouseEvent e) { }
    @Override public void mouseReleased(MouseEvent e) { }
    @Override public void mouseEntered(MouseEvent e) { }
    @Override public void mouseExited(MouseEvent e) { }
    @Override public void mouseDragged(MouseEvent e) { }
    @Override public void mouseMoved(MouseEvent e) { }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TicTacToeFrame().setVisible(true));
    }
}
