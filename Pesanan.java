import java.util.ArrayList;

public class Pesanan {
    private ArrayList<MenuItem> itemsDipesan;

    public Pesanan() {
        itemsDipesan = new ArrayList<>();
    }

    public void tambahPesanan(MenuItem item) {
        itemsDipesan.add(item);
        System.out.println(item.getNama() + " ditambahkan ke pesanan.");
    }

    public double hitungTotal() {
        double total = 0;
        for (MenuItem item : itemsDipesan) {
            if (item instanceof Diskon) {
                total += ((Diskon) item).getHargaSetelahDiskon();
            } else {
                total += item.getHarga();
            }
        }
        return total;
    }

    public void tampilkanStruk() {
        System.out.println("\n========== STRUK PESANAN ==========");
        if (itemsDipesan.isEmpty()) {
            System.out.println("Belum ada pesanan.");
            return;
        }
        for (MenuItem item : itemsDipesan) {
            if (item instanceof Diskon) {
                Diskon d = (Diskon) item;
                System.out.println(d.getNama() + " - Rp" + d.getHarga() + " (diskon " + d.getDiskonPersen() + "%) -> Rp"
                        + d.getHargaSetelahDiskon());
            } else {
                System.out.println(item.getNama() + " - Rp" + item.getHarga());
            }
        }
        System.out.println("TOTAL BAYAR: Rp" + hitungTotal());
        System.out.println("===================================");
    }

    public ArrayList<MenuItem> getItemsDipesan() {
        return itemsDipesan;
    }

    public void resetPesanan() {
        itemsDipesan.clear();
    }
}