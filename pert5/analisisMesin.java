public class analisisMesin {
    public static void main(String[] args) {
        defaultMesin[] daftarMesin = new defaultMesin[3];

        daftarMesin[0] = new mesinMotor("Honda Supra X", 125, "Bebek");
        daftarMesin[1] = new mesinTraktor("Kubota MX5200", 520, 5.0);  // Tarik 5.0 agar match output soal
        daftarMesin[2] = new mesinTraktorListrik("EcoTrac Z900", 300, 4.2, 70);

        System.out.println("=== DATA MESIN MEGATECH ===");

        for (defaultMesin m : daftarMesin) {
            m.tampilInfo();
            System.out.println("Kategori: " + m.kategoriMesin());
            System.out.println("Performa: " + m.nilaiPerforma());
            System.out.println();
        }

        System.out.println("=== SUARA MESIN ===");
        for (defaultMesin mesin : daftarMesin) {
            System.out.print(mesin.namaMesin + " → ");
            if (mesin instanceof mesinMotor) {
                ((mesinMotor) mesin).suaraMesin();
            } else if (mesin instanceof mesinTraktorListrik) {
                ((mesinTraktorListrik) mesin).suaraMesin();
            } else if (mesin instanceof mesinTraktor) {
                ((mesinTraktor) mesin).suaraMesin();
            }
        }

        System.out.println("\n=== MESIN PERFORMA TERTINGGI ===");
        defaultMesin terbaik = daftarMesin[0];
        for (defaultMesin m : daftarMesin) {
            if (m.nilaiPerforma() > terbaik.nilaiPerforma()) {
                terbaik = m;
            }
        }
        System.out.println(terbaik.namaMesin + " → " + terbaik.nilaiPerforma());

        System.out.println("\n=== TOP 3 MESIN TERBAIK ===");
        // Sorting manual (descending performa)
        for (int i = 0; i < daftarMesin.length - 1; i++) {
            for (int j = i + 1; j < daftarMesin.length; j++) {
                if (daftarMesin[i].nilaiPerforma() < daftarMesin[j].nilaiPerforma()) {
                    defaultMesin temp = daftarMesin[i];
                    daftarMesin[i] = daftarMesin[j];
                    daftarMesin[j] = temp;
                }
            }
        }
        for (int i = 0; i < daftarMesin.length; i++) {
            System.out.println((i + 1) + ". " + daftarMesin[i].namaMesin + " → " + daftarMesin[i].nilaiPerforma());
        }
    }
}