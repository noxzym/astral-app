package com.astral_classic.view;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import org.springframework.context.ConfigurableApplicationContext;

import com.astral_classic.model.EventModel;
import com.astral_classic.service.EventService;
import com.astral_classic.util.FormData;
import com.formdev.flatlaf.FlatClientProperties;

public class ButtonPanel extends JPanel {
    private FormData formData;
    private EventService eventService;
    private String selectedEventId = null;

    public ButtonPanel(ConfigurableApplicationContext ctx, FormData formData) {
        this.formData = formData;
        this.eventService = ctx.getBean(EventService.class);

        setLayout(new GridLayout(0, 1, 0, 4));
        setOpaque(false);

        JButton btnTambah = createStyledButton("Tambah Event", new Color(46, 204, 113));
        JButton btnUpdate = createStyledButton("Update Event", new Color(52, 152, 219));
        JButton btnHapus = createStyledButton("Hapus Event", new Color(231, 76, 60));
        JButton btnBersihkan = createStyledButton("Reset Form", new Color(149, 165, 166));

        btnTambah.addActionListener(addEventToDatabase());
        btnUpdate.addActionListener(updateEventInDatabase());
        btnHapus.addActionListener(deleteEventFromDatabase());
        btnBersihkan.addActionListener(clearFormListener());

        add(btnTambah);
        add(btnUpdate);
        add(btnHapus);
        add(btnBersihkan);

        loadAllEventsFromDatabase();
    }

    private JButton createStyledButton(String text, Color color) {
        JButton button = new JButton(text);
        button.putClientProperty(FlatClientProperties.STYLE, "font: bold");
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(140, 35));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                button.setBackground(color.darker());
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                button.setBackground(color);
            }
        });

        return button;
    }

    private ActionListener addEventToDatabase() {
        return e -> {
            if (validateInput()) {
                try {
                    Date dateValue = (Date) formData.getSpinnerTanggal().getValue();
                    LocalDate tanggal = dateValue.toInstant()
                            .atZone(ZoneId.systemDefault())
                            .toLocalDate();

                    EventModel event = EventModel.builder()
                            .namaEvent(formData.getTxtNamaEvent().getText().trim())
                            .tanggal(tanggal)
                            .lokasi(formData.getTxtLokasi().getText().trim())
                            .jumlahPeserta(Integer.parseInt(formData.getTxtPeserta().getText().trim()))
                            .status(formData.getCmbStatus().getSelectedItem().toString())
                            .deskripsi(formData.getTxtDeskripsi().getText().trim())
                            .build();

                    EventModel savedEvent = eventService.saveEvent(event);

                    loadAllEventsFromDatabase();
                    clearForm();

                    JOptionPane.showMessageDialog(
                            this.getParent(),
                            "Event berhasil ditambahkan ke database!\nID: " + savedEvent.getId(),
                            "Success",
                            JOptionPane.INFORMATION_MESSAGE);

                } catch (IllegalArgumentException ex) {
                    JOptionPane.showMessageDialog(
                            this.getParent(),
                            "Validasi Error: " + ex.getMessage(),
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(
                            this.getParent(),
                            "Error menambahkan event: " + ex.getMessage(),
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                    ex.printStackTrace();
                }
            }
        };
    }

    private ActionListener updateEventInDatabase() {
        return e -> {
            int row = formData.getTableEvent().getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(
                        this.getParent(),
                        "Pilih event dari tabel yang akan diupdate!",
                        "Warning",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (validateInput()) {
                try {
                    selectedEventId = formData.getTableModel().getValueAt(row, 0).toString();

                    Date dateValue = (Date) formData.getSpinnerTanggal().getValue();
                    LocalDate tanggal = dateValue.toInstant()
                            .atZone(ZoneId.systemDefault())
                            .toLocalDate();

                    EventModel event = EventModel.builder()
                            .namaEvent(formData.getTxtNamaEvent().getText().trim())
                            .tanggal(tanggal)
                            .lokasi(formData.getTxtLokasi().getText().trim())
                            .jumlahPeserta(Integer.parseInt(formData.getTxtPeserta().getText().trim()))
                            .status(formData.getCmbStatus().getSelectedItem().toString())
                            .deskripsi(formData.getTxtDeskripsi().getText().trim())
                            .build();

                    eventService.updateEvent(selectedEventId, event);

                    loadAllEventsFromDatabase();
                    clearForm();

                    JOptionPane.showMessageDialog(
                            this.getParent(),
                            "Event berhasil diupdate di database!",
                            "Success",
                            JOptionPane.INFORMATION_MESSAGE);

                } catch (IllegalArgumentException ex) {
                    JOptionPane.showMessageDialog(
                            this.getParent(),
                            "Validasi Error: " + ex.getMessage(),
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                } catch (RuntimeException ex) {
                    JOptionPane.showMessageDialog(
                            this.getParent(),
                            ex.getMessage(),
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(
                            this.getParent(),
                            "Error mengupdate event: " + ex.getMessage(),
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                    ex.printStackTrace();
                }
            }
        };
    }

    private ActionListener deleteEventFromDatabase() {
        return e -> {
            int row = formData.getTableEvent().getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(
                        this.getParent(),
                        "Pilih event dari tabel yang akan dihapus!",
                        "Warning",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(
                    this.getParent(),
                    "Apakah Anda yakin ingin menghapus event ini dari database?",
                    "Konfirmasi",
                    JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                try {
                    selectedEventId = formData.getTableModel().getValueAt(row, 0).toString();

                    eventService.deleteEvent(selectedEventId);

                    loadAllEventsFromDatabase();
                    clearForm();

                    JOptionPane.showMessageDialog(
                            this.getParent(),
                            "Event berhasil dihapus dari database!",
                            "Success",
                            JOptionPane.INFORMATION_MESSAGE);

                } catch (RuntimeException ex) {
                    JOptionPane.showMessageDialog(
                            this.getParent(),
                            ex.getMessage(),
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(
                            this.getParent(),
                            "Error menghapus event: " + ex.getMessage(),
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                    ex.printStackTrace();
                }
            }
        };
    }

    public void loadAllEventsFromDatabase() {
        try {
            if (formData.getTableModel() == null) {
                System.err.println("TableModel is null! Make sure TablePanel is initialized first.");
                return;
            }

            formData.getTableModel().setRowCount(0);

            List<EventModel> events = eventService.getAllEvents();

            for (EventModel event : events) {
                Object[] row = {
                        event.getId(),
                        event.getNamaEvent(),
                        event.getTanggal().toString(),
                        event.getLokasi(),
                        event.getJumlahPeserta(),
                        event.getStatus(),
                        event.getDeskripsi()
                };
                formData.getTableModel().addRow(row);
            }

            System.out.println("Successfully loaded " + events.size() + " events from database");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(
                    this.getParent(),
                    "Error loading events dari database: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    public void loadEventToForm(String eventId) {
        try {
            EventModel event = eventService.getEventById(eventId)
                    .orElseThrow(() -> new RuntimeException("Event tidak ditemukan dengan ID: " + eventId));

            selectedEventId = event.getId();

            formData.getTxtNamaEvent().setText(event.getNamaEvent());
            formData.getTxtLokasi().setText(event.getLokasi());
            formData.getTxtPeserta().setText(event.getJumlahPeserta().toString());
            formData.getTxtDeskripsi().setText(event.getDeskripsi());
            formData.getCmbStatus().setSelectedItem(event.getStatus());

            Date date = Date.from(
                    event.getTanggal()
                            .atStartOfDay(ZoneId.systemDefault())
                            .toInstant());
            formData.getSpinnerTanggal().setValue(date);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(
                    this.getParent(),
                    "Error loading event: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private ActionListener clearFormListener() {
        return e -> clearForm();
    }

    private void clearForm() {
        selectedEventId = null;
        formData.getTxtNamaEvent().setText("");
        formData.getTxtLokasi().setText("");
        formData.getTxtPeserta().setText("");
        formData.getTxtDeskripsi().setText("");
        formData.getCmbStatus().setSelectedIndex(0);
        formData.getSpinnerTanggal().setValue(new Date());
        formData.getTableEvent().clearSelection();
    }

    private boolean validateInput() {
        if (formData.getTxtNamaEvent().getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(
                    this.getParent(),
                    "Nama event harus diisi!",
                    "Validasi",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (formData.getTxtLokasi().getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(
                    this.getParent(),
                    "Lokasi harus diisi!",
                    "Validasi",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (formData.getTxtPeserta().getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(
                    this.getParent(),
                    "Jumlah peserta harus diisi!",
                    "Validasi",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }
        try {
            int peserta = Integer.parseInt(formData.getTxtPeserta().getText().trim());
            if (peserta <= 0) {
                JOptionPane.showMessageDialog(
                        this.getParent(),
                        "Jumlah peserta harus lebih dari 0!",
                        "Validasi",
                        JOptionPane.ERROR_MESSAGE);
                return false;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this.getParent(),
                    "Jumlah peserta harus berupa angka!",
                    "Validasi",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }
}
