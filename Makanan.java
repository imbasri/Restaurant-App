public class Makanan extends MenuItem {
    private String jenisMakanan;

    public Makanan(String nama, double harga, String jenisMakanan) {
        super(nama, harga, "Makanan");
        this.jenisMakanan = jenisMakanan;
    }

    public void tampilMenu() {
        System.out.println("Makanan : " + getNama() + " | " + jenisMakanan + " | Rp" + getHarga());
    }

    public String getJenisMakanan() {
        return jenisMakanan;
    }
}