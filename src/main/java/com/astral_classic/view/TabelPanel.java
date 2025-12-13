package com.astral_classic.view;

import java.awt.BorderLayout;
import java.awt.Color;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import com.astral_classic.util.FormData;
import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.ui.FlatLineBorder;

public class TabelPanel extends JPanel {
    public TabelPanel(FormData formData, ButtonPanel buttonPanel) {
        setLayout(new BorderLayout(10, 10));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createCompoundBorder(
                new FlatLineBorder(new java.awt.Insets(1, 1, 1, 1), new Color(189, 195, 199), 1, 20),
                new EmptyBorder(20, 20, 20, 20)));
        putClientProperty(FlatClientProperties.STYLE, "arc: 20");

        JLabel lblTitle = new JLabel("Daftar Event");
        lblTitle.putClientProperty(FlatClientProperties.STYLE, "font: bold $h3.font");

        String[] columns = { "ID", "Nama Event", "Tanggal", "Lokasi", "Peserta", "Status", "Deskripsi" };
        DefaultTableModel tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        formData.setTableModel(tableModel);
        JTable tableEvent = new JTable(tableModel);
        formData.setTableEvent(tableEvent);

        tableEvent.setRowHeight(30);
        tableEvent.getTableHeader().putClientProperty(FlatClientProperties.STYLE, "font: bold");
        tableEvent.setSelectionBackground(new Color(52, 152, 219));
        tableEvent.setSelectionForeground(Color.WHITE);
        tableEvent.setGridColor(new Color(189, 195, 199));

        // Add mouse listener untuk load event ke form saat di-klik
        tableEvent.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                int row = tableEvent.getSelectedRow();
                if (row != -1) {
                    String eventId = tableModel.getValueAt(row, 0).toString();
                    buttonPanel.loadEventToForm(eventId);
                }
            }
        });

        JScrollPane scrollPane = new JScrollPane(tableEvent);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(189, 195, 199)));

        add(lblTitle, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }
}
