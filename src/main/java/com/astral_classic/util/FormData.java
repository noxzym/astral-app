package com.astral_classic.util;

import javax.swing.JComboBox;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import lombok.Data;

@Data
public class FormData {
    private JTable tableEvent;
    private DefaultTableModel tableModel;
    private JTextField txtNamaEvent, txtLokasi, txtPeserta;
    private JComboBox<String> cmbStatus;
    private JTextArea txtDeskripsi;
    private JSpinner spinnerTanggal;
}
