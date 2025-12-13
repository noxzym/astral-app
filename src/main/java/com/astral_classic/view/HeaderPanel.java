package com.astral_classic.view;

import java.awt.BorderLayout;
import java.awt.Color;

import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import com.formdev.flatlaf.FlatClientProperties;

public class HeaderPanel extends JPanel {
    public HeaderPanel() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(new Color(41, 128, 185));
        setBorder(new EmptyBorder(20, 20, 20, 20));
        putClientProperty(FlatClientProperties.STYLE, "arc: 20");

        JLabel lblTitle = new JLabel("Astral - Sistem Tracking Event");
        lblTitle.putClientProperty(FlatClientProperties.STYLE, "font: bold $h1.font");
        lblTitle.setForeground(Color.WHITE);

        JLabel lblSubtitle = new JLabel("Kelola dan Monitor Event Anda");
        lblSubtitle.putClientProperty(FlatClientProperties.STYLE, "font: bold $large.font");
        lblSubtitle.setForeground(new Color(236, 240, 241));

        add(lblTitle, BorderLayout.NORTH);
        add(lblSubtitle, BorderLayout.SOUTH);
    }
}
