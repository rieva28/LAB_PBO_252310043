package QUIZ2;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Path2D;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class RockPaperScissors extends JFrame {

    String[] pilihan = {"Rock", "Scissors", "Paper"};

    int scorePlayer = 0;
    int scoreComputer = 0;

    static final Color BG_ATAS = new Color(15, 23, 42);
    static final Color BG_BAWAH = new Color(88, 28, 135);
    static final Color CARD = new Color(255, 255, 255, 28);
    static final Color CARD_BORDER = new Color(255, 255, 255, 60);
    static final Color MENANG = new Color(74, 222, 128);
    static final Color KALAH = new Color(248, 113, 113);
    static final Color SERI = new Color(250, 204, 21);

    JLabel lblJudul, lblPlayer, lblComputer, lblHasil;
    JLabel lblAngkaPlayer, lblAngkaComputer;
    IconPanel ikonPlayer, ikonComputer;
    RoundButton btnRock, btnScissors, btnPaper, btnReset;

    public RockPaperScissors() {
        setTitle("Game RockPaperScissors");
        setSize(460, 540);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        GradientPanel root = new GradientPanel();
        root.setLayout(null);
        setContentPane(root);

        lblJudul = new JLabel("ROCK  PAPER  SCISSORS", SwingConstants.CENTER);
        gayaLabel(lblJudul, 20, Font.BOLD, Color.WHITE);
        lblJudul.setBounds(0, 20, 444, 40);
        root.add(lblJudul);

        RoundPanel kartuScore = new RoundPanel();
        kartuScore.setBounds(42, 75, 360, 72);
        root.add(kartuScore);

        JLabel namaP = new JLabel("PLAYER", SwingConstants.CENTER);
        gayaLabel(namaP, 12, Font.BOLD, new Color(196, 181, 253));
        namaP.setBounds(0, 8, 120, 18);
        kartuScore.add(namaP);

        JLabel namaC = new JLabel("COMPUTER", SwingConstants.CENTER);
        gayaLabel(namaC, 12, Font.BOLD, new Color(196, 181, 253));
        namaC.setBounds(240, 8, 120, 18);
        kartuScore.add(namaC);

        lblAngkaPlayer = new JLabel("0", SwingConstants.CENTER);
        gayaLabel(lblAngkaPlayer, 30, Font.BOLD, Color.WHITE);
        lblAngkaPlayer.setBounds(0, 26, 120, 40);
        kartuScore.add(lblAngkaPlayer);

        JLabel titik = new JLabel(":", SwingConstants.CENTER);
        gayaLabel(titik, 30, Font.BOLD, new Color(255, 255, 255, 120));
        titik.setBounds(120, 24, 120, 40);
        kartuScore.add(titik);

        lblAngkaComputer = new JLabel("0", SwingConstants.CENTER);
        gayaLabel(lblAngkaComputer, 30, Font.BOLD, Color.WHITE);
        lblAngkaComputer.setBounds(240, 26, 120, 40);
        kartuScore.add(lblAngkaComputer);

        RoundPanel kartuPlayer = new RoundPanel();
        kartuPlayer.setBounds(42, 165, 170, 130);
        root.add(kartuPlayer);

        ikonPlayer = new IconPanel();
        ikonPlayer.setBounds(35, 10, 100, 78);
        kartuPlayer.add(ikonPlayer);

        lblPlayer = new JLabel("Player : -", SwingConstants.CENTER);
        gayaLabel(lblPlayer, 14, Font.BOLD, Color.WHITE);
        lblPlayer.setBounds(0, 96, 170, 24);
        kartuPlayer.add(lblPlayer);

        RoundPanel kartuComputer = new RoundPanel();
        kartuComputer.setBounds(232, 165, 170, 130);
        root.add(kartuComputer);

        ikonComputer = new IconPanel();
        ikonComputer.setBounds(35, 10, 100, 78);
        kartuComputer.add(ikonComputer);

        lblComputer = new JLabel("Computer : -", SwingConstants.CENTER);
        gayaLabel(lblComputer, 14, Font.BOLD, Color.WHITE);
        lblComputer.setBounds(0, 96, 170, 24);
        kartuComputer.add(lblComputer);

        btnRock = new RoundButton("Rock", new Color(99, 102, 241));
        btnRock.setBounds(42, 315, 105, 48);
        root.add(btnRock);

        btnScissors = new RoundButton("Scissors", new Color(236, 72, 153));
        btnScissors.setBounds(169, 315, 105, 48);
        root.add(btnScissors);

        btnPaper = new RoundButton("Paper", new Color(20, 184, 166));
        btnPaper.setBounds(297, 315, 105, 48);
        root.add(btnPaper);

        lblHasil = new JLabel("Hasil : Silakan pilih!", SwingConstants.CENTER);
        gayaLabel(lblHasil, 18, Font.BOLD, Color.WHITE);
        lblHasil.setBounds(0, 385, 444, 34);
        root.add(lblHasil);

        btnReset = new RoundButton("Reset Skor", new Color(71, 85, 105));
        btnReset.setBounds(152, 435, 140, 38);
        root.add(btnReset);

        btnRock.addActionListener(e -> mainkan("Rock"));
        btnScissors.addActionListener(e -> mainkan("Scissors"));
        btnPaper.addActionListener(e -> mainkan("Paper"));
        btnReset.addActionListener(e -> reset());
    }

    void gayaLabel(JLabel l, int ukuran, int gaya, Color warna) {
        l.setFont(new Font("SansSerif", gaya, ukuran));
        l.setForeground(warna);
    }

    void mainkan(String player) {
        int acak = (int) (Math.random() * 3);
        String computer = pilihan[acak];

        lblPlayer.setText("Player : " + player);
        lblComputer.setText("Computer : " + computer);
        ikonPlayer.setJenis(player);
        ikonComputer.setJenis(computer);

        String hasil;
        Color warna;
        if (player.equals(computer)) {
            hasil = "Draw!";
            warna = SERI;
        } else if ((player.equals("Rock") && computer.equals("Scissors"))
                || (player.equals("Scissors") && computer.equals("Paper"))
                || (player.equals("Paper") && computer.equals("Rock"))) {
            hasil = "Player Wins!";
            warna = MENANG;
            scorePlayer++;
        } else {
            hasil = "Computer Wins!";
            warna = KALAH;
            scoreComputer++;
        }

        lblHasil.setText("Hasil : " + hasil);
        lblHasil.setForeground(warna);
        lblAngkaPlayer.setText(String.valueOf(scorePlayer));
        lblAngkaComputer.setText(String.valueOf(scoreComputer));
    }

    void reset() {
        scorePlayer = 0;
        scoreComputer = 0;
        lblAngkaPlayer.setText("0");
        lblAngkaComputer.setText("0");
        lblPlayer.setText("Player : -");
        lblComputer.setText("Computer : -");
        ikonPlayer.setJenis(null);
        ikonComputer.setJenis(null);
        lblHasil.setText("Hasil : Silakan pilih!");
        lblHasil.setForeground(Color.WHITE);
    }

    // ===== Ikon Rock / Paper / Scissors digambar sendiri (tanpa font emoji) =====
    static class IconPanel extends JPanel {
        private String jenis = null; // null = belum memilih

        IconPanel() {
            setOpaque(false);
        }

        void setJenis(String jenis) {
            this.jenis = jenis;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setStroke(new BasicStroke(3f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

            if (jenis == null) {
                g2.setFont(new Font("SansSerif", Font.BOLD, 48));
                g2.setColor(new Color(255, 255, 255, 140));
                FontMetrics fm = g2.getFontMetrics();
                int x = (getWidth() - fm.stringWidth("?")) / 2;
                int y = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
                g2.drawString("?", x, y);
                g2.dispose();
                return;
            }

            // area gambar 80x80, diskalakan & ditengahkan
            double s = Math.min(getWidth(), getHeight()) / 80.0;
            g2.translate((getWidth() - 80 * s) / 2, (getHeight() - 80 * s) / 2);
            g2.scale(s, s);

            switch (jenis) {
                case "Rock":
                    gambarRock(g2);
                    break;
                case "Paper":
                    gambarPaper(g2);
                    break;
                default:
                    gambarScissors(g2);
            }
            g2.dispose();
        }

        private void gambarRock(Graphics2D g2) {
            Path2D batu = new Path2D.Double();
            batu.moveTo(10, 55);
            batu.curveTo(5, 35, 20, 15, 38, 14);
            batu.curveTo(58, 10, 74, 25, 72, 45);
            batu.curveTo(71, 62, 55, 70, 38, 68);
            batu.curveTo(24, 68, 12, 64, 10, 55);
            batu.closePath();

            g2.setPaint(new GradientPaint(20, 10, new Color(203, 213, 225), 60, 70, new Color(71, 85, 105)));
            g2.fill(batu);
            g2.setColor(new Color(51, 65, 85));
            g2.draw(batu);

            // retakan
            g2.setStroke(new BasicStroke(2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g2.setColor(new Color(51, 65, 85, 160));
            g2.drawLine(44, 30, 50, 42);
            g2.drawLine(50, 42, 44, 52);
            g2.drawLine(30, 50, 24, 58);

            // kilau
            g2.setColor(new Color(255, 255, 255, 110));
            g2.fill(new Ellipse2D.Double(20, 22, 18, 10));
        }

        private void gambarPaper(Graphics2D g2) {
            Path2D kertas = new Path2D.Double();
            kertas.moveTo(14, 6);
            kertas.lineTo(48, 6);
            kertas.lineTo(66, 24);
            kertas.lineTo(66, 74);
            kertas.lineTo(14, 74);
            kertas.closePath();

            g2.setColor(Color.WHITE);
            g2.fill(kertas);
            g2.setColor(new Color(148, 163, 184));
            g2.draw(kertas);

            // lipatan sudut
            Path2D lipat = new Path2D.Double();
            lipat.moveTo(48, 6);
            lipat.lineTo(48, 24);
            lipat.lineTo(66, 24);
            lipat.closePath();
            g2.setColor(new Color(203, 213, 225));
            g2.fill(lipat);
            g2.setColor(new Color(148, 163, 184));
            g2.draw(lipat);

            // garis teks
            g2.setColor(new Color(148, 163, 184));
            g2.drawLine(24, 38, 56, 38);
            g2.drawLine(24, 49, 56, 49);
            g2.drawLine(24, 60, 44, 60);
        }

        private void gambarScissors(Graphics2D g2) {
            // lingkaran pegangan
            g2.setStroke(new BasicStroke(5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g2.setColor(new Color(236, 72, 153));
            g2.draw(new Ellipse2D.Double(10, 56, 20, 20));
            g2.draw(new Ellipse2D.Double(50, 56, 20, 20));

            // bilah (garis gelap lalu terang supaya ada outline)
            int[][] garis = {{22, 6, 56, 60}, {58, 6, 24, 60}};
            g2.setStroke(new BasicStroke(9f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g2.setColor(new Color(51, 65, 85));
            for (int[] l : garis) g2.drawLine(l[0], l[1], l[2], l[3]);
            g2.setStroke(new BasicStroke(5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g2.setColor(new Color(226, 232, 240));
            for (int[] l : garis) g2.drawLine(l[0], l[1], l[2], l[3]);

            // titik poros
            g2.setColor(new Color(51, 65, 85));
            g2.fill(new Ellipse2D.Double(36, 29, 8, 8));
        }
    }

    static class GradientPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setPaint(new GradientPaint(0, 0, BG_ATAS, getWidth(), getHeight(), BG_BAWAH));
            g2.fillRect(0, 0, getWidth(), getHeight());
            g2.dispose();
        }
    }

    static class RoundPanel extends JPanel {
        RoundPanel() {
            setOpaque(false);
            setLayout(null);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(CARD);
            g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 28, 28);
            g2.setColor(CARD_BORDER);
            g2.setStroke(new BasicStroke(1.5f));
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 28, 28);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    static class RoundButton extends JButton {
        private final Color warna;
        private boolean hover = false;

        RoundButton(String teks, Color warna) {
            super(teks);
            this.warna = warna;
            setFont(new Font("SansSerif", Font.BOLD, 13));
            setForeground(Color.WHITE);
            setContentAreaFilled(false);
            setFocusPainted(false);
            setBorderPainted(false);
            setCursor(new Cursor(Cursor.HAND_CURSOR));
            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    hover = true;
                    repaint();
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    hover = false;
                    repaint();
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            Color dasar = warna;
            if (getModel().isPressed()) dasar = warna.darker();
            else if (hover) dasar = warna.brighter();

            g2.setPaint(new GradientPaint(0, 0, dasar.brighter(), 0, getHeight(), dasar));
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 24, 24);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    public static void main(String[] args) {
        new RockPaperScissors().setVisible(true);
    }
}
