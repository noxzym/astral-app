package com.astral.view;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Dimension;
import java.awt.GridLayout;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import org.springframework.context.ConfigurableApplicationContext;

import com.astral.service.EventService;
import com.astral.service.ParticipationService;
import com.astral.service.UserService;
import com.astral.utilities.AppContext;
import com.astral.utilities.ViewUtils;

public class MainFrame extends JFrame {
    private AppContext app;

    private CardLayout cardLayout = new CardLayout();
    private JPanel cards = new JPanel(cardLayout);

    public MainFrame(ConfigurableApplicationContext ctx) {
        app = new AppContext(
                ctx.getBean(UserService.class),
                ctx.getBean(EventService.class),
                ctx.getBean(ParticipationService.class));

        initWindow();
        initComponents();
    }

    private void initWindow() {
        setTitle("Astra - Smart Event Tracking & Attendance Hub");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setPreferredSize(new Dimension(900, 600));
        setResizable(false);
        // setUndecorated(true);

        pack();
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());
    }

    private void initComponents() {
        JPanel container = new JPanel(new GridLayout(1, 2));

        JPanel leftPanel = createLeftPanel();
        JPanel rightPanel = createRightPanel();

        container.add(leftPanel);
        container.add(rightPanel);

        JLabel label = ViewUtils.createLabel("test", "font: bold $h00.font", SwingConstants.CENTER);
        add(label);

        add(container);
    }

    private JPanel createLeftPanel() {
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));

        JLabel appName = ViewUtils.createLabel("Astral", "font: bold $h0.font", SwingConstants.CENTER);
        JLabel appDescription = ViewUtils.createLabel("Smart Event Tracking & Attendance Hub", "",
                SwingConstants.CENTER);

        leftPanel.add(Box.createVerticalGlue());
        leftPanel.add(appName);
        leftPanel.add(appDescription);
        leftPanel.add(Box.createVerticalGlue());

        return leftPanel;
    }

    private JPanel createRightPanel() {
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));

        JPanel loginPanel = new LoginPanel(app, cardLayout, cards);
        JPanel registerPanel = new RegisterPanel(app, cardLayout, cards);

        cards.add(loginPanel, "login");
        cards.add(registerPanel, "register");

        rightPanel.add(Box.createVerticalGlue());
        rightPanel.add(cards);
        rightPanel.add(Box.createVerticalGlue());

        return rightPanel;
    }

    public static void main(String[] args) {
        com.formdev.flatlaf.FlatLightLaf.setup();

        // javax.swing.SwingUtilities.invokeLater(() -> {
        // MainFrame frame = new MainFrame();
        // frame.setVisible(true);
        // });
    }
}
