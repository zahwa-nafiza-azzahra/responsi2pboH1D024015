// Gunakan keyword untuk mewarisi class Karyawan
class Manajer extends Karyawan {
    // Deklarasikan variabel tambahan khusus Manajer
    private double tunjangan;
    
    // Constructor
    public Manajer(String nama, double gajiPokok, double tunjangan) {
        super(nama, gajiPokok); // Memanggil constructor parent class
        this.tunjangan = tunjangan;
    }
    
    // Method Override tampilInfo
    @Override
    void tampilInfo() {
        super.tampilInfo(); // Memanggil method tampilInfo dari parent class
        System.out.println("Tunjangan: Rp " + tunjangan);
        System.out.println("Total Pendapatan: Rp " + (gajiPokok + tunjangan));
    }
}