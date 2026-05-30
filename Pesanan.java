import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

public class Pesanan {
    private ArrayList<PesananItem> daftarPesanan;

    public Pesanan() {
        daftarPesanan = new ArrayList<>();
    }

    public void tambahPesanan(MenuItem item, int kuantitas) {
        boolean ditemukan = false;
        for (PesananItem pItem : daftarPesanan) {
            if (pItem.getItem().getNama().equalsIgnoreCase(item.getNama())) {
                pItem.tambahKuantitas(kuantitas);
                ditemukan = true;
                break;
            }
        }
        if (!ditemukan) {
            daftarPesanan.add(new PesananItem(item, kuantitas));
        }
        System.out.println(item.getNama() + " (" + kuantitas + "x) berhasil ditambahkan.");
    }

    public double hitungTotal() {
        double subtotal = 0;
        double totalDiskonPersen = 0;

        for (PesananItem pItem : daftarPesanan) {
            MenuItem item = pItem.getItem();
            if (item instanceof Diskon) {
                totalDiskonPersen += ((Diskon) item).getDiskonPersen() * pItem.getKuantitas();
            } else {
                subtotal += pItem.getHargaTotal();
            }
        }
        if (totalDiskonPersen > 100) totalDiskonPersen = 100;

        double potongan = subtotal * (totalDiskonPersen / 100);
        return subtotal - potongan;
    }

    public void cetakStruk() {
        System.out.println("\n=== STRUK PESANAN ===");
        double subtotal = 0;

        for (PesananItem pItem : daftarPesanan) {
            MenuItem item = pItem.getItem();
            if (!(item instanceof Diskon)) {
                System.out.printf("- %-15s x%-3d : Rp%.2f\n", item.getNama(), pItem.getKuantitas(), pItem.getHargaTotal());
                subtotal += pItem.getHargaTotal();
            }
        }

        System.out.printf("\nSubtotal         : Rp%.2f\n", subtotal);
        for (PesananItem pItem : daftarPesanan) {
            MenuItem item = pItem.getItem();
            if (item instanceof Diskon) {
                System.out.printf("Diskon (%s) x%d : %.1f%%\n", item.getNama(), pItem.getKuantitas(), ((Diskon) item).getDiskonPersen() * pItem.getKuantitas());
            }
        }
        System.out.printf("TOTAL BAYAR      : Rp%.2f\n", hitungTotal());
        System.out.println("=====================");
    }

    public void simpanStrukKeFile(String fileName) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            writer.println("=== STRUK PESANAN ===");
            double subtotal = 0;
            for (PesananItem pItem : daftarPesanan) {
                MenuItem item = pItem.getItem();
                if (!(item instanceof Diskon)) {
                    writer.printf("- %-15s x%-3d : Rp%.2f\n", item.getNama(), pItem.getKuantitas(), pItem.getHargaTotal());
                    subtotal += pItem.getHargaTotal();
                }
            }
            writer.printf("\nSubtotal         : Rp%.2f\n", subtotal);
            for (PesananItem pItem : daftarPesanan) {
                MenuItem item = pItem.getItem();
                if (item instanceof Diskon) {
                    writer.printf("Diskon (%s) x%d : %.1f%%\n", item.getNama(), pItem.getKuantitas(), ((Diskon) item).getDiskonPersen() * pItem.getKuantitas());
                }
            }
            writer.printf("TOTAL BAYAR      : Rp%.2f\n", hitungTotal());
            writer.println("=====================");
        } catch (IOException e) {
            System.out.println("Gagal menyimpan struk: " + e.getMessage());
        }
    }
}