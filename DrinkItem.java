// Subclass untuk minuman
class DrinkItem extends MenuItem {
    DrinkItem(String name, double basePrice) {
        super(name, basePrice);
    }

    @Override
    double calculatePrice() {
        // Minuman kena pajak 5% + service charge Rp 2000
        return (basePrice * 1.05) + 2000;
    }
}