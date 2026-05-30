import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Menu menuRestoran = new Menu();
        Pesanan pesananSekarang = new Pesanan();

        final String MENU_FILE = "menu_restoran.txt";
        final String STRUK_FILE = "struk_terakhir.txt";

        menuRestoran.muatDariFile(MENU_FILE);
        boolean berjalan = true;

        while (berjalan) {
            System.out.println("\n--- SISTEM MANAJEMEN RESTORAN ---");
            System.out.println("1. Tambah Item Baru ke Menu");
            System.out.println("2. Tampilkan Menu Restoran");
            System.out.println("3. Terima Pesanan Pelanggan");
            System.out.println("4. Hitung & Cetak Struk Pesanan");
            System.out.println("5. Muat Struk dari File");
            System.out.println("6. Keluar");
            System.out.print("Pilih opsi (1-6): ");

            try {
                int pilihan = scanner.nextInt();
                scanner.nextLine();

                switch (pilihan) {
                    case 1:
                        System.out.println("Pilih jenis (1=Makanan, 2=Minuman, 3=Diskon): ");
                        int jenisItem = scanner.nextInt();
                        scanner.nextLine();

                        System.out.print("Nama Item: ");
                        String nama = scanner.nextLine();

                        if (jenisItem == 1) {
                            System.out.print("Harga: ");
                            double harga = scanner.nextDouble();
                            menuRestoran.tambahMenu(new Makanan(nama, harga));
                        } else if (jenisItem == 2) {
                            System.out.print("Harga: ");
                            double harga = scanner.nextDouble();
                            menuRestoran.tambahMenu(new Minuman(nama, harga));
                        } else if (jenisItem == 3) {
                            System.out.print("Persentase Diskon (cth: 10 untuk 10%): ");
                            double diskon = scanner.nextDouble();
                            menuRestoran.tambahMenu(new Diskon(nama, diskon));
                        } else {
                            System.out.println("Pilihan tidak valid.");
                        }
                        menuRestoran.simpanKeFile(MENU_FILE);
                        break;

                    case 2:
                        menuRestoran.tampilkanMenu();
                        break;

                    case 3:
                        boolean sedangMemesan = true;
                        while (sedangMemesan) {
                            menuRestoran.tampilkanMenu();
                            System.out.println("0. Selesai memesan (Kembali ke menu utama)");
                            System.out.print("Masukkan nomor menu yang dipesan (0 - selesai): ");
                            int noMenu = scanner.nextInt();

                            // Struktur keputusan untuk keluar dari menu pesanan
                            if (noMenu == 0) {
                                sedangMemesan = false;
                                System.out.println("Pemesanan selesai, kembali ke menu utama.");
                                break; 
                            }

                            System.out.print("Masukkan jumlah pesanan: ");
                            int qty = scanner.nextInt();
                            try {
                                // Dikurangi 1 karena index ArrayList dimulai dari 0
                                MenuItem itemDipesan = menuRestoran.getItem(noMenu - 1);
                                pesananSekarang.tambahPesanan(itemDipesan, qty);
                            } catch (MenuTidakDitemukanException e) {
                                System.out.println("Error: " + e.getMessage());
                            }
                        }
                        break;

                    case 4:
                        pesananSekarang.cetakStruk();
                        pesananSekarang.simpanStrukKeFile(STRUK_FILE);
                        pesananSekarang = new Pesanan(); // Reset untuk pesanan berikutnya
                        break;

                    case 5:
                        System.out.println("\n--- MEMUAT STRUK TERSIMPAN ---");
                        try (BufferedReader br = new BufferedReader(new FileReader(STRUK_FILE))) {
                            String baris;
                            while ((baris = br.readLine()) != null) {
                                System.out.println(baris);
                            }
                        } catch (IOException e) {
                            System.out.println("Gagal membaca atau struk belum tersedia: " + e.getMessage());
                        }
                        break;

                    case 6:
                        berjalan = false;
                        System.out.println("Keluar dari program.");
                        break;

                    default:
                        System.out.println("Opsi tidak valid.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Input harus berupa angka numerik.");
                scanner.nextLine();
            }
        }
        scanner.close();
    }
}