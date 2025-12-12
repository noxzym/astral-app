package com.astral_classic.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SpinnerDateModel;
import javax.swing.border.EmptyBorder;

import org.springframework.context.ConfigurableApplicationContext;

import com.astral_classic.util.FormData;
import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.ui.FlatLineBorder;

public class FormPanel extends JPanel {
    private FormData formData;

    public FormPanel(ConfigurableApplicationContext ctx, FormData formData) {
        this.formData = formData;

        setLayout(new BorderLayout(20, 0));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createCompoundBorder(
                new FlatLineBorder(new Insets(1, 1, 1, 1), new Color(189, 195, 199), 1, 20),
                new EmptyBorder(20, 20, 20, 20)));
        putClientProperty(FlatClientProperties.STYLE, "arc: 20");

        JPanel formPanel = createFormPanel();
        JPanel buttoPanel = new ButtonPanel(ctx, formData);

        add(formPanel, BorderLayout.CENTER);
        add(buttoPanel, BorderLayout.EAST);
    }

    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);

        // Nama Event
        gbc.gridx = 0;
        gbc.gridy = 0;
        JLabel lblNama = new JLabel("Nama Event:");
        lblNama.putClientProperty(FlatClientProperties.STYLE, "font: bold");
        panel.add(lblNama, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        formData.setTxtNamaEvent(new JTextField(20));
        panel.add(formData.getTxtNamaEvent(), gbc);

        // Tanggal
        gbc.gridx = 2;
        gbc.weightx = 0;
        JLabel lblTanggal = new JLabel("Tanggal:");
        lblTanggal.putClientProperty(FlatClientProperties.STYLE, "font: bold");
        panel.add(lblTanggal, gbc);

        gbc.gridx = 3;
        gbc.weightx = 1.0;
        SpinnerDateModel dateModel = new SpinnerDateModel();
        formData.setSpinnerTanggal(new JSpinner(dateModel));
        JSpinner.DateEditor dateEditor = new JSpinner.DateEditor(formData.getSpinnerTanggal(), "dd/MM/yyyy");
        formData.getSpinnerTanggal().setEditor(dateEditor);
        panel.add(formData.getSpinnerTanggal(), gbc);

        // Lokasi
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;
        JLabel lblLokasi = new JLabel("Lokasi:");
        lblLokasi.putClientProperty(FlatClientProperties.STYLE, "font: bold");
        panel.add(lblLokasi, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        formData.setTxtLokasi(new JTextField(20));
        panel.add(formData.getTxtLokasi(), gbc);

        // Jumlah Peserta
        gbc.gridx = 2;
        gbc.weightx = 0;
        JLabel lblPeserta = new JLabel("Jumlah Peserta:");
        lblPeserta.putClientProperty(FlatClientProperties.STYLE, "font: bold");
        panel.add(lblPeserta, gbc);

        gbc.gridx = 3;
        gbc.weightx = 1.0;
        formData.setTxtPeserta(new JTextField(10));
        panel.add(formData.getTxtPeserta(), gbc);

        // Status
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0;
        JLabel lblStatus = new JLabel("Status:");
        lblStatus.putClientProperty(FlatClientProperties.STYLE, "font: bold");
        panel.add(lblStatus, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        String[] statusOptions = { "Direncanakan", "Berlangsung", "Selesai", "Dibatalkan" };
        formData.setCmbStatus(new JComboBox<>(statusOptions));
        panel.add(formData.getCmbStatus(), gbc);

        // Deskripsi
        gbc.gridx = 2;
        gbc.weightx = 0;
        JLabel lblDeskripsi = new JLabel("Deskripsi:");
        lblDeskripsi.putClientProperty(FlatClientProperties.STYLE, "font: bold");
        panel.add(lblDeskripsi, gbc);

        gbc.gridx = 3;
        gbc.weightx = 1.0;
        formData.setTxtDeskripsi(new JTextArea(3, 20));
        formData.getTxtDeskripsi().setLineWrap(true);
        formData.getTxtDeskripsi().setWrapStyleWord(true);
        JScrollPane scrollDeskripsi = new JScrollPane(formData.getTxtDeskripsi());
        panel.add(scrollDeskripsi, gbc);

        return panel;
    }
}
