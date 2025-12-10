package com.astral.utilities;

import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

import com.formdev.flatlaf.FlatClientProperties;

public class ViewUtils {
    public static Dimension size = new Dimension(300, 40);

    public static JLabel createLabel(String text, String style, int allignment) {
        JLabel label = new JLabel(text);
        fixSize(label);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        label.setHorizontalAlignment(allignment);
        label.putClientProperty(FlatClientProperties.STYLE, style);

        return label;
    }

    public static JButton createButton(String buttonName) {
        JButton button = new JButton(buttonName);
        fixSize(button);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.putClientProperty(FlatClientProperties.STYLE, "arc: 20; font: bold");
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    public static JLabel createCallToAction(String text, Runnable action) {
        JLabel callToAction = ViewUtils.createLabel(text, "", SwingConstants.CENTER);
        callToAction.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                action.run();
            };
        });
        callToAction.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return callToAction;
    }

    public static void fixSize(Component component) {
        component.setPreferredSize(size);
        component.setMaximumSize(size);
        component.setMinimumSize(size);
    }
}
