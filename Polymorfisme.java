public class Polymorfisme {
    public static void main(String[] args) {
        Kue[] kue = new Kue[20];// ada 20 kue

        kue[0]  = new KuePesanan("Kue Coklat", 50000, 1.5);
        kue[1]  = new KueJadi("Kue Nastar", 30000, 10);
        kue[2]  = new KuePesanan("Kue Keju", 45000, 2.0);
        kue[3]  = new KueJadi("Kue Sus", 20000, 15);
        kue[4]  = new KuePesanan("Kue Lapis", 40000, 1.2);
        kue[5]  = new KueJadi("Kue Putri Salju", 35000, 8);
        kue[6]  = new KuePesanan("Kue Red Velvet", 60000, 1.8);
        kue[7]  = new KueJadi("Kue Bolu", 25000, 12);
        kue[8]  = new KuePesanan("Kue Pandan", 30000, 2.5);
        kue[9]  = new KueJadi("Kue Kering", 15000, 20);
        kue[10] = new KuePesanan("Kue Tart", 75000, 1.0);
        kue[11] = new KueJadi("Kue Donat", 12000, 25);
        kue[12] = new KuePesanan("Kue Oreo", 55000, 1.3);
        kue[13] = new KueJadi("Kue Cubit", 10000, 30);
        kue[14] = new KuePesanan("Kue Durian", 80000, 2.2);
        kue[15] = new KueJadi("Kue Brownies", 40000, 7);
        kue[16] = new KuePesanan("Kue Strawberry", 65000, 1.7);
        kue[17] = new KueJadi("Kue Kastengel", 28000, 14);
        kue[18] = new KuePesanan("Kue Matcha", 70000, 1.4);
        kue[19] = new KueJadi("Kue Choco Chips", 22000, 18);

        double totalHargaSemuaKue = 0;
        double totalHargaPesanan = 0;
        double totalBeratPesanan = 0;
        double totalHargaJadi = 0;
        double totalJumlahJadi = 0;
        
        // Inisialisasi kue termahal dengan elemen pertama array
        Kue kueTermahal = kue[0];

        System.out.println("=== DAFTAR KUE ===");
        
        // Iterasi dari array tersebut
        for (Kue Kue : kue) {
            
            // a. Tampilkan semua kue dan jenis kuenya
            String jenisKue = (Kue instanceof KuePesanan) ? "[Kue Pesanan]" : "[Kue Jadi]";
            double hargaAkhir = Kue.hitungHarga();
            System.out.println(jenisKue + " " + Kue.toString() + ", Harga Akhir: Rp" + hargaAkhir);

            // b. Hitung total harga yang didapat dari semua jenis kue
            totalHargaSemuaKue += hargaAkhir;

            // Memisahkan perhitungan berdasarkan jenis kue
            if (Kue instanceof KuePesanan) {
                // c. Hitung total harga dan total berat dari KuePesanan
                totalHargaPesanan += hargaAkhir;
                totalBeratPesanan += ((KuePesanan) Kue).getBerat();
            } else if (Kue instanceof KueJadi) {
                // d. Hitung total harga dan total jumlah dari KueJadi
                totalHargaJadi += hargaAkhir;
                totalJumlahJadi += ((KueJadi) Kue).getJumlah();
            }

            // e. Mengecek kue dengan harga akhir terbesar
            if (hargaAkhir > kueTermahal.hitungHarga()) {
                kueTermahal = Kue;
            }
        }

        // Menampilkan output perhitungan
        System.out.println("\n=== RINGKASAN DATA KUE ===");
        System.out.println("b. Total harga semua jenis kue     : Rp" + totalHargaSemuaKue);
        System.out.println("c. Total harga Kue Pesanan         : Rp" + totalHargaPesanan);
        System.out.println("   Total berat Kue Pesanan         : " + totalBeratPesanan + " kg");
        System.out.println("d. Total harga Kue Jadi            : Rp" + totalHargaJadi);
        System.out.println("   Total jumlah Kue Jadi           : " + totalJumlahJadi + " buah");
        
        System.out.println("\n=== KUE DENGAN HARGA TERMAHAL ===");
        String jenisTermahal = (kueTermahal instanceof KuePesanan) ? "Kue Pesanan" : "Kue Jadi";
        System.out.println("Jenis Kue : " + jenisTermahal);
        System.out.println("Informasi : " + kueTermahal.toString());
        System.out.println("Harga     : Rp" + kueTermahal.hitungHarga());
    }   
}