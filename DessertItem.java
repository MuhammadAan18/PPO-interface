// Subclass untuk dessert
class DessertItem extends MenuItem {
    DessertItem(String name, double basePrice) {
        super(name, basePrice);
    }

    @Override
    double calculatePrice() {
        // Dessert kena pajak 8% + diskon Rp 3000
        return (basePrice * 1.08) - 3000;
    }
}