package com.ibik.pbo.Pembelajaran;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Login extends JFrame implements ActionListener {

    JLabel lblEmail, lblPassword;
    JTextField txtEmail;
    JPasswordField txtPassword;
    JCheckBox cbRemember;
    JButton btnLogin, btnRegister;

    String emailBenar = "rievannyda@gmail.com";
    String passwordBenar = "252310043";

    public Login() {
        setTitle("Form Login");
        setSize(350, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new GridLayout(5, 2, 5, 5));

        lblEmail = new JLabel("Email");
        txtEmail = new JTextField();

        lblPassword = new JLabel("Password");
        txtPassword = new JPasswordField();

        cbRemember = new JCheckBox("Remember Password");

        btnLogin = new JButton("Login");
        btnRegister = new JButton("Register");

        btnLogin.addActionListener(this);
        btnRegister.addActionListener(this);

        add(lblEmail);
        add(txtEmail);
        add(lblPassword);
        add(txtPassword);
        add(cbRemember);
        add(new JLabel(""));
        add(btnRegister);
        add(btnLogin);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == btnLogin) {

            String email = txtEmail.getText();
            String password = new String(txtPassword.getPassword());

            if (email.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Silahkan mengisi data dengan benar");

            } else if (email.equals(emailBenar)
                    && password.equals(passwordBenar)) {

                JOptionPane.showMessageDialog(this,
                    "Selamat Datang Asisten Dosen PBO");

            } else {
                JOptionPane.showMessageDialog(this,
                    "Data yang anda masukan salah");
            }

        } else if (e.getSource() == btnRegister) {

            new Latihan02();
            dispose();
        }
    }

    public static void main(String[] args) {
        new Login().setVisible(true);
    }
}
