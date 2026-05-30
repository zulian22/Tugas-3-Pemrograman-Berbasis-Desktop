public class Minuman extends MenuItem {
    public Minuman(String nama, double harga) {
        super(nama, harga, "Minuman");
    }

    @Override
    public void tampilMenu() {
        System.out.printf("[Minuman] %-15s | Harga: Rp%-10.2f\n", getNama(), getHarga());
    }

    @Override
    public String toFileFormat() {
        return "Minuman;" + getNama() + ";" + getHarga();
    }
}