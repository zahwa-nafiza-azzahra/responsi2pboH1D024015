package pert8;

public class UjiSDM {
    public static void main(String[] args) {

        // Buat objek sesuai soal
        ProgrammerMagang andi = new ProgrammerMagang("Andi", 50000.0, "1234");

        // Pengujian berurutan
        System.out.println("=== UJI METODE KaryawanKontrak ===");
        andi.hitungGaji(160);
        System.out.println("Status cuti: " + andi.getStatusCuti());

        System.out.println("\n=== UJI METODE AksesSistem ===");
        System.out.println("Mencoba login dengan PIN salah...");
        andi.login("9999");

        System.out.println("\nMencoba login dengan PIN benar...");
        andi.login("1234");

        System.out.println("Role akses: " + andi.getRoleAkses());

        System.out.println("\n=== MEMPERPANJANG KONTRAK ===");
        andi.perpanjangKontrak(6);

        System.out.println("\n=== LOGOUT ===");
        andi.logout();
    }
}