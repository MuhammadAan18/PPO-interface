// Main class untuk uji coba
public class Main {
    public static void main(String[] args) {
        MenuItem item1 = new FoodItem("Nasi Goreng", 20000);
        MenuItem item2 = new DrinkItem("Es Teh", 5000);
        MenuItem item3 = new DessertItem("Ice Cream", 15000);

        // Polymorphism: semua pakai MenuItem, tapi hasil calculatePrice berbeda
        item1.displayInfo(); // Nasi Goreng : Rp 22000.0
        item2.displayInfo(); // Es Teh : Rp 7250.0
        item3.displayInfo(); // Ice Cream : Rp 13200.0

        // Memanggil versi overloaded
        item2.displayInfo(3); // 3 x Es Teh : Rp 21750.0

        System.out.println("\nContoh penggunaan array of objects");
        // Membuat array of object
        MenuItem[] orderList = new MenuItem[3];

        // Isi array dengan berbagai subclass
        orderList[0] = new FoodItem("Nasi Goreng", 20000);
        orderList[1] = new DrinkItem("Es Teh", 5000);
        orderList[2] = new DessertItem("Ice Cream", 15000);

        // Tampilkan semua order
        for (MenuItem item : orderList) {
            item.displayInfo();
        }

        // Contoh penggunaan overloading displayInfo(int quantity)
        System.out.println("\nPesan dengan jumlah tertentu:");
        orderList[0].displayInfo(2); // 2 porsi Nasi Goreng
        orderList[1].displayInfo(3); // 3 gelas Es Teh
    }

}
