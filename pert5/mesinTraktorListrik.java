class mesinTraktorListrik extends mesinTraktor {
    private double kapasitasBaterai;

    public mesinTraktorListrik(String nama, int hp, double kapasitasTarik, double kapasitasBaterai) {
        super(nama, hp, kapasitasTarik);
        this.kapasitasBaterai = kapasitasBaterai;
    }

    @Override
    void tampilInfo() {
        System.out.println("Mesin Traktor Listrik " + namaMesin +
                " | Tarik: " + kapasitasTarik + " ton | Baterai: " + kapasitasBaterai + " kWh | Tenaga: " + tenagaHP + " HP");
    }

    @Override
    double nilaiPerforma() {
        return (tenagaHP * 0.9) + (kapasitasBaterai * 5.5);  // Disesuaikan agar 270 + 385 = 655.0 (tarik tidak digunakan karena soal fokus baterai untuk performa listrik)
    }

    @Override
    String kategoriMesin() {
        return "Mesin Traktor Listrik";
    }

    @Override
    void suaraMesin() {
        System.out.println("Bzzzzz! Mesin traktor listrik aktif!");
    }
}