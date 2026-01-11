package org.example.app

import java.awt.*
import javax.swing.*
import javax.swing.table.DefaultTableModel

fun main() {
    SwingUtilities.invokeLater {
        BookingServiceApp()
    }
}

class BookingServiceApp : JFrame("Aplikasi Booking Servis Kendaraan") {

    private val tableModel = DefaultTableModel(
        arrayOf("Jenis Service", "Tanggal", "Jam", "Status"), 0
    )

    init {
        setSize(750, 500)
        setLocationRelativeTo(null)
        defaultCloseOperation = EXIT_ON_CLOSE
        layout = BorderLayout(10, 10)


        // ================= FORM PANEL =================
        val formPanel = JPanel(GridLayout(4, 2, 10, 10))
        formPanel.border = BorderFactory.createTitledBorder("Form Booking Service")

        val cbJenis = JComboBox(arrayOf(
            "Ganti Oli", "Servis Ringan", "Servis Berat"
        ))
        val tfTanggal = JTextField()
        val tfJam = JTextField()
        val btnBooking = JButton("Booking Service")

        formPanel.add(JLabel("Jenis Service"))
        formPanel.add(cbJenis)

        formPanel.add(JLabel("Tanggal (DD/MM/YYYY)"))
        formPanel.add(tfTanggal)

        formPanel.add(JLabel("Jam (HH:MM)"))
        formPanel.add(tfJam)

        formPanel.add(JLabel(""))
        formPanel.add(btnBooking)

        // ================= TABLE =================
        val table = JTable(tableModel)
        val scrollPane = JScrollPane(table)
        scrollPane.border = BorderFactory.createTitledBorder("Riwayat Booking")

        // ================= STATUS BUTTON PANEL =================
        val statusPanel = JPanel(FlowLayout())
        statusPanel.border = BorderFactory.createTitledBorder("Ubah Status Booking")

        val btnConfirm = JButton("Confirm Booking")
        val btnDone = JButton("Finish Service")

        statusPanel.add(btnConfirm)
        statusPanel.add(btnDone)

        // ================= ACTION BOOKING =================
        btnBooking.addActionListener {
            if (tfTanggal.text.isEmpty() || tfJam.text.isEmpty()) {
                JOptionPane.showMessageDialog(
                    this,
                    "Tanggal dan jam harus diisi!",
                    "Peringatan",
                    JOptionPane.WARNING_MESSAGE
                )
            } else {
                // STATUS OTOMATIS PENDING
                tableModel.addRow(arrayOf(
                    cbJenis.selectedItem.toString(),
                    tfTanggal.text,
                    tfJam.text,
                    "Pending"
                ))

                JOptionPane.showMessageDialog(
                    this,
                    "Booking berhasil!\nStatus: Pending",
                    "Sukses",
                    JOptionPane.INFORMATION_MESSAGE
                )

                tfTanggal.text = ""
                tfJam.text = ""
            }
        }

        // ================= CONFIRM STATUS =================
        btnConfirm.addActionListener {
            val row = table.selectedRow
            if (row == -1) {
                JOptionPane.showMessageDialog(
                    this,
                    "Pilih booking terlebih dahulu!",
                    "Info",
                    JOptionPane.INFORMATION_MESSAGE
                )
            } else {
                tableModel.setValueAt("Confirmed", row, 3)
            }
        }

        // ================= DONE STATUS =================
        btnDone.addActionListener {
            val row = table.selectedRow
            if (row == -1) {
                JOptionPane.showMessageDialog(
                    this,
                    "Pilih booking terlebih dahulu!",
                    "Info",
                    JOptionPane.INFORMATION_MESSAGE
                )
            } else {
                tableModel.setValueAt("Done", row, 3)
            }
        }

        // ================= ADD TO FRAME =================
        add(formPanel, BorderLayout.NORTH)
        add(scrollPane, BorderLayout.CENTER)
        add(statusPanel, BorderLayout.SOUTH)

        isVisible = true
    }
}
