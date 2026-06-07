import java.io.*;
import java.util.*;

public class RestoranApp {
    private static Menu menuRestoran = new Menu();
    private static Pesanan pesananSaatIni = new Pesanan();
    private static Scanner scanner = new Scanner(System.in);
    private static final String FILE_MENU = "menu_restoran.txt";
    private static final String FILE_STRUK = "struk_pesanan.txt";

    public static void main(String[] args) {
        loadMenuDariFile();
        int pilihan;
        do {
            tampilkanMenuUtama();
            pilihan = scanner.nextInt();
            scanner.nextLine();
            switch (pilihan) {
                case 1:
                    tambahItemKeMenu();
                    break;
                case 2:
                    menuRestoran.tampilkanSemuaMenu();
                    break;
                case 3:
                    terimaPesanan();
                    break;
                case 4:
                    hitungDanTampilkanTotal();
                    break;
                case 5:
                    tampilkanStrukDanSimpanKeFile();
                    break;
                case 6:
                    System.out.println("Terima kasih telah menggunakan sistem restoran.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (pilihan != 6);
    }

    private static void tampilkanMenuUtama() {
        System.out.println("\n===== SISTEM MANAJEMEN RESTORAN =====");
        System.out.println("1. Tambah item ke menu");
        System.out.println("2. Tampilkan semua menu");
        System.out.println("3. Terima pesanan");
        System.out.println("4. Hitung total pesanan");
        System.out.println("5. Tampilkan struk & simpan");
        System.out.println("6. Keluar");
        System.out.print("Pilihan: ");
    }

    private static void tambahItemKeMenu() {
        System.out.println("Tipe item: 1. Makanan  2. Minuman  3. Diskon");
        int tipe = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Nama: ");
        String nama = scanner.nextLine();
        System.out.print("Harga: ");
        double harga = scanner.nextDouble();
        scanner.nextLine();

        try {
            if (tipe == 1) {
                System.out.print("Jenis makanan (contoh: Padang, Jepang): ");
                String jenis = scanner.nextLine();
                menuRestoran.tambahMenuItem(new Makanan(nama, harga, jenis));
            } else if (tipe == 2) {
                System.out.print("Jenis minuman (contoh: Dingin, Panas): ");
                String jenis = scanner.nextLine();
                menuRestoran.tambahMenuItem(new Minuman(nama, harga, jenis));
            } else if (tipe == 3) {
                System.out.print("Diskon (%): ");
                double diskon = scanner.nextDouble();
                menuRestoran.tambahMenuItem(new Diskon(nama, harga, diskon));
            }
            System.out.println("Item berhasil ditambahkan!");
            simpanMenuKeFile();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void terimaPesanan() {
        menuRestoran.tampilkanSemuaMenu();
        if (menuRestoran.getDaftarMenu().isEmpty()) {
            return;
        }
        System.out.print("Pilih nomor menu yang ingin dipesan: ");
        int idx = scanner.nextInt() - 1;
        try {
            MenuItem item = menuRestoran.getMenuItemByIndex(idx);
            pesananSaatIni.tambahPesanan(item);
        } catch (ItemTidakDitemukanException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void hitungDanTampilkanTotal() {
        double total = pesananSaatIni.hitungTotal();
        System.out.println("Total sementara pesanan: Rp" + total);
    }

    private static void tampilkanStrukDanSimpanKeFile() {
        pesananSaatIni.tampilkanStruk();
        simpanStrukKeFile();
    }

    private static void simpanMenuKeFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_MENU))) {
            for (MenuItem item : menuRestoran.getDaftarMenu()) {
                if (item instanceof Makanan) {
                    Makanan m = (Makanan) item;
                    writer.printf("Makanan|%s|%.2f|%s\n", m.getNama(), m.getHarga(), m.getJenisMakanan());
                } else if (item instanceof Minuman) {
                    Minuman m = (Minuman) item;
                    writer.printf("Minuman|%s|%.2f|%s\n", m.getNama(), m.getHarga(), m.getJenisMinuman());
                } else if (item instanceof Diskon) {
                    Diskon d = (Diskon) item;
                    writer.printf("Diskon|%s|%.2f|%.2f\n", d.getNama(), d.getHarga(), d.getDiskonPersen());
                }
            }
            System.out.println("Menu berhasil disimpan ke file.");
        } catch (IOException e) {
            System.out.println("Gagal menyimpan menu: " + e.getMessage());
        }
    }

    private static void loadMenuDariFile() {
        File file = new File(FILE_MENU);
        if (!file.exists()) {
            return;
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts[0].equals("Makanan")) {
                    menuRestoran.tambahMenuItem(new Makanan(parts[1], Double.parseDouble(parts[2]), parts[3]));
                } else if (parts[0].equals("Minuman")) {
                    menuRestoran.tambahMenuItem(new Minuman(parts[1], Double.parseDouble(parts[2]), parts[3]));
                } else if (parts[0].equals("Diskon")) {
                    menuRestoran.tambahMenuItem(
                            new Diskon(parts[1], Double.parseDouble(parts[2]), Double.parseDouble(parts[3])));
                }
            }
            System.out.println("Menu berhasil dimuat dari file.");
        } catch (IOException e) {
            System.out.println("Gagal memuat menu: " + e.getMessage());
        }
    }

    private static void simpanStrukKeFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_STRUK, true))) {
            writer.println("========== STRUK PESANAN ==========");
            writer.println("Waktu: " + new Date());
            for (MenuItem item : pesananSaatIni.getItemsDipesan()) {
                if (item instanceof Diskon) {
                    Diskon d = (Diskon) item;
                    writer.println(d.getNama() + " - Rp" + d.getHarga() + " (diskon " + d.getDiskonPersen() + "%) -> Rp"
                            + d.getHargaSetelahDiskon());
                } else {
                    writer.println(item.getNama() + " - Rp" + item.getHarga());
                }
            }
            writer.println("TOTAL BAYAR: Rp" + pesananSaatIni.hitungTotal());
            writer.println("===================================\n");
            System.out.println("Struk berhasil disimpan ke " + FILE_STRUK);
            pesananSaatIni.resetPesanan();
        } catch (IOException e) {
            System.out.println("Gagal menyimpan struk: " + e.getMessage());
        }
    }
}