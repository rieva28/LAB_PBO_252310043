
package com.ibik.pbo.Pembelajaran;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class KeyListenerDemo extends JFrame implements KeyListener {

    int x = 150;
    int y = 100;

    int kecepatan = 10;

    boolean berubah = false;

    JPanel panel;

    public KeyListenerDemo() {

        setTitle("Contoh Key Listener");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        panel = new JPanel() {

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                setBackground(Color.BLUE);

                if (berubah) {
                    g.setColor(Color.RED);
                } else {
                    g.setColor(Color.WHITE);
                }

                g.fillOval(x, y, 50, 50);

                g.setColor(Color.BLACK);
                g.drawString("Object", x + 8, y + 28);
            }
        };

        panel.setFocusable(true);
        panel.addKeyListener(this);

        add(panel);

        setVisible(true);

        panel.requestFocusInWindow();
    }

    @Override
    public void keyPressed(KeyEvent e) {

        int kode = e.getKeyCode();

        if (kode == KeyEvent.VK_A ||
            kode == KeyEvent.VK_LEFT) {

            x -= kecepatan;
        }

        else if (kode == KeyEvent.VK_D ||
                 kode == KeyEvent.VK_RIGHT) {

            x += kecepatan;
        }

        else if (kode == KeyEvent.VK_W ||
                 kode == KeyEvent.VK_UP) {

            y -= kecepatan;
        }

        else if (kode == KeyEvent.VK_S ||
                 kode == KeyEvent.VK_DOWN) {

            y += kecepatan;
        }

        if (x <= 0 || x >= panel.getWidth() - 50 ||
            y <= 0 || y >= panel.getHeight() - 50) {

            berubah = !berubah;

            x = Math.max(0, Math.min(x, panel.getWidth() - 50));
            y = Math.max(0, Math.min(y, panel.getHeight() - 50));
        }

        panel.repaint();
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    public static void main(String[] args) {
        new KeyListenerDemo();
    }
}
