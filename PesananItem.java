public class PesananItem {
    private MenuItem item;
    private int kuantitas;

    public PesananItem(MenuItem item, int kuantitas) {
        this.item = item;
        this.kuantitas = kuantitas;
    }

    public MenuItem getItem() { return item; }
    public int getKuantitas() { return kuantitas; }

    public void tambahKuantitas(int qty) {
        this.kuantitas += qty;
    }

    public double getHargaTotal() {
        return item.getHarga() * kuantitas;
    }
}