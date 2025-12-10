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

import com.astral.model.UserModel;
import com.astral.utilities.AppContext;
import com.astral.utilities.NavContext;
import com.astral.utilities.ViewUtils;
import com.formdev.flatlaf.FlatClientProperties;

public class LoginPanel extends JPanel {
    JTextField usernameEmailInputField = new JTextField();
    JPasswordField passwordInputField = new JPasswordField();

    public LoginPanel(AppContext app, NavContext parentNav, NavContext authNav) {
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
        loginButton.addActionListener(onLoginButtonClicked(app, parentNav));

        // Register Button
        JLabel registerButton = ViewUtils
                .createCallToAction("Belum punya akun? Buat Yuk!", onRegisterButtonClicked(authNav));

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

    private ActionListener onLoginButtonClicked(AppContext app, NavContext parentNav) {
        return e -> {
            String usernameEmail = usernameEmailInputField.getText();
            String password = new String(passwordInputField.getPassword());

            try {
                UserModel loggedInUser = app.getUserService().authenticate(usernameEmail, password);
                app.setCurrentUser(loggedInUser);

                DashboardPanel dashboardPanel = new DashboardPanel(app);
                parentNav.add(dashboardPanel, "dashboard");

                JOptionPane.showMessageDialog(this, "Login berhasil!");

                parentNav.show("dashboard");
            } catch (Exception err) {
                JOptionPane.showMessageDialog(this, err.getMessage());
                return;
            }
        };
    }

    private Runnable onRegisterButtonClicked(NavContext authNav) {
        return () -> authNav.show("register");
    }
}
