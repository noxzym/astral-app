package com.astral.view;

import java.awt.CardLayout;
import java.awt.Dimension;
import java.awt.event.ActionListener;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import com.astral.utilities.AppContext;
import com.astral.utilities.ViewUtils;
import com.formdev.flatlaf.FlatClientProperties;

public class LoginPanel extends JPanel {
    Dimension size = new Dimension(300, 40);
    JTextField usernameEmailInputField = new JTextField();
    JPasswordField passwordInputField = new JPasswordField();

    public LoginPanel(AppContext app, CardLayout cardLayout, JPanel cards) {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        // Header
        JLabel header = ViewUtils.createLabel("Log In", "font: bold $h1.font", SwingConstants.LEFT);

        // Username
        JLabel usernameEmail = ViewUtils.createLabel("Username / Email", "font: bold", SwingConstants.LEFT);
        ViewUtils.fixSize(usernameEmailInputField);
        usernameEmailInputField.putClientProperty(FlatClientProperties.STYLE, "arc: 20");

        // Password
        JLabel password = ViewUtils.createLabel("Password", "font: bold", SwingConstants.LEFT);
        ViewUtils.fixSize(passwordInputField);
        passwordInputField.putClientProperty(FlatClientProperties.STYLE, "arc: 20");

        // Login Button
        JButton loginButton = ViewUtils.createButton("Login");
        loginButton.addActionListener(onLoginButtonClicked(app));

        // Register Button
        JLabel registerButton = ViewUtils.createCallToAction(
                "Belum punya akun? Buat Yuk!",
                onRegisterButtonClicked(cardLayout, cards));

        add(Box.createVerticalGlue());
        add(header);
        add(Box.createVerticalStrut(8));
        add(usernameEmail);
        add(usernameEmailInputField);
        add(Box.createVerticalStrut(4));
        add(password);
        add(passwordInputField);
        add(Box.createVerticalStrut(8));
        add(loginButton);
        add(Box.createVerticalStrut(4));
        add(registerButton);
        add(Box.createVerticalGlue());
    }

    private ActionListener onLoginButtonClicked(AppContext app) {
        return e -> {
            String usernameEmail = usernameEmailInputField.getText();
            String password = new String(passwordInputField.getPassword());

            try {
                boolean isAuthenticated = app.userService.authenticate(usernameEmail, password);

                if (isAuthenticated) {
                    JOptionPane.showMessageDialog(this, "Login berhasil!");
                } else {
                    JOptionPane.showMessageDialog(this, "Username atau Password salah.");
                }
            } catch (Exception err) {
                JOptionPane.showMessageDialog(this, err.getMessage());
                return;
            }
        };
    }

    private Runnable onRegisterButtonClicked(CardLayout cardLayout, JPanel cards) {
        return () -> cardLayout.show(cards, "register");
    }
}
