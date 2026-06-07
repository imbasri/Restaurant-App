public class Minuman extends MenuItem {
    private String jenisMinuman;

    public Minuman(String nama, double harga, String jenisMinuman) {
        super(nama, harga, "Minuman");
        this.jenisMinuman = jenisMinuman;
    }

    public void tampilMenu() {
        System.out.println("Minuman : " + getNama() + " | " + jenisMinuman + " | Rp" + getHarga());
    }

    public String getJenisMinuman() {
        return jenisMinuman;
    }
}