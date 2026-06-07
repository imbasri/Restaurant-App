public class Diskon extends MenuItem {
    private double diskonPersen;

    public Diskon(String nama, double hargaAsli, double diskonPersen) {
        super(nama, hargaAsli, "Diskon");
        this.diskonPersen = diskonPersen;
    }

    public double getHargaSetelahDiskon() {
        return getHarga() * (1 - diskonPersen / 100);
    }

    public void tampilMenu() {
        System.out.println("Diskon : " + getNama() + " | Hemat " + diskonPersen + "% | Harga asli Rp" + getHarga()
                + " -> Rp" + getHargaSetelahDiskon());
    }

    public double getDiskonPersen() {
        return diskonPersen;
    }
}