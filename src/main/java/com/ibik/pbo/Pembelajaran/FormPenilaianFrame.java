package com.ibik.pbo.Pembelajaran;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FormPenilaianFrame extends JFrame implements ActionListener {

    private JTextField txtNpm, txtNama;
    private JRadioButton[] rbNilai;
    private ButtonGroup groupNilai;
    private JButton btnSave, btnDelete, btnClear;
    private JMenuItem miNew, miSave, miExit;
    private JTable table;
    private DefaultTableModel model;

    public FormPenilaianFrame() {
        setTitle("Latihan 05");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setSize(800, 450);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));

        buildMenu();

        JLabel title = new JLabel("FORM PENILAIAN MATAKULIAH PBO", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.PLAIN, 20));
        add(title, BorderLayout.NORTH);

        add(buildFormPanel(), BorderLayout.WEST);
        add(buildTablePanel(), BorderLayout.CENTER);
    }

    private void buildMenu() {
        JMenuBar bar = new JMenuBar();
        JMenu file = new JMenu("File");
        miNew = new JMenuItem("New");
        miSave = new JMenuItem("Save");
        miExit = new JMenuItem("Exit");
        miNew.addActionListener(this);
        miSave.addActionListener(this);
        miExit.addActionListener(this);
        file.add(miNew);
        file.add(miSave);
        file.add(miExit);

        bar.add(file);
        bar.add(new JMenu("Edit"));
        bar.add(new JMenu("Help"));
        setJMenuBar(bar);
    }

    private JPanel buildFormPanel() {
        JPanel form = new JPanel(new GridLayout(7, 1, 4, 4));
        form.setBorder(BorderFactory.createTitledBorder("Data Mahasiswa"));

        txtNpm = new JTextField();
        txtNama = new JTextField();

        String[] grades = {"A", "B", "C", "D", "E", "F"};
        rbNilai = new JRadioButton[grades.length];
        groupNilai = new ButtonGroup();
        JPanel pnlNilai = new JPanel();
        for (int i = 0; i < grades.length; i++) {
            rbNilai[i] = new JRadioButton(grades[i]);
            groupNilai.add(rbNilai[i]);
            pnlNilai.add(rbNilai[i]);
        }

        btnSave = new JButton("Save");
        btnDelete = new JButton("Delete");
        btnClear = new JButton("Clear");
        btnSave.addActionListener(this);
        btnDelete.addActionListener(this);
        btnClear.addActionListener(this);
        JPanel pnlBtn = new JPanel(new GridLayout(1, 3, 6, 6));
        pnlBtn.add(btnSave);
        pnlBtn.add(btnDelete);
        pnlBtn.add(btnClear);

        form.add(new JLabel("NPM"));
        form.add(txtNpm);
        form.add(new JLabel("Nama"));
        form.add(txtNama);
        form.add(new JLabel("Nilai"));
        form.add(pnlNilai);
        form.add(pnlBtn);
        return form;
    }

    private JScrollPane buildTablePanel() {
        model = new DefaultTableModel(new Object[]{"NPM", "Nama", "Nilai"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        model.addRow(new Object[]{"212310018", "FATHURAHMAN AL FARIDZI", "B"});
        model.addRow(new Object[]{"212310019", "MUHAMMAD RAFI ZUHAIR ARTA", "C"});
        model.addRow(new Object[]{"212310020", "MUHAMAD SUBHAN RIZKI AFIA", "A"});

        table = new JTable(model);
        // klik baris tabel -> isi form (MouseListener)
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                if (row < 0) {
                    return;
                }
                txtNpm.setText(model.getValueAt(row, 0).toString());
                txtNama.setText(model.getValueAt(row, 1).toString());
                String nilai = model.getValueAt(row, 2).toString();
                for (JRadioButton rb : rbNilai) {
                    rb.setSelected(rb.getText().equals(nilai));
                }
            }
        });
        return new JScrollPane(table);
    }

    private String getSelectedNilai() {
        for (JRadioButton rb : rbNilai) {
            if (rb.isSelected()) {
                return rb.getText();
            }
        }
        return null;
    }

    private void clearForm() {
        txtNpm.setText("");
        txtNama.setText("");
        groupNilai.clearSelection();
        table.clearSelection();
    }

    private void saveData() {
        String npm = txtNpm.getText().trim();
        String nama = txtNama.getText().trim();
        String nilai = getSelectedNilai();

        if (npm.isEmpty() || nama.isEmpty() || nilai == null) {
            JOptionPane.showMessageDialog(this, "NPM, Nama, dan Nilai wajib diisi",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        // jika NPM sudah ada -> update, jika belum -> tambah baris baru
        for (int i = 0; i < model.getRowCount(); i++) {
            if (model.getValueAt(i, 0).toString().equals(npm)) {
                model.setValueAt(nama, i, 1);
                model.setValueAt(nilai, i, 2);
                clearForm();
                return;
            }
        }
        model.addRow(new Object[]{npm, nama, nilai});
        clearForm();
    }

    private void deleteData() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Pilih baris yang akan dihapus",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        model.removeRow(row);
        clearForm();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();
        if (src == btnSave || src == miSave) {
            saveData();
        } else if (src == btnDelete) {
            deleteData();
        } else if (src == btnClear || src == miNew) {
            clearForm();
        } else if (src == miExit) {
            int ok = JOptionPane.showConfirmDialog(this, "Keluar dari aplikasi?",
                    "Exit", JOptionPane.YES_NO_OPTION);
            if (ok == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        }
    }
}
