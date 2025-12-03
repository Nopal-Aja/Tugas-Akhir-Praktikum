public class MataUang {
    // Array untuk menyimpan nama mata uang
    private String[] mataUang = {"Rupiah (IDR)", "US Dollar (USD)", "Euro (EUR)", "Poundsterling (GBP)", "Peso Meksiko (MXN)"};

    // Nilai tukar diperbarui berdasarkan nilai tukar dunia nyata (perkiraan Oktober 2024, dalam USD sebagai standar)
    // Ini memungkinkan konversi fleksibel: nilai tukar dari A ke B dihitung sebagai (nilaiA / nilaiB) * jumlah
    // Contoh: Dari IDR ke USD: (0.0000645 / 1.0) * jumlah = 0.0000645 * jumlah
    // Dari EUR ke IDR: (1.05 / 0.0000645) * jumlah ≈ 16279 * jumlah
    // Dari USD ke EUR: (1.0 / 1.05) * jumlah ≈ 0.952 * jumlah
    private double[] nilaiTukar = {0.0000645, 1.0, 1.05, 1.22, 0.055};

    private double jumlah; // Untuk menyimpan jumlah uang yang akan dikonversi
    private int indeksAsal; // Indeks mata uang asal
    private int indeksTujuan; // Indeks mata uang tujuan

    public void setJumlah(double jumlah) {
        this.jumlah = jumlah;
    }
    public void setIndeksAsal(int indeksAsal) {
        this.indeksAsal = indeksAsal;
    }
    public void setIndeksTujuan(int indeksTujuan) {
        this.indeksTujuan = indeksTujuan;
    }

    public double getJumlah() {
        return jumlah;
    }
    public String[] getMataUang() {
        return mataUang;
    }

    public double konversi() {
        double nilaiAsal = nilaiTukar[indeksAsal];
        double nilaiTujuan = nilaiTukar[indeksTujuan];
        double jumlahDalamStandar = this.jumlah * nilaiAsal;
        double hasilKonversi = jumlahDalamStandar / nilaiTujuan;
        return hasilKonversi;
    }

    // Metode tambahan untuk mendapatkan nilai tukar langsung antara dua mata uang (opsional)
    public double getNilaiTukarLangsung(int indeksAsal, int indeksTujuan) {
        return nilaiTukar[indeksAsal] / nilaiTukar[indeksTujuan];
    }
}
