import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

class MenuTidakDitemukanException extends Exception {
    public MenuTidakDitemukanException(String message) {
        super(message);
    }
}

public class Menu {
    private ArrayList<MenuItem> daftarMenu;

    public Menu() {
        daftarMenu = new ArrayList<>();
    }

    public void tambahMenu(MenuItem item) {
        daftarMenu.add(item);
    }

    public void tampilkanMenu() {
        if (daftarMenu.isEmpty()) {
            System.out.println("Menu restoran masih kosong.");
            return;
        }
        System.out.println("\n=== DAFTAR MENU RESTORAN ===");
        for (int i = 0; i < daftarMenu.size(); i++) {
            System.out.print((i + 1) + ". ");
            daftarMenu.get(i).tampilMenu();
        }
    }

    public MenuItem getItem(int index) throws MenuTidakDitemukanException {
        if (index < 0 || index >= daftarMenu.size()) {
            throw new MenuTidakDitemukanException("Item menu nomor " + (index + 1) + " tidak ditemukan!");
        }
        return daftarMenu.get(index);
    }

    public void simpanKeFile(String fileName) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            for (MenuItem item : daftarMenu) {
                writer.println(item.toFileFormat());
            }
            System.out.println("Menu berhasil diperbarui di file.");
        } catch (IOException e) {
            System.out.println("Terjadi kesalahan saat menyimpan menu: " + e.getMessage());
        }
    }

    public void muatDariFile(String fileName) {
        File file = new File(fileName);
        if (!file.exists()) return;

        daftarMenu.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(";");
                if (data[0].equals("Makanan")) {
                    tambahMenu(new Makanan(data[1], Double.parseDouble(data[2])));
                } else if (data[0].equals("Minuman")) {
                    tambahMenu(new Minuman(data[1], Double.parseDouble(data[2])));
                } else if (data[0].equals("Diskon")) {
                    tambahMenu(new Diskon(data[1], Double.parseDouble(data[2])));
                }
            }
            System.out.println("Daftar menu berhasil dimuat.");
        } catch (IOException | NumberFormatException e) {
            System.out.println("Gagal memuat file menu: " + e.getMessage());
        }
    }
}