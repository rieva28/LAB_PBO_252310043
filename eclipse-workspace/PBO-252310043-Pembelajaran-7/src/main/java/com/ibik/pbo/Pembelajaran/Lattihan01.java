package com.ibik.pbo.Pembelajaran;

import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.WindowConstants;

public class Lattihan01 extends JFrame {

    Lattihan01() {
        setTitle("Latihan 01");
        setSize(300, 120);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        GenerateUI();

        setVisible(true);
    }

    private void GenerateUI() {
        JButton btnHello = new JButton("ハロー");
        JButton btnEveryone = new JButton("ทุกคน");
        JButton btnIbik = new JButton("IBIK");

        btnHello.addActionListener(e -> tampilkanDialog(
                "ハロー",
                "ハロー is a word for 'Hello'"));

        btnEveryone.addActionListener(e -> tampilkanDialog(
                "ทุกคน",
                "ทุกคน is a word for 'Everyone'"));

        btnIbik.addActionListener(e -> tampilkanDialog(
                "IBIK",
                "IBIK is an acronym for 'Institute Bisnis dan Informatika Kesatuan'"));

        add(btnHello);
        add(btnEveryone);
        add(btnIbik);
    }

    private void tampilkanDialog(String namaTombol, String pesan) {
        JOptionPane.showMessageDialog(
                this,
                pesan,
                "You just click " + namaTombol,
                JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        new Lattihan01();
    }
}