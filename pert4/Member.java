class Member extends Customer {
    // Atribut tambahan
    private int poin;
    private String level;
    
    // Constructor
    public Member(String nama, String idCustomer, int totalBelanja, 
                 int poin, String level) {
        super(nama, idCustomer, totalBelanja);
        this.poin = poin;
        this.level = level;
    }
    
    @Override
    void tampilkanInfo() {
        super.tampilkanInfo(); // Memanggil method dari parent class
        System.out.println("Poin Reward: " + poin + " | Level: " + level);
    }
}
