package com.astral.view;

import java.awt.GridLayout;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import com.astral.utilities.AppContext;
import com.astral.utilities.NavContext;
import com.astral.utilities.ViewUtils;

public class AuthenticatePanel extends JPanel {
    private AppContext app;
    private NavContext parentNav;
    private NavContext authNav = new NavContext();

    public AuthenticatePanel(AppContext app, NavContext parentNav) {
        this.app = app;
        this.parentNav = parentNav;

        initWindow();
    }

    private void initWindow() {
        setLayout(new GridLayout(1, 2));

        JPanel leftPanel = createLeftPanel();
        JPanel rightPanel = createRightPanel();

        add(leftPanel);
        add(rightPanel);
    }

    private JPanel createLeftPanel() {
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));

        JLabel appName = ViewUtils.createLabel("Astral", "font: bold $h0.font", SwingConstants.CENTER);
        JLabel appDescription = ViewUtils
                .createLabel("Smart Event Tracking & Attendance Hub", "", SwingConstants.CENTER);

        leftPanel.add(Box.createVerticalGlue());
        leftPanel.add(appName);
        leftPanel.add(appDescription);
        leftPanel.add(Box.createVerticalGlue());

        return leftPanel;
    }

    private JPanel createRightPanel() {
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));

        JPanel loginPanel = new LoginPanel(app, parentNav, authNav);
        JPanel registerPanel = new RegisterPanel(app, authNav);

        authNav.add(loginPanel, "login");
        authNav.add(registerPanel, "register");

        rightPanel.add(Box.createVerticalGlue());
        rightPanel.add(authNav.getCards());
        rightPanel.add(Box.createVerticalGlue());

        return rightPanel;
    }
}
