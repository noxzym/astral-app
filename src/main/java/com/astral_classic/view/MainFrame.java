package com.astral_classic.view;

import java.awt.BorderLayout;
import java.awt.Color;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import org.springframework.context.ConfigurableApplicationContext;

import com.astral_classic.util.FormData;

public class MainFrame extends JFrame {
    private FormData formData = new FormData();

    public MainFrame(ConfigurableApplicationContext ctx) {
        setTitle("Astral Classic - Sistem Tracking Event");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setSize(900, 600);
        setResizable(false);
        setLocationRelativeTo(null);

        // Panel Utama
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        mainPanel.setBackground(new Color(240, 242, 245));

        JPanel headerPanel = new HeaderPanel();
        JPanel formPanel = new FormPanel(ctx, formData);

        ButtonPanel buttonPanel = (ButtonPanel) formPanel.getComponent(1);

        JPanel tablePanel = new TabelPanel(formData, buttonPanel);

        buttonPanel.loadAllEventsFromDatabase();

        // Panel atas
        JPanel topPanel = new JPanel(new BorderLayout(0, 10));
        topPanel.setOpaque(false);
        topPanel.add(headerPanel, BorderLayout.NORTH);
        topPanel.add(formPanel, BorderLayout.CENTER);

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(tablePanel, BorderLayout.CENTER);

        add(mainPanel);
    }
}