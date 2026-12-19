package com.ibik.pbo.Pembelajaran;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Latihan02 extends JFrame implements ActionListener {

    JTextField txtNama, txtEmail, txtTelepon;
    JRadioButton rbPerempuan, rbLaki;
    JComboBox<String> cbWarga;
    JButton btnSubmit;

    public Latihan02() {
        setTitle("Form Registrasi");
        setSize(400, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new GridLayout(6, 2, 5, 5));

        txtNama = new JTextField();
        txtEmail = new JTextField();
        txtTelepon = new JTextField();

        rbPerempuan = new JRadioButton("Female");
        rbLaki = new JRadioButton("Male");

        ButtonGroup gender = new ButtonGroup();
        gender.add(rbPerempuan);
        gender.add(rbLaki);

        JPanel panelGender = new JPanel();
        panelGender.add(rbPerempuan);
        panelGender.add(rbLaki);

        cbWarga = new JComboBox<>(
            new String[]{"Indonesia", "Asing"}
        );

        btnSubmit = new JButton("Submit");
        btnSubmit.addActionListener(this);

        add(new JLabel("Fullname"));
        add(txtNama);

        add(new JLabel("Email"));
        add(txtEmail);

        add(new JLabel("Phone"));
        add(txtTelepon);

        add(new JLabel("Gender"));
        add(panelGender);

        add(new JLabel("Citizenship"));
        add(cbWarga);

        add(new JLabel(""));
        add(btnSubmit);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String nama = txtNama.getText();
        String email = txtEmail.getText();
        String telepon = txtTelepon.getText();

        if (nama.isEmpty() || email.isEmpty()
                || telepon.isEmpty()
                || (!rbPerempuan.isSelected()
                && !rbLaki.isSelected())) {

            JOptionPane.showMessageDialog(this,
                "Data tidak boleh kosong. Silakan periksa kembali isian anda.");

        } else {

            String gender = rbPerempuan.isSelected()
                ? "Female" : "Male";

            String data = "Nama: " + nama
                + "\nEmail: " + email
                + "\nTelepon: " + telepon
                + "\nGender: " + gender
                + "\nCitizenship: " + cbWarga.getSelectedItem();

            int pilihan = JOptionPane.showConfirmDialog(
            	    this,
            	    data + "\n\nApakah data sudah benar?",
            	    "Konfirmasi Data",
            	    JOptionPane.YES_NO_OPTION
            	);

            	if (pilihan == JOptionPane.YES_OPTION) {
            	    new Latihan04();
            	    dispose();
            	}
        }
    }
}
