package com.astral.utilities;

import java.awt.CardLayout;
import java.awt.Component;

import javax.swing.JPanel;

import lombok.Getter;

@Getter
public class NavContext extends CardLayout {
    private JPanel cards = new JPanel(this);

    public void add(Component comp, Object constraints) {
        cards.add(comp, constraints);
    }

    public void show(String name) {
        super.show(cards, name);
    }
}
