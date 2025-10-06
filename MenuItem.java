abstract class MenuItem {
    String name;
    double basePrice;

    MenuItem(String name, double basePrice) {
        this.name = name;
        this.basePrice = basePrice;
    }

    // Abstract method wajib diimplementasikan oleh subclass
    abstract double calculatePrice();

    // Overloading 1: tanpa argumen
    void displayInfo() {
        System.out.println(name + " : Rp " + calculatePrice());
    }

    // Overloading 2: dengan parameter tambahan (misalnya jumlah porsi)
    void displayInfo(int quantity) {
        System.out.println(quantity + " x " + name + " : Rp " + (calculatePrice() * quantity));
    }
}