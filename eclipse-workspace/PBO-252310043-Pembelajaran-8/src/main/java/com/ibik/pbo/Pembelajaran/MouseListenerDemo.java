
package com.ibik.pbo.Pembelajaran;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MouseListenerDemo extends JFrame implements MouseListener {

    JButton[] tombol = new JButton[9];

    String pemain = "X";
    String[][] papan = new String[3][3];

    int skorX = 0;
    int skorO = 0;

    JLabel lblSkor;

    public MouseListenerDemo() {

        setTitle("Tic Tac Toe");
        setSize(350, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        lblSkor = new JLabel("Score X: 0 | O: 0", JLabel.CENTER);
        add(lblSkor, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(3, 3, 5, 5));

        for (int i = 0; i < 9; i++) {

            tombol[i] = new JButton("");
            tombol[i].setFont(new Font("Arial", Font.BOLD, 35));

            tombol[i].addMouseListener(this);

            panel.add(tombol[i]);
        }

        add(panel, BorderLayout.CENTER);

        setVisible(true);
    }

    @Override
    public void mouseClicked(MouseEvent e) {

        JButton klik = (JButton) e.getSource();

        if (!klik.getText().equals("")) {
            return;
        }

        int index = 0;

        for (int i = 0; i < 9; i++) {
            if (tombol[i] == klik) {
                index = i;
                break;
            }
        }

        int baris = index / 3;
        int kolom = index % 3;

        klik.setText(pemain);
        papan[baris][kolom] = pemain;

        if (cekMenang()) {

            if (pemain.equals("X")) {
                skorX++;
            } else {
                skorO++;
            }

            lblSkor.setText(
                "Score X: " + skorX + " | O: " + skorO
            );

            JOptionPane.showMessageDialog(this,
                pemain + " got point 1");

            resetPermainan();

        } else if (cekPenuh()) {

            JOptionPane.showMessageDialog(this,
                "Permainan seri");

            resetPermainan();

        } else {

            pemain = pemain.equals("X") ? "O" : "X";
        }
    }

    private boolean cekMenang() {

        for (int i = 0; i < 3; i++) {

            if (papan[i][0] != null &&
                papan[i][0].equals(pemain) &&
                papan[i][1] != null &&
                papan[i][1].equals(pemain) &&
                papan[i][2] != null &&
                papan[i][2].equals(pemain)) {
                return true;
            }

            if (papan[0][i] != null &&
                papan[0][i].equals(pemain) &&
                papan[1][i] != null &&
                papan[1][i].equals(pemain) &&
                papan[2][i] != null &&
                papan[2][i].equals(pemain)) {
                return true;
            }
        }

        if (papan[0][0] != null &&
            papan[0][0].equals(pemain) &&
            papan[1][1] != null &&
            papan[1][1].equals(pemain) &&
            papan[2][2] != null &&
            papan[2][2].equals(pemain)) {
            return true;
        }

        if (papan[0][2] != null &&
            papan[0][2].equals(pemain) &&
            papan[1][1] != null &&
            papan[1][1].equals(pemain) &&
            papan[2][0] != null &&
            papan[2][0].equals(pemain)) {
            return true;
        }

        return false;
    }

    private boolean cekPenuh() {

        for (int i = 0; i < 9; i++) {
            if (tombol[i].getText().equals("")) {
                return false;
            }
        }

        return true;
    }

    private void resetPermainan() {

        for (int i = 0; i < 9; i++) {
            tombol[i].setText("");
        }

        papan = new String[3][3];
        pemain = "X";
    }

    @Override
    public void mousePressed(MouseEvent e) {}

    @Override
    public void mouseReleased(MouseEvent e) {}

    @Override
    public void mouseEntered(MouseEvent e) {}

    @Override
    public void mouseExited(MouseEvent e) {}

    public static void main(String[] args) {
        new MouseListenerDemo();
    }
}
	