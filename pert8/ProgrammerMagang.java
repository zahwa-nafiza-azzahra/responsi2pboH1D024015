package pert8;

public class ProgrammerMagang implements KaryawanKontrak, AksesSistem {

    // Atribut sesuai template
    private String nama;
    private double gajiPerJam;
    private String pinRahasia;
    private boolean sedangLogin;

    // Constructor sesuai permintaan
    public ProgrammerMagang(String nama, double gajiPerJam, String pinRahasia) {
        this.nama = nama;
        this.gajiPerJam = gajiPerJam;
        this.pinRahasia = pinRahasia;
        this.sedangLogin = false;
    }

    // ==================== IMPLEMENTASI KaryawanKontrak ====================
    @Override
    public double hitungGaji(int jamKerja) {
        double total = jamKerja * gajiPerJam;
        System.out.println("Gaji " + nama + " untuk " + jamKerja + " jam: Rp " + total);
        return total;
    }

    @Override
    public void perpanjangKontrak(int durasiBulan) {
        System.out.println("Kontrak " + nama + " diperpanjang " + durasiBulan + " bulan.");
    }

    // Override default method → harus return nilai baru untuk magang
    @Override
    public String getStatusCuti() {
        return "Tersedia 5 hari";  // Khusus magang, bukan 12 hari
    }

    // ==================== IMPLEMENTASI AksesSistem ====================
    @Override
    public void login(String pin) {
        if (pin.equals(this.pinRahasia)) {
            sedangLogin = true;
            System.out.println("Login berhasil! Selamat datang, " + nama + " (Magang IT)");
        } else {
            System.out.println("Login gagal! PIN salah.");
        }
    }

    @Override
    public void logout() {
        if (sedangLogin) {
            System.out.println("Logout berhasil. Sampai jumpa, " + nama + "!");
            sedangLogin = false;
        } else {
            System.out.println("Tidak ada sesi login yang aktif.");
        }
    }

    // Override default method → harus return nilai baru untuk magang
    @Override
    public String getRoleAkses() {
        return "Magang IT";  // Bukan "Staff Biasa"
    }
}