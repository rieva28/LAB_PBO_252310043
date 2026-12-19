
package com.ibik.pbo.Pembelajaran;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class Latihan04 extends JFrame implements ActionListener {

    JTextField txtNpm, txtNama;
    JRadioButton rbA, rbB, rbC, rbD, rbE, rbF;
    JButton btnSave, btnDelete, btnClear;
    JTable tabel;
    DefaultTableModel model;

    public Latihan04() {

        setTitle("FORM PENILAIAN MATA KULIAH PBO");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("File");
        JMenuItem keluar = new JMenuItem("Keluar");

        keluar.addActionListener(e -> dispose());
        menu.add(keluar);
        menuBar.add(menu);
        setJMenuBar(menuBar);

        JPanel panelForm = new JPanel(new GridLayout(4, 2, 5, 5));

        txtNpm = new JTextField();
        txtNama = new JTextField();

        rbA = new JRadioButton("A");
        rbB = new JRadioButton("B");
        rbC = new JRadioButton("C");
        rbD = new JRadioButton("D");
        rbE = new JRadioButton("E");
        rbF = new JRadioButton("F");

        ButtonGroup nilai = new ButtonGroup();
        nilai.add(rbA);
        nilai.add(rbB);
        nilai.add(rbC);
        nilai.add(rbD);
        nilai.add(rbE);
        nilai.add(rbF);

        JPanel panelNilai = new JPanel();
        panelNilai.add(rbA);
        panelNilai.add(rbB);
        panelNilai.add(rbC);
        panelNilai.add(rbD);
        panelNilai.add(rbE);
        panelNilai.add(rbF);

        btnSave = new JButton("Save");
        btnDelete = new JButton("Delete");
        btnClear = new JButton("Clear");

        btnSave.addActionListener(this);
        btnDelete.addActionListener(this);
        btnClear.addActionListener(this);

        JPanel panelTombol = new JPanel();
        panelTombol.add(btnSave);
        panelTombol.add(btnDelete);
        panelTombol.add(btnClear);

        panelForm.add(new JLabel("NPM"));
        panelForm.add(txtNpm);

        panelForm.add(new JLabel("Nama"));
        panelForm.add(txtNama);

        panelForm.add(new JLabel("Nilai"));
        panelForm.add(panelNilai);

        panelForm.add(new JLabel(""));
        panelForm.add(panelTombol);

        String[] kolom = {"NPM", "Nama", "Nilai"};

        model = new DefaultTableModel(kolom, 0);
        tabel = new JTable(model);

        add(panelForm, BorderLayout.NORTH);
        add(new JScrollPane(tabel), BorderLayout.CENTER);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == btnSave) {

            String npm = txtNpm.getText();
            String nama = txtNama.getText();
            String nilai = "";

            if (rbA.isSelected()) nilai = "A";
            else if (rbB.isSelected()) nilai = "B";
            else if (rbC.isSelected()) nilai = "C";
            else if (rbD.isSelected()) nilai = "D";
            else if (rbE.isSelected()) nilai = "E";
            else if (rbF.isSelected()) nilai = "F";

            if (npm.isEmpty() || nama.isEmpty() || nilai.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Data tidak boleh kosong");
            } else {
                model.addRow(new Object[]{npm, nama, nilai});
                clearForm();
            }

        } else if (e.getSource() == btnDelete) {

            int baris = tabel.getSelectedRow();

            if (baris >= 0) {
                model.removeRow(baris);
            } else {
                JOptionPane.showMessageDialog(this,
                    "Pilih data yang ingin dihapus");
            }

        } else if (e.getSource() == btnClear) {
            clearForm();
        }
    }

    private void clearForm() {
        txtNpm.setText("");
        txtNama.setText("");

        rbA.setSelected(false);
        rbB.setSelected(false);
        rbC.setSelected(false);
        rbD.setSelected(false);
        rbE.setSelected(false);
        rbF.setSelected(false);
    }
}
