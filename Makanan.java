public class Makanan extends MenuItem {
    public Makanan(String nama, double harga) {
        super(nama, harga, "Makanan");
    }

    @Override
    public void tampilMenu() {
        System.out.printf("[Makanan] %-15s | Harga: Rp%-10.2f\n", getNama(), getHarga());
    }

    @Override
    public String toFileFormat() {
        return "Makanan;" + getNama() + ";" + getHarga();
    }
}