public interface PaymentMethod {

    // Memproses pembayaran, mengembalikan status transaksi
    String processPayment(double amount);

    // Mengembalikan informasi/detail transaksi
    String getPaymentDetails();

    // Mengembalikan biaya transaksi (contoh: Rp 2.000)
    double getTransactionFee();

    // Mengembalikan saldo terkini
    double getBalance();
}