public class Main {
    public static void main(String[] args) {
        Goods[] daftarBarang=  {
            new Book("Pemrograman Java", 120000, "John Doe"),
            new Toy("Lego Set", 250000, 7),
            new Food("Coklat Batang", 15000, 250)
        };

        System.out.println("=== Daftar Barang di Toko ===");
        for (Goods barang : daftarBarang) {
            barang.display();
            System.out.printf("Harga: Rp%,.0f\n", barang.getPrice());
            if (barang instanceof Taxable) {
                double pajak = ((Taxable) barang).calculateTax();
                System.out.printf("PPN (6%%): Rp%,.0f\n", pajak);
                System.out.printf("Total Harga + PPN: Rp%,.0f\n", barang.getPrice() + pajak);
            } else {
                System.out.println("Barang ini bebas PPN.");
            }
            System.out.println("-----------------------------");
        }
        System.out.println("Catatan: PPN (Pajak Pertambahan Nilai) dikenakan pada barang tertentu sesuai peraturan di Indonesia.");
    }
}