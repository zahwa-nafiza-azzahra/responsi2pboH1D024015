public class PaymentTest {
    public static void main(String[] args) {

        // Membuat objek EWalletPayment
        EWalletPayment ovo = new EWalletPayment("OVO", 150000);

        System.out.println("=== PROGRAM SISTEM PEMBAYARAN (E-WALLET) ===");
        System.out.println("Saldo awal: " + (int)ovo.getBalance());

        double jumlahBayar = 50000;
        System.out.println("\nMemproses pembayaran sebesar " + (int)jumlahBayar + "...");

        String hasil = ovo.processPayment(jumlahBayar);
        System.out.println(hasil);

        System.out.println("Sisa saldo: " + (int)ovo.getBalance());
        System.out.println(ovo.getPaymentDetails());
        System.out.println("Biaya transaksi: Rp " + (int)ovo.getTransactionFee());
    }
}