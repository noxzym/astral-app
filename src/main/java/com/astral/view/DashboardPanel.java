package com.astral.view;

import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import com.astral.utilities.AppContext;
import com.astral.utilities.ViewUtils;

public class DashboardPanel extends JPanel {
    public DashboardPanel(AppContext app) {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        JLabel header = ViewUtils.createLabel("Halo, " + app.getCurrentUser().getFullName(), "font: bold $h1.font",
                SwingConstants.CENTER);

        add(header);
    }
}
