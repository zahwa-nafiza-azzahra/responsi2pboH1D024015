public class EWalletPayment implements PaymentMethod {

    private String namaLayanan;     // contoh: OVO, GoPay, DANA
    private double saldo;           // saldo pengguna
    private double nominalTerakhir; // nominal pembayaran terakhir (untuk detail)
    private static final double FEE = 2000.0;  // biaya tetap sesuai contoh soal

    // Constructor sesuai ketentuan soal
    public EWalletPayment(String namaLayanan, double saldoAwal) {
        this.namaLayanan = namaLayanan;
        this.saldo = saldoAwal;
        this.nominalTerakhir = 0.0;
    }

    @Override
    public String processPayment(double amount) {
        if (amount <= 0) {
            return "Pembayaran gagal! Jumlah harus lebih dari 0.";
        }

        double totalDibutuhkan = amount + FEE;

        if (saldo >= totalDibutuhkan) {
            saldo -= totalDibutuhkan;
            nominalTerakhir = amount;
            return "Pembayaran berhasil!";
        } else {
            return "Pembayaran gagal! Saldo tidak cukup.";
        }
    }

    @Override
    public String getPaymentDetails() {
        return "Pembayaran melalui " + namaLayanan +
                " sebesar Rp " + String.format("%.0f", nominalTerakhir) +
                " + biaya admin Rp " + String.format("%.0f", FEE);
    }

    @Override
    public double getTransactionFee() {
        return FEE;
    }

    @Override
    public double getBalance() {
        return saldo;
    }
}