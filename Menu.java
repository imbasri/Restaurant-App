import java.util.ArrayList;

public class Menu {
    private ArrayList<MenuItem> daftarMenu;

    public Menu() {
        daftarMenu = new ArrayList<>();
    }

    public void tambahMenuItem(MenuItem item) {
        daftarMenu.add(item);
    }

    public void tampilkanSemuaMenu() {
        if (daftarMenu.isEmpty()) {
            System.out.println("Menu masih kosong.");
            return;
        }
        System.out.println("\n=== DAFTAR MENU RESTORAN ===");
        for (int i = 0; i < daftarMenu.size(); i++) {
            System.out.print((i + 1) + ". ");
            daftarMenu.get(i).tampilMenu();
        }
    }

    public MenuItem getMenuItemByIndex(int index) throws ItemTidakDitemukanException {
        if (index < 0 || index >= daftarMenu.size()) {
            throw new ItemTidakDitemukanException("Item menu tidak ditemukan!");
        }
        return daftarMenu.get(index);
    }

    public ArrayList<MenuItem> getDaftarMenu() {
        return daftarMenu;
    }
}