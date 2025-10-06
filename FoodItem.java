// Subclass untuk makanan
class FoodItem extends MenuItem {
    FoodItem(String name, double basePrice) {
        super(name, basePrice);
    }

    @Override
    double calculatePrice() {
        // Makanan kena 10% pajak
        return basePrice * 1.10;
    }
}