package com.astral.view;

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

import com.astral.model.Enums.UserRole;
import com.astral.model.UserModel;
import com.astral.utilities.AppContext;
import com.astral.utilities.NavContext;
import com.astral.utilities.ViewUtils;
import com.formdev.flatlaf.FlatClientProperties;

public class RegisterPanel extends JPanel {
    JTextField fullnameInputField = new JTextField();
    JTextField usernameInputField = new JTextField();
    JTextField emailInputField = new JTextField();
    JPasswordField passwordInputField = new JPasswordField();

    public RegisterPanel(AppContext app, NavContext authNav) {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        // Header
        JLabel header = ViewUtils.createLabel("Register", "font: bold $h1.font", SwingConstants.LEFT);

        // Fullname
        JLabel fullname = ViewUtils.createLabel("Fullname", "font: bold", SwingConstants.LEFT);
        ViewUtils.fixSize(fullnameInputField);
        fullnameInputField.putClientProperty(FlatClientProperties.STYLE, "arc: 20");

        // Username
        JLabel username = ViewUtils.createLabel("Username", "font: bold", SwingConstants.LEFT);
        ViewUtils.fixSize(usernameInputField);
        usernameInputField.putClientProperty(FlatClientProperties.STYLE, "arc: 20");

        // Email
        JLabel email = ViewUtils.createLabel("Email", "font: bold", SwingConstants.LEFT);
        ViewUtils.fixSize(emailInputField);
        emailInputField.putClientProperty(FlatClientProperties.STYLE, "arc: 20");

        // Password
        JLabel password = ViewUtils.createLabel("Password", "font: bold", SwingConstants.LEFT);
        ViewUtils.fixSize(passwordInputField);
        passwordInputField.putClientProperty(FlatClientProperties.STYLE, "arc: 20");

        // Register Button
        JButton registerButton = ViewUtils.createButton("Register");
        registerButton.addActionListener(onRegisterButtonClicked(app, authNav));

        // Login Button
        JLabel loginButton = ViewUtils
                .createCallToAction("Sudah punya akun? Login Yuk!", onLoginButtonClicked(authNav));

        add(Box.createVerticalGlue());
        add(header);
        add(Box.createVerticalStrut(8));
        add(fullname);
        add(fullnameInputField);
        add(Box.createVerticalStrut(4));
        add(username);
        add(usernameInputField);
        add(Box.createVerticalStrut(4));
        add(email);
        add(emailInputField);
        add(Box.createVerticalStrut(4));
        add(password);
        add(passwordInputField);
        add(Box.createVerticalStrut(8));
        add(registerButton);
        add(Box.createVerticalStrut(4));
        add(loginButton);
        add(Box.createVerticalGlue());
    }

    private ActionListener onRegisterButtonClicked(
            AppContext app, NavContext authNav) {
        return e -> {
            UserModel userModel = new UserModel();
            userModel.setFullName(fullnameInputField.getText());
            userModel.setUsername(usernameInputField.getText());
            userModel.setEmail(emailInputField.getText());
            userModel.setPassword(new String(passwordInputField.getPassword()));
            userModel.setRole(UserRole.USER);

            try {
                app.getUserService().register(userModel);
            } catch (Exception err) {
                JOptionPane.showMessageDialog(this, err.getMessage());
                return;
            }

            JOptionPane.showMessageDialog(this, "Register berhasil, silahkan login ulang.");

            authNav.show("login");
        };
    }

    private Runnable onLoginButtonClicked(NavContext authNav) {
        return () -> authNav.show("login");
    }
}
