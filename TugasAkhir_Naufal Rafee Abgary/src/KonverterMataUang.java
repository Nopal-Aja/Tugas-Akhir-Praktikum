import java.awt.*;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Stack;
import java.util.Queue;
import java.util.LinkedList;

public class KonverterMataUang extends JFrame {

    private JComboBox<String> cmbAsal;
    private JComboBox<String> cmbTujuan;
    private JTextField txtJumlah;
    private JTextField txtHasil;
    private JButton btnKonversi;
    private JButton btnKeluar;
    private JTextArea txtAreaRiwayat;
    private JPanel mainPanel;

    private MataUang model = new MataUang();
    private Stack<String> riwayatStack = new Stack<>();
    private Queue<String> riwayatQueue = new LinkedList<>();

    public KonverterMataUang() {
        setTitle("Aplikasi Konversi Mata Uang - Tugas Akhir Praktikum");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        cmbAsal = new JComboBox<>();
        cmbTujuan = new JComboBox<>();
        txtJumlah = new JTextField(10);
        txtHasil = new JTextField(10);
        txtHasil.setEditable(false);
        btnKonversi = new JButton("KONVERSI");
        btnKeluar = new JButton("KELUAR PROGRAM"); // <-- INISIALISASI TOMBOL KELUAR
        txtAreaRiwayat = new JTextArea(5, 20);
        txtAreaRiwayat.setEditable(false);

        mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));


        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 10, 5));
        inputPanel.add(new JLabel("Jumlah Uang:"));
        inputPanel.add(txtJumlah);
        inputPanel.add(new JLabel("Mata Uang Asal:"));
        inputPanel.add(cmbAsal);
        inputPanel.add(new JLabel("Mata Uang Tujuan:"));
        inputPanel.add(cmbTujuan);
        inputPanel.add(new JLabel("Hasil Konversi:"));
        inputPanel.add(txtHasil);

        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        actionPanel.add(btnKonversi);
        actionPanel.add(btnKeluar);

        JScrollPane scrollPane = new JScrollPane(txtAreaRiwayat);
        JPanel riwayatPanel = new JPanel(new BorderLayout());
        riwayatPanel.setBorder(BorderFactory.createTitledBorder("Riwayat Konversi"));
        riwayatPanel.add(scrollPane, BorderLayout.CENTER);

        mainPanel.add(inputPanel, BorderLayout.NORTH);
        mainPanel.add(actionPanel, BorderLayout.CENTER); // Ganti btnKonversi dengan actionPanel
        mainPanel.add(riwayatPanel, BorderLayout.SOUTH);

        String[] mataUangList = model.getMataUang();
        for (String mu : mataUangList) {
            cmbAsal.addItem(mu);
            cmbTujuan.addItem(mu);
        }

        btnKonversi.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                lakukanKonversi();
            }
        });

        btnKeluar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        setContentPane(mainPanel);
        pack();
        setLocationRelativeTo(null);
    }

    private void lakukanKonversi() {
        if (txtJumlah.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Masukkan jumlah yang akan dikonversi!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            double jumlah = Double.parseDouble(txtJumlah.getText());
            int indeksAsal = cmbAsal.getSelectedIndex();
            int indeksTujuan = cmbTujuan.getSelectedIndex();

            String namaAsal;
            switch (indeksAsal) {
                case 0: namaAsal = "IDR"; break;
                case 1: namaAsal = "USD"; break;
                case 2: namaAsal = "EUR"; break;
                case 3: namaAsal = "GBP"; break;
                case 4: namaAsal = "PHP"; break;
                default: namaAsal = "N/A";
            }

            model.setJumlah(jumlah);
            model.setIndeksAsal(indeksAsal);
            model.setIndeksTujuan(indeksTujuan);
            double hasil = model.konversi();
            String namaTujuan = model.getMataUang()[indeksTujuan];
            txtHasil.setText(String.format("%.2f %s", hasil, namaTujuan));
            catatRiwayat(namaAsal, namaTujuan, jumlah, hasil);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Input jumlah harus berupa angka yang valid!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void catatRiwayat(String asal, String tujuan, double jumlah, double hasil) {
        String riwayat = String.format("%.2f %s -> %.2f %s", jumlah, asal, hasil, tujuan);

        riwayatStack.push(riwayat);
        riwayatQueue.offer(riwayat);

        txtAreaRiwayat.setText("--- RIWAYAT ---\n");
        Stack<String> tempStack = (Stack<String>) riwayatStack.clone();
        int counter = 0;

        do {
            if (!tempStack.isEmpty()) {
                txtAreaRiwayat.append(tempStack.pop() + "\n");
                counter++;
            } else {
                break;
            }
        } while (counter < 3);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new KonverterMataUang().setVisible(true);
        });
    }
}