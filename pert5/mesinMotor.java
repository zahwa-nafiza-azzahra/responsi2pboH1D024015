class mesinMotor extends defaultMesin {
    private String tipeMotor;

    public mesinMotor(String nama, int hp, String tipeMotor) {
        super(nama, hp);
        this.tipeMotor = tipeMotor;
    }

    @Override
    double nilaiPerforma() {
        return tenagaHP * 1.2;
    }

    @Override
    void tampilInfo() {
        System.out.println("Mesin Motor " + namaMesin + " | Tipe: " + tipeMotor + " | Tenaga: " + tenagaHP + " HP");
    }

    @Override
    String kategoriMesin() {
        return "Mesin Motor";
    }

    void suaraMesin() {
        System.out.println("Brummm! Mesin motor menyala!");
    }
}