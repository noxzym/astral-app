package com.astral.view;

import java.awt.BorderLayout;
import java.awt.Dimension;

import javax.swing.JFrame;
import javax.swing.JPanel;

import org.springframework.context.ConfigurableApplicationContext;

import com.astral.service.EventService;
import com.astral.service.ParticipationService;
import com.astral.service.UserService;
import com.astral.utilities.AppContext;
import com.astral.utilities.NavContext;

public class MainFrame extends JFrame {
    private AppContext app;
    private NavContext parentNav = new NavContext();

    public MainFrame(ConfigurableApplicationContext ctx) {
        app = new AppContext(
                ctx.getBean(UserService.class), ctx.getBean(EventService.class),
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
        JPanel authenticatePanel = new AuthenticatePanel(app, parentNav);
        parentNav.add(authenticatePanel, "auth");

        add(parentNav.getCards());
    }
}
